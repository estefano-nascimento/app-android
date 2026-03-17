package com.google.crypto.tink.subtle;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.prf.HmacPrfKey;
import com.google.crypto.tink.prf.Prf;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public final class PrfHmacJce implements Prf {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility FIPS = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    static final int MIN_KEY_SIZE_IN_BYTES = 16;
    private final String algorithm;
    private final Key key;
    private final ThreadLocal<Mac> localMac;
    private final int maxOutputLength;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public PrfHmacJce(java.lang.String r6, java.security.Key r7) throws java.security.GeneralSecurityException {
        /*
            r5 = this;
            r5.<init>()
            com.google.crypto.tink.subtle.PrfHmacJce$1 r0 = new com.google.crypto.tink.subtle.PrfHmacJce$1
            r0.<init>()
            r5.localMac = r0
            com.google.crypto.tink.config.internal.TinkFipsUtil$AlgorithmFipsCompatibility r1 = com.google.crypto.tink.subtle.PrfHmacJce.FIPS
            boolean r1 = r1.isCompatible()
            if (r1 == 0) goto L9b
            r5.algorithm = r6
            r5.key = r7
            byte[] r7 = r7.getEncoded()
            int r7 = r7.length
            r1 = 16
            if (r7 < r1) goto L93
            r6.hashCode()
            int r7 = r6.hashCode()
            r1 = 4
            r2 = 3
            r3 = 2
            r4 = 1
            switch(r7) {
                case -1823053428: goto L56;
                case 392315023: goto L4c;
                case 392315118: goto L42;
                case 392316170: goto L38;
                case 392317873: goto L2e;
                default: goto L2d;
            }
        L2d:
            goto L60
        L2e:
            java.lang.String r7 = "HMACSHA512"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L60
            r7 = r1
            goto L61
        L38:
            java.lang.String r7 = "HMACSHA384"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L60
            r7 = r2
            goto L61
        L42:
            java.lang.String r7 = "HMACSHA256"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L60
            r7 = r3
            goto L61
        L4c:
            java.lang.String r7 = "HMACSHA224"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L60
            r7 = r4
            goto L61
        L56:
            java.lang.String r7 = "HMACSHA1"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L60
            r7 = 0
            goto L61
        L60:
            r7 = -1
        L61:
            if (r7 == 0) goto L8b
            if (r7 == r4) goto L88
            if (r7 == r3) goto L85
            if (r7 == r2) goto L82
            if (r7 != r1) goto L6e
            r6 = 64
            goto L8d
        L6e:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "unknown Hmac algorithm: "
            r7.<init>(r0)
            r7.append(r6)
            java.security.NoSuchAlgorithmException r6 = new java.security.NoSuchAlgorithmException
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L82:
            r6 = 48
            goto L8d
        L85:
            r6 = 32
            goto L8d
        L88:
            r6 = 28
            goto L8d
        L8b:
            r6 = 20
        L8d:
            r5.maxOutputLength = r6
            r0.get()
            return
        L93:
            java.security.InvalidAlgorithmParameterException r6 = new java.security.InvalidAlgorithmParameterException
            java.lang.String r7 = "key size too small, need at least 16 bytes"
            r6.<init>(r7)
            throw r6
        L9b:
            java.security.GeneralSecurityException r6 = new java.security.GeneralSecurityException
            java.lang.String r7 = "Can not use HMAC in FIPS-mode, as BoringCrypto module is not available."
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.subtle.PrfHmacJce.<init>(java.lang.String, java.security.Key):void");
    }

    public static Prf create(HmacPrfKey hmacPrfKey) throws GeneralSecurityException {
        StringBuilder sb = new StringBuilder("HMAC");
        sb.append(hmacPrfKey.getParameters().getHashType());
        return new PrfHmacJce(sb.toString(), new SecretKeySpec(hmacPrfKey.getKeyBytes().toByteArray(InsecureSecretKeyAccess.get()), "HMAC"));
    }

    @Override // com.google.crypto.tink.prf.Prf
    public final byte[] compute(byte[] bArr, int i) throws GeneralSecurityException {
        if (i > this.maxOutputLength) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        this.localMac.get().update(bArr);
        return Arrays.copyOf(this.localMac.get().doFinal(), i);
    }

    public final int getMaxOutputLength() {
        return this.maxOutputLength;
    }
}
