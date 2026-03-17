package com.tencent.cloud.ai.network.okio;

/* JADX INFO: loaded from: classes10.dex */
public abstract class h implements v {
    public final v ToggleMessageCompanion;

    public h(v vVar) {
        if (vVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.ToggleMessageCompanion = vVar;
    }

    @Override // com.tencent.cloud.ai.network.okio.v
    public final x IsEnabledMessage() {
        return this.ToggleMessageCompanion.IsEnabledMessage();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        sb.append(this.ToggleMessageCompanion.toString());
        sb.append(")");
        return sb.toString();
    }
}
