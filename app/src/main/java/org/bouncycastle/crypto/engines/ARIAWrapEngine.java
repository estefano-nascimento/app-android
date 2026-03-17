package org.bouncycastle.crypto.engines;

/* JADX INFO: loaded from: classes11.dex */
public class ARIAWrapEngine extends RFC3394WrapEngine {
    public ARIAWrapEngine(boolean z) {
        super(new ARIAEngine(), z);
    }

    public ARIAWrapEngine() {
        super(new ARIAEngine());
    }
}
