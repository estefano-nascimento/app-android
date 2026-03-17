package com.tencent.cloud.ai.network.okio;

/* JADX INFO: loaded from: classes10.dex */
public abstract class i implements w {
    public final w ToggleMessage;

    public i(w wVar) {
        if (wVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.ToggleMessage = wVar;
    }

    @Override // com.tencent.cloud.ai.network.okio.w
    public final x IsEnabledMessage() {
        return this.ToggleMessage.IsEnabledMessage();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        sb.append(this.ToggleMessage.toString());
        sb.append(")");
        return sb.toString();
    }
}
