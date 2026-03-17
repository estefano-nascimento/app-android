package org.bouncycastle.i18n.filter;

/* JADX INFO: loaded from: classes11.dex */
public class TrustedInput {
    protected Object input;

    public String toString() {
        return this.input.toString();
    }

    public Object getInput() {
        return this.input;
    }

    public TrustedInput(Object obj) {
        this.input = obj;
    }
}
