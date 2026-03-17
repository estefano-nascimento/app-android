package com.tencent.turingcam;

import com.tencent.turingface.sdk.mfa_pri.RiskDetectResp;

/* JADX INFO: loaded from: classes10.dex */
public class io3JD implements RiskDetectResp {
    public final /* synthetic */ HDnuc a;

    public io3JD(HDnuc hDnuc) {
        this.a = hDnuc;
    }

    @Override // com.tencent.turingface.sdk.mfa_pri.RiskDetectResp
    public String getDeviceToken() {
        return this.a.b;
    }

    @Override // com.tencent.turingface.sdk.mfa_pri.RiskDetectResp
    public long getErrorCode() {
        return this.a.a;
    }

    @Override // com.tencent.turingface.sdk.mfa_pri.RiskDetectResp
    public long getStagePackTimeMillis() {
        return 0L;
    }

    @Override // com.tencent.turingface.sdk.mfa_pri.RiskDetectResp
    public long getStageReqTimeMillis() {
        return 0L;
    }

    @Override // com.tencent.turingface.sdk.mfa_pri.RiskDetectResp
    public boolean isDowngrade() {
        return false;
    }
}
