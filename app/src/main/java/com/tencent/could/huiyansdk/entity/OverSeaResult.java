package com.tencent.could.huiyansdk.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes10.dex */
public class OverSeaResult {

    @SerializedName("validateData")
    public String validateData = "";

    public String toString() {
        StringBuilder sb = new StringBuilder("OverSeaResult{validateData='");
        sb.append(this.validateData);
        sb.append("'}");
        return sb.toString();
    }

    public void setValidateData(String str) {
        this.validateData = str;
    }

    public String getValidateData() {
        return this.validateData;
    }
}
