package com.tencent.could.huiyansdk.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes10.dex */
public class LightDataRequest {

    @SerializedName("DeviceData")
    public String deviceData;

    @SerializedName("DeviceRiskData")
    public String deviceRiskData;

    public LightDataRequest(String str, String str2) {
        this.deviceData = str;
        this.deviceRiskData = str2;
    }

    public void setDeviceRiskData(String str) {
        this.deviceRiskData = str;
    }

    public void setDeviceData(String str) {
        this.deviceData = str;
    }

    public String getDeviceRiskData() {
        return this.deviceRiskData;
    }

    public String getDeviceData() {
        return this.deviceData;
    }
}
