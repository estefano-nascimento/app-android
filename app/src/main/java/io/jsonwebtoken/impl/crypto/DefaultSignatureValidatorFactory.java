package io.jsonwebtoken.impl.crypto;

import io.jsonwebtoken.SignatureAlgorithm;

/* JADX INFO: loaded from: classes10.dex */
public class DefaultSignatureValidatorFactory implements SignatureValidatorFactory {
    public static final SignatureValidatorFactory IsEnabledMessage = new DefaultSignatureValidatorFactory();

    /* JADX INFO: renamed from: io.jsonwebtoken.impl.crypto.DefaultSignatureValidatorFactory$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtils;

        static {
            int[] iArr = new int[SignatureAlgorithm.values().length];
            ColorUtils = iArr;
            try {
                iArr[SignatureAlgorithm.HS256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtils[SignatureAlgorithm.HS384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ColorUtils[SignatureAlgorithm.HS512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ColorUtils[SignatureAlgorithm.RS256.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ColorUtils[SignatureAlgorithm.RS384.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ColorUtils[SignatureAlgorithm.RS512.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                ColorUtils[SignatureAlgorithm.PS256.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                ColorUtils[SignatureAlgorithm.PS384.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                ColorUtils[SignatureAlgorithm.PS512.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                ColorUtils[SignatureAlgorithm.ES256.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                ColorUtils[SignatureAlgorithm.ES384.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                ColorUtils[SignatureAlgorithm.ES512.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }
}
