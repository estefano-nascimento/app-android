package com.tencent.could.huiyansdk.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes10.dex */
public class OverSeaLiveRequest {
    public int platform = 2;

    @SerializedName("select_data")
    public String selectData = "";

    public String toString() {
        StringBuilder sb = new StringBuilder("OverSeaLiveRequest{platform=");
        sb.append(this.platform);
        sb.append(", selectData='");
        sb.append(this.selectData);
        sb.append("'}");
        return sb.toString();
    }

    public void setSelectData(String str) {
        this.selectData = str;
    }

    public void setPlatform(int i) {
        this.platform = i;
    }

    public String getSelectData() {
        return this.selectData;
    }

    public int getPlatform() {
        return this.platform;
    }
}
