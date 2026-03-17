package org.bouncycastle.crypto;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class KeyGenerationParameters {
    private SecureRandom random;
    private int strength;

    public int getStrength() {
        return this.strength;
    }

    public SecureRandom getRandom() {
        return this.random;
    }

    public KeyGenerationParameters(SecureRandom secureRandom, int i) {
        this.random = CryptoServicesRegistrar.getSecureRandom(secureRandom);
        this.strength = i;
    }
}
