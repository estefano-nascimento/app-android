package com.google.crypto.tink.subtle;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.signature.RsaSsaPssParameters;
import com.google.crypto.tink.signature.RsaSsaPssPrivateKey;
import com.google.crypto.tink.subtle.Enums;
import com.google.errorprone.annotations.Immutable;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.spec.RSAPublicKeySpec;
import javax.crypto.Cipher;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes10.dex */
@Immutable
public final class RsaSsaPssSignJce implements PublicKeySign {
    private static final String RAW_RSA_ALGORITHM = "RSA/ECB/NOPADDING";
    private final byte[] messageSuffix;
    private final Enums.HashType mgf1Hash;
    private final byte[] outputPrefix;
    private final RSAPrivateCrtKey privateKey;
    private final RSAPublicKey publicKey;
    private final int saltLength;
    private final Enums.HashType sigHash;
    public static final TinkFipsUtil.AlgorithmFipsCompatibility FIPS = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    private static final byte[] EMPTY = new byte[0];
    private static final byte[] LEGACY_MESSAGE_SUFFIX = {0};

    /* JADX WARN: Illegal instructions before constructor call */
    public RsaSsaPssSignJce(RSAPrivateCrtKey rSAPrivateCrtKey, Enums.HashType hashType, Enums.HashType hashType2, int i) throws GeneralSecurityException {
        byte[] bArr = EMPTY;
        this(rSAPrivateCrtKey, hashType, hashType2, i, bArr, bArr);
    }

    private RsaSsaPssSignJce(RSAPrivateCrtKey rSAPrivateCrtKey, Enums.HashType hashType, Enums.HashType hashType2, int i, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!FIPS.isCompatible()) {
            throw new GeneralSecurityException("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        Validators.validateSignatureHash(hashType);
        Validators.validateRsaModulusSize(rSAPrivateCrtKey.getModulus().bitLength());
        Validators.validateRsaPublicExponent(rSAPrivateCrtKey.getPublicExponent());
        this.privateKey = rSAPrivateCrtKey;
        this.publicKey = (RSAPublicKey) EngineFactory.KEY_FACTORY.getInstance("RSA").generatePublic(new RSAPublicKeySpec(rSAPrivateCrtKey.getModulus(), rSAPrivateCrtKey.getPublicExponent()));
        this.sigHash = hashType;
        this.mgf1Hash = hashType2;
        this.saltLength = i;
        this.outputPrefix = bArr;
        this.messageSuffix = bArr2;
    }

    public static PublicKeySign create(RsaSsaPssPrivateKey rsaSsaPssPrivateKey) throws GeneralSecurityException {
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) EngineFactory.KEY_FACTORY.getInstance("RSA").generatePrivate(new RSAPrivateCrtKeySpec(rsaSsaPssPrivateKey.getPublicKey().getModulus(), rsaSsaPssPrivateKey.getParameters().getPublicExponent(), rsaSsaPssPrivateKey.getPrivateExponent().getBigInteger(InsecureSecretKeyAccess.get()), rsaSsaPssPrivateKey.getPrimeP().getBigInteger(InsecureSecretKeyAccess.get()), rsaSsaPssPrivateKey.getPrimeQ().getBigInteger(InsecureSecretKeyAccess.get()), rsaSsaPssPrivateKey.getPrimeExponentP().getBigInteger(InsecureSecretKeyAccess.get()), rsaSsaPssPrivateKey.getPrimeExponentQ().getBigInteger(InsecureSecretKeyAccess.get()), rsaSsaPssPrivateKey.getCrtCoefficient().getBigInteger(InsecureSecretKeyAccess.get())));
        RsaSsaPssParameters parameters = rsaSsaPssPrivateKey.getParameters();
        return new RsaSsaPssSignJce(rSAPrivateCrtKey, (Enums.HashType) RsaSsaPssVerifyJce.HASH_TYPE_CONVERTER.toProtoEnum(parameters.getSigHashType()), (Enums.HashType) RsaSsaPssVerifyJce.HASH_TYPE_CONVERTER.toProtoEnum(parameters.getMgf1HashType()), parameters.getSaltLengthBytes(), rsaSsaPssPrivateKey.getOutputPrefix().toByteArray(), rsaSsaPssPrivateKey.getParameters().getVariant().equals(RsaSsaPssParameters.Variant.LEGACY) ? LEGACY_MESSAGE_SUFFIX : EMPTY);
    }

