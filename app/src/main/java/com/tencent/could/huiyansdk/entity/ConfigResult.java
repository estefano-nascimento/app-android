package com.tencent.could.huiyansdk.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes10.dex */
public class ConfigResult {
    public int code = -1;

    @SerializedName("data")
    public Data data;
    public String message;

    public void setMessage(String str) {
        this.message = str;
    }

    public void setData(Data data) {
        this.data = data;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public class Data {

        @SerializedName("EnableRisk")
        public boolean enableRisk = true;

        public Data() {
        }

        public void setEnableRisk(boolean z) {
            this.enableRisk = z;
        }

        public boolean isEnableRisk() {
            return this.enableRisk;
        }
    }

    public String getMessage() {
        return this.message;
    }

    public Data getData() {
        return this.data;
    }

    public int getCode() {
        return this.code;
    }
}
