package com.tencent.turingface.sdk.mfa_pri;

/* JADX INFO: loaded from: classes10.dex */
public interface RiskDetectResp {
    String getDeviceToken();

    long getErrorCode();

    long getStagePackTimeMillis();

    long getStageReqTimeMillis();

    boolean isDowngrade();
}
