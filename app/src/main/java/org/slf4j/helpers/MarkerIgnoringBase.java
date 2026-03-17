package org.slf4j.helpers;

import org.slf4j.Logger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MarkerIgnoringBase extends NamedLoggerBase implements Logger {
    @Override // org.slf4j.helpers.NamedLoggerBase, org.slf4j.Logger
    public /* bridge */ /* synthetic */ String IsEnabledMessageCompanion() {
        return super.IsEnabledMessageCompanion();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getName());
        sb.append("(");
        sb.append(IsEnabledMessageCompanion());
        sb.append(")");
        return sb.toString();
    }
}
