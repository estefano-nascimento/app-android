package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.hybrid.HpkeParameters;
import com.google.crypto.tink.internal.BigIntegerEncoding;
import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.subtle.X25519;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
@Immutable
public final class HpkePrivateKey extends HybridPrivateKey {
    private final SecretBytes privateKeyBytes;
    private final HpkePublicKey publicKey;

    private HpkePrivateKey(HpkePublicKey hpkePublicKey, SecretBytes secretBytes) {
        this.publicKey = hpkePublicKey;
        this.privateKeyBytes = secretBytes;
    }

    private static void validatePrivateKeyByteLength(HpkeParameters.KemId kemId, SecretBytes secretBytes) throws GeneralSecurityException {
        int size = secretBytes.size();
        StringBuilder sb = new StringBuilder("Encoded private key byte length for ");
        sb.append(kemId);
        sb.append(" must be %d, not ");
        sb.append(size);
        String string = sb.toString();
        if (kemId == HpkeParameters.KemId.DHKEM_P256_HKDF_SHA256) {
            if (size != 32) {
                throw new GeneralSecurityException(String.format(string, 32));
            }
            return;
        }
        if (kemId == HpkeParameters.KemId.DHKEM_P384_HKDF_SHA384) {
            if (size != 48) {
                throw new GeneralSecurityException(String.format(string, 48));
            }
        } else if (kemId == HpkeParameters.KemId.DHKEM_P521_HKDF_SHA512) {
            if (size != 66) {
                throw new GeneralSecurityException(String.format(string, 66));
            }
        } else if (kemId == HpkeParameters.KemId.DHKEM_X25519_HKDF_SHA256) {
            if (size != 32) {
                throw new GeneralSecurityException(String.format(string, 32));
            }
        } else {
            StringBuilder sb2 = new StringBuilder("Unable to validate private key length for ");
            sb2.append(kemId);
            throw new GeneralSecurityException(sb2.toString());
        }
    }

    private static boolean isNistKem(HpkeParameters.KemId kemId) {
        return kemId == HpkeParameters.KemId.DHKEM_P256_HKDF_SHA256 || kemId == HpkeParameters.KemId.DHKEM_P384_HKDF_SHA384 || kemId == HpkeParameters.KemId.DHKEM_P521_HKDF_SHA512;
    }

    private static ECParameterSpec getNistCurveParams(HpkeParameters.KemId kemId) {
        if (kemId == HpkeParameters.KemId.DHKEM_P256_HKDF_SHA256) {
            return EllipticCurves.getNistP256Params();
        }
        if (kemId == HpkeParameters.KemId.DHKEM_P384_HKDF_SHA384) {
            return EllipticCurves.getNistP384Params();
        }
        if (kemId == HpkeParameters.KemId.DHKEM_P521_HKDF_SHA512) {
            return EllipticCurves.getNistP521Params();
        }
        StringBuilder sb = new StringBuilder("Unable to determine NIST curve params for ");
        sb.append(kemId);
        throw new IllegalArgumentException(sb.toString());
    }

    private static void validateKeyPair(HpkeParameters.KemId kemId, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (isNistKem(kemId)) {
            ECParameterSpec nistCurveParams = getNistCurveParams(kemId);
            BigInteger order = nistCurveParams.getOrder();
            BigInteger bigIntegerFromUnsignedBigEndianBytes = BigIntegerEncoding.fromUnsignedBigEndianBytes(bArr2);
            if (bigIntegerFromUnsignedBigEndianBytes.signum() <= 0 || bigIntegerFromUnsignedBigEndianBytes.compareTo(order) >= 0) {
                throw new GeneralSecurityException("Invalid private key.");
            }
            if (!EllipticCurvesUtil.multiplyByGenerator(bigIntegerFromUnsignedBigEndianBytes, nistCurveParams).equals(EllipticCurves.pointDecode(nistCurveParams.getCurve(), EllipticCurves.PointFormatType.UNCOMPRESSED, bArr))) {
                throw new GeneralSecurityException("Invalid private key for public key.");
            }
            return;
        }
        if (kemId == HpkeParameters.KemId.DHKEM_X25519_HKDF_SHA256) {
            if (!Arrays.equals(X25519.publicFromPrivate(bArr2), bArr)) {
                throw new GeneralSecurityException("Invalid private key for public key.");
            }
        } else {
            StringBuilder sb = new StringBuilder("Unable to validate key pair for ");
            sb.append(kemId);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public static HpkePrivateKey create(HpkePublicKey hpkePublicKey, SecretBytes secretBytes) throws GeneralSecurityException {
        if (hpkePublicKey == null) {
            throw new GeneralSecurityException("HPKE private key cannot be constructed without an HPKE public key");
        }
        if (secretBytes == null) {
            throw new GeneralSecurityException("HPKE private key cannot be constructed without secret");
        }
        validatePrivateKeyByteLength(hpkePublicKey.getParameters().getKemId(), secretBytes);
        validateKeyPair(hpkePublicKey.getParameters().getKemId(), hpkePublicKey.getPublicKeyBytes().toByteArray(), secretBytes.toByteArray(InsecureSecretKeyAccess.get()));
        return new HpkePrivateKey(hpkePublicKey, secretBytes);
    }

    @Override // com.google.crypto.tink.hybrid.HybridPrivateKey, com.google.crypto.tink.Key
    public final HpkeParameters getParameters() {
        return this.publicKey.getParameters();
    }

    @Override // com.google.crypto.tink.Key
    public final boolean equalsKey(Key key) {
        if (!(key instanceof HpkePrivateKey)) {
            return false;
        }
        HpkePrivateKey hpkePrivateKey = (HpkePrivateKey) key;
        return this.publicKey.equalsKey(hpkePrivateKey.publicKey) && this.privateKeyBytes.equalsSecretBytes(hpkePrivateKey.privateKeyBytes);
    }

    @Override // com.google.crypto.tink.hybrid.HybridPrivateKey, com.google.crypto.tink.PrivateKey
    public final HpkePublicKey getPublicKey() {
        return this.publicKey;
    }

    public final SecretBytes getPrivateKeyBytes() {
        return this.privateKeyBytes;
    }
}
