package io.jsonwebtoken.impl.crypto;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes10.dex */
abstract class SignatureProvider {
    public static final SecureRandom IsEnabledMessageCompanion;

    static {
        SecureRandom secureRandom = new SecureRandom();
        IsEnabledMessageCompanion = secureRandom;
        secureRandom.nextBytes(new byte[64]);
    }
}
