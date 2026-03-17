package org.bouncycastle.pqc.crypto.rainbow;

import org.bouncycastle.crypto.params.AsymmetricKeyParameter;

/* JADX INFO: loaded from: classes11.dex */
public class RainbowKeyParameters extends AsymmetricKeyParameter {
    private int docLength;

    public int getDocLength() {
        return this.docLength;
    }

    public RainbowKeyParameters(boolean z, int i) {
        super(z);
        this.docLength = i;
    }
}
