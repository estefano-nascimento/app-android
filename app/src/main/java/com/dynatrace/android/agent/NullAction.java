package com.dynatrace.android.agent;

import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes.dex */
final class NullAction implements DTXAction {
    static final DTXAction INSTANCE = new NullAction();

    @Override // com.dynatrace.android.agent.DTXAction
    public final void cancel() {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final String getRequestTag() {
        return "";
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final boolean isFinished() {
        return true;
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void leaveAction() {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportError(String str, int i) {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportError(String str, Throwable th) {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportEvent(String str) {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportValue(String str, double d) {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportValue(String str, int i) {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportValue(String str, long j) {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportValue(String str, String str2) {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void tagRequest(HttpURLConnection httpURLConnection) {
    }

    private NullAction() {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final String getRequestTagHeader() {
        return Dynatrace.getRequestTagHeader();
    }
}
