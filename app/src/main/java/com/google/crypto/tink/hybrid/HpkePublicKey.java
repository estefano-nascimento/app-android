package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.hybrid.HpkeParameters;
import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.spec.EllipticCurve;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Immutable
public final class HpkePublicKey extends HybridPublicKey {

    @Nullable
    private final Integer idRequirement;
    private final Bytes outputPrefix;
    private final HpkeParameters parameters;
    private final Bytes publicKeyBytes;

    private HpkePublicKey(HpkeParameters hpkeParameters, Bytes bytes, Bytes bytes2, @Nullable Integer num) {
        this.parameters = hpkeParameters;
        this.publicKeyBytes = bytes;
        this.outputPrefix = bytes2;
        this.idRequirement = num;
    }

    private static void validateIdRequirement(HpkeParameters.Variant variant, @Nullable Integer num) throws GeneralSecurityException {
        if (!variant.equals(HpkeParameters.Variant.NO_PREFIX) && num == null) {
            StringBuilder sb = new StringBuilder("'idRequirement' must be non-null for ");
            sb.append(variant);
            sb.append(" variant.");
            throw new GeneralSecurityException(sb.toString());
        }
        if (variant.equals(HpkeParameters.Variant.NO_PREFIX) && num != null) {
            throw new GeneralSecurityException("'idRequirement' must be null for NO_PREFIX variant.");
        }
    }

    private static void validatePublicKeyByteLength(HpkeParameters.KemId kemId, Bytes bytes) throws GeneralSecurityException {
        int size = bytes.size();
        StringBuilder sb = new StringBuilder("Encoded public key byte length for ");
        sb.append(kemId);
        sb.append(" must be %d, not ");
        sb.append(size);
        String string = sb.toString();
        if (kemId == HpkeParameters.KemId.DHKEM_P256_HKDF_SHA256) {
            if (size != 65) {
                throw new GeneralSecurityException(String.format(string, 65));
            }
            return;
        }
        if (kemId == HpkeParameters.KemId.DHKEM_P384_HKDF_SHA384) {
            if (size != 97) {
                throw new GeneralSecurityException(String.format(string, 97));
            }
        } else if (kemId == HpkeParameters.KemId.DHKEM_P521_HKDF_SHA512) {
            if (size != 133) {
                throw new GeneralSecurityException(String.format(string, 133));
            }
        } else if (kemId == HpkeParameters.KemId.DHKEM_X25519_HKDF_SHA256) {
            if (size != 32) {
                throw new GeneralSecurityException(String.format(string, 32));
            }
        } else {
            StringBuilder sb2 = new StringBuilder("Unable to validate public key length for ");
            sb2.append(kemId);
            throw new GeneralSecurityException(sb2.toString());
        }
    }

    private static boolean isNistKem(HpkeParameters.KemId kemId) {
        return kemId == HpkeParameters.KemId.DHKEM_P256_HKDF_SHA256 || kemId == HpkeParameters.KemId.DHKEM_P384_HKDF_SHA384 || kemId == HpkeParameters.KemId.DHKEM_P521_HKDF_SHA512;
    }

    private static EllipticCurve getNistCurve(HpkeParameters.KemId kemId) {
        if (kemId == HpkeParameters.KemId.DHKEM_P256_HKDF_SHA256) {
            return EllipticCurves.getNistP256Params().getCurve();
        }
        if (kemId == HpkeParameters.KemId.DHKEM_P384_HKDF_SHA384) {
            return EllipticCurves.getNistP384Params().getCurve();
        }
        if (kemId == HpkeParameters.KemId.DHKEM_P521_HKDF_SHA512) {
            return EllipticCurves.getNistP521Params().getCurve();
        }
        StringBuilder sb = new StringBuilder("Unable to determine NIST curve type for ");
        sb.append(kemId);
        throw new IllegalArgumentException(sb.toString());
    }

    private static void validatePublicKeyOnCurve(HpkeParameters.KemId kemId, Bytes bytes) throws GeneralSecurityException {
        if (isNistKem(kemId)) {
            EllipticCurve nistCurve = getNistCurve(kemId);
            EllipticCurvesUtil.checkPointOnCurve(EllipticCurves.pointDecode(nistCurve, EllipticCurves.PointFormatType.UNCOMPRESSED, bytes.toByteArray()), nistCurve);
        }
    }

    private static void validatePublicKey(HpkeParameters.KemId kemId, Bytes bytes) throws GeneralSecurityException {
        validatePublicKeyByteLength(kemId, bytes);
        validatePublicKeyOnCurve(kemId, bytes);
    }

    private static Bytes createOutputPrefix(HpkeParameters.Variant variant, @Nullable Integer num) {
        if (variant == HpkeParameters.Variant.NO_PREFIX) {
            return OutputPrefixUtil.EMPTY_PREFIX;
        }
        if (num == null) {
            StringBuilder sb = new StringBuilder("idRequirement must be non-null for HpkeParameters.Variant ");
            sb.append(variant);
            throw new IllegalStateException(sb.toString());
        }
        if (variant == HpkeParameters.Variant.CRUNCHY) {
            return OutputPrefixUtil.getLegacyOutputPrefix(num.intValue());
        }
        if (variant == HpkeParameters.Variant.TINK) {
            return OutputPrefixUtil.getTinkOutputPrefix(num.intValue());
        }
        StringBuilder sb2 = new StringBuilder("Unknown HpkeParameters.Variant: ");
        sb2.append(variant);
        throw new IllegalStateException(sb2.toString());
    }

    public static HpkePublicKey create(HpkeParameters hpkeParameters, Bytes bytes, @Nullable Integer num) throws GeneralSecurityException {
        validateIdRequirement(hpkeParameters.getVariant(), num);
        validatePublicKey(hpkeParameters.getKemId(), bytes);
        return new HpkePublicKey(hpkeParameters, bytes, createOutputPrefix(hpkeParameters.getVariant(), num), num);
    }

    @Override // com.google.crypto.tink.Key
    public final boolean equalsKey(Key key) {
        if (!(key instanceof HpkePublicKey)) {
            return false;
        }
        HpkePublicKey hpkePublicKey = (HpkePublicKey) key;
        return this.parameters.equals(hpkePublicKey.parameters) && this.publicKeyBytes.equals(hpkePublicKey.publicKeyBytes) && Objects.equals(this.idRequirement, hpkePublicKey.idRequirement);
    }

    public final Bytes getPublicKeyBytes() {
        return this.publicKeyBytes;
    }

    @Override // com.google.crypto.tink.hybrid.HybridPublicKey, com.google.crypto.tink.Key
    public final HpkeParameters getParameters() {
        return this.parameters;
    }

    @Override // com.google.crypto.tink.hybrid.HybridPublicKey
    public final Bytes getOutputPrefix() {
        return this.outputPrefix;
    }

    @Override // com.google.crypto.tink.Key
    @Nullable
    public final Integer getIdRequirementOrNull() {
        return this.idRequirement;
    }
}
