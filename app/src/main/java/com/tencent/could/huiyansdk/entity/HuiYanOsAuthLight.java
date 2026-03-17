package com.tencent.could.huiyansdk.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes10.dex */
public class HuiYanOsAuthLight {
    public int code = -1;
    public Data data;
    public String message;

    public void setMessage(String str) {
        this.message = str;
    }

    public class Data {

        @SerializedName("CameraFingerprintParam")
        public String CameraFingerprintParam;

        @SerializedName("LightData")
        public String lightData;

        public Data() {
        }

        public void setLightData(String str) {
            this.lightData = str;
        }

        public void setCameraFingerprintParam(String str) {
            this.CameraFingerprintParam = str;
        }

        public String getLightData() {
            return this.lightData;
        }

        public String getCameraFingerprintParam() {
            return this.CameraFingerprintParam;
        }
    }

    public void setData(Data data) {
        this.data = data;
    }

    public void setCode(int i) {
        this.code = i;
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
