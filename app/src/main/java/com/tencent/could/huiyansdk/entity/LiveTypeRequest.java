package com.tencent.could.huiyansdk.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes10.dex */
public class LiveTypeRequest {
    public int platform = 2;

    @SerializedName("select_data")
    public String selectData = "";
    public String imei = "";
    public String turingFaceData = "";

    public void setTuringFaceData(String str) {
        this.turingFaceData = str;
    }

    public void setSelectData(String str) {
        this.selectData = str;
    }

    public void setPlatform(int i) {
        this.platform = i;
    }

    public void setImei(String str) {
        this.imei = str;
    }

    public String getTuringFaceData() {
        return this.turingFaceData;
    }

    public String getSelectData() {
        return this.selectData;
    }

    public int getPlatform() {
        return this.platform;
    }

    public String getImei() {
        return this.imei;
    }
}
