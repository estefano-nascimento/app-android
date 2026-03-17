package com.dynatrace.android.agent.comm;

/* JADX INFO: loaded from: classes.dex */
public interface CommunicationProblemListener {
    void onError(Throwable th);

    void onFailure(int i, String str, String str2);
}