    private byte[] noPrefixSign(byte[] bArr) throws GeneralSecurityException {
        return rsasp1(emsaPssEncode(bArr, this.publicKey.getModulus().bitLength() - 1));
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public final byte[] sign(byte[] bArr) throws GeneralSecurityException {
        byte[] bArrNoPrefixSign = noPrefixSign(bArr);
        byte[] bArr2 = this.outputPrefix;
        return bArr2.length == 0 ? bArrNoPrefixSign : Bytes.concat(bArr2, bArrNoPrefixSign);
    }

    private byte[] rsasp1(byte[] bArr) throws GeneralSecurityException {
        Cipher engineFactory = EngineFactory.CIPHER.getInstance(RAW_RSA_ALGORITHM);
        engineFactory.init(2, this.privateKey);
        byte[] bArrDoFinal = engineFactory.doFinal(bArr);
        Cipher engineFactory2 = EngineFactory.CIPHER.getInstance(RAW_RSA_ALGORITHM);
        engineFactory2.init(1, this.publicKey);
        if (new BigInteger(1, bArr).equals(new BigInteger(1, engineFactory2.doFinal(bArrDoFinal)))) {
            return bArrDoFinal;
        }
        throw new RuntimeException("Security bug: RSA signature computation error");
    }

    private byte[] emsaPssEncode(byte[] bArr, int i) throws GeneralSecurityException {
        Validators.validateSignatureHash(this.sigHash);
        MessageDigest engineFactory = EngineFactory.MESSAGE_DIGEST.getInstance(SubtleUtil.toDigestAlgo(this.sigHash));
        engineFactory.update(bArr);
        byte[] bArr2 = this.messageSuffix;
        if (bArr2.length != 0) {
            engineFactory.update(bArr2);
        }
        byte[] bArrDigest = engineFactory.digest();
        int digestLength = engineFactory.getDigestLength();
        int i2 = ((i - 1) / 8) + 1;
        int i3 = this.saltLength;
        if (i2 < digestLength + i3 + 2) {
            throw new GeneralSecurityException("encoding error");
        }
        byte[] bArrRandBytes = Random.randBytes(i3);
        int i4 = digestLength + 8;
        byte[] bArr3 = new byte[this.saltLength + i4];
        System.arraycopy(bArrDigest, 0, bArr3, 8, digestLength);
        System.arraycopy(bArrRandBytes, 0, bArr3, i4, bArrRandBytes.length);
        byte[] bArrDigest2 = engineFactory.digest(bArr3);
        int i5 = (i2 - digestLength) - 1;
        byte[] bArr4 = new byte[i5];
        int i6 = (i2 - this.saltLength) - digestLength;
        bArr4[i6 - 2] = 1;
        System.arraycopy(bArrRandBytes, 0, bArr4, i6 - 1, bArrRandBytes.length);
        byte[] bArrMgf1 = SubtleUtil.mgf1(bArrDigest2, i5, this.mgf1Hash);
        byte[] bArr5 = new byte[i5];
        for (int i7 = 0; i7 < i5; i7++) {
            bArr5[i7] = (byte) (bArr4[i7] ^ bArrMgf1[i7]);
        }
        for (int i8 = 0; i8 < (((long) i2) * 8) - ((long) i); i8++) {
            int i9 = i8 / 8;
            bArr5[i9] = (byte) ((~(1 << (7 - (i8 % 8)))) & bArr5[i9]);
        }
        int i10 = digestLength + i5;
        byte[] bArr6 = new byte[i10 + 1];
        System.arraycopy(bArr5, 0, bArr6, 0, i5);
        System.arraycopy(bArrDigest2, 0, bArr6, i5, bArrDigest2.length);
        bArr6[i10] = PSSSigner.TRAILER_IMPLICIT;
        return bArr6;
    }
}
