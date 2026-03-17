package org.bouncycastle.crypto.engines;

import org.bouncycastle.util.Memoable;

/* JADX INFO: loaded from: classes11.dex */
public final class Zuc256Engine extends Zuc256CoreEngine {
    @Override // org.bouncycastle.crypto.engines.Zuc256CoreEngine, org.bouncycastle.crypto.engines.Zuc128CoreEngine, org.bouncycastle.util.Memoable
    public final Memoable copy() {
        return new Zuc256Engine(this);
    }

    private Zuc256Engine(Zuc256Engine zuc256Engine) {
        super(zuc256Engine);
    }

    public Zuc256Engine(int i) {
        super(i);
    }

    public Zuc256Engine() {
    }
}
