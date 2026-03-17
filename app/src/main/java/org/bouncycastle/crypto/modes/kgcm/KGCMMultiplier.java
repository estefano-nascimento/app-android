package org.bouncycastle.crypto.modes.kgcm;

/* JADX INFO: loaded from: classes11.dex */
public interface KGCMMultiplier {
    void init(long[] jArr);

    void multiplyH(long[] jArr);
}
