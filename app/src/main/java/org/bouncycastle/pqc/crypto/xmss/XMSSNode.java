package org.bouncycastle.pqc.crypto.xmss;

import java.io.Serializable;

/* JADX INFO: loaded from: classes11.dex */
public final class XMSSNode implements Serializable {
    private static final long serialVersionUID = 1;
    private final int height;
    private final byte[] value;

    public final byte[] getValue() {
        return XMSSUtil.cloneArray(this.value);
    }

    public final int getHeight() {
        return this.height;
    }

    protected XMSSNode(int i, byte[] bArr) {
        this.height = i;
        this.value = bArr;
    }
}
