package com.tencent.could.huiyansdk.entity;

/* JADX INFO: loaded from: classes10.dex */
public class TuringResultCacheEntity {
    public String turingResultDate = "";
    public String turingEnvErrorStr = "";
    public boolean isNeedFrameCheck = false;
    public String turingFrameResult = "";
    public String frameParam = "";
    public String extraInfo = "";

    public void setTuringResultDate(String str) {
        this.turingResultDate = str;
    }

    public void setTuringFrameResult(String str) {
        this.turingFrameResult = str;
    }

    public void setTuringEnvErrorStr(String str) {
        this.turingEnvErrorStr = str;
    }

    public void setNeedFrameCheck(boolean z) {
        this.isNeedFrameCheck = z;
    }

    public void setFrameParam(String str) {
        this.frameParam = str;
    }

    public void setExtraInfo(String str) {
        this.extraInfo = str;
    }

    public void reset() {
        this.turingResultDate = "";
        this.isNeedFrameCheck = false;
        this.turingFrameResult = "";
        this.frameParam = "";
        this.extraInfo = "";
        this.turingEnvErrorStr = "";
    }

    public boolean isNeedFrameCheck() {
        return this.isNeedFrameCheck;
    }

    public String getTuringResultDate() {
        return this.turingResultDate;
    }

    public String getTuringFrameResult() {
        return this.turingFrameResult;
    }

    public String getTuringEnvErrorStr() {
        return this.turingEnvErrorStr;
    }

    public String getFrameParam() {
        return this.frameParam;
    }

    public String getExtraInfo() {
        return this.extraInfo;
    }
}
