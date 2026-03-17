package com.tencent.could.huiyansdk.entity;

/* JADX INFO: loaded from: classes10.dex */
public class LiveDataCheckResult {
    public boolean isHaveColorData = false;
    public boolean isNoAction = false;

    public String toString() {
        StringBuilder sb = new StringBuilder("LiveDataCheckResult{isHaveColorData=");
        sb.append(this.isHaveColorData);
        sb.append(", isNoAction=");
        sb.append(this.isNoAction);
        sb.append('}');
        return sb.toString();
    }

    public void setNoAction(boolean z) {
        this.isNoAction = z;
    }

    public void setHaveColorData(boolean z) {
        this.isHaveColorData = z;
    }

    public boolean isNoAction() {
        return this.isNoAction;
    }

    public boolean isHaveColorData() {
        return this.isHaveColorData;
    }
}
