package org.bouncycastle.crypto.engines;

/* JADX INFO: loaded from: classes11.dex */
public class AESWrapEngine extends RFC3394WrapEngine {
    public AESWrapEngine(boolean z) {
        super(new AESEngine(), z);
    }

    public AESWrapEngine() {
        super(new AESEngine());
    }
}
