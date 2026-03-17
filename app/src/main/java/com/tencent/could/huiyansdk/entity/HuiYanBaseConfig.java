package com.tencent.could.huiyansdk.entity;

import com.tencent.could.huiyansdk.enums.HuiYanLiveMode;

/* JADX INFO: loaded from: classes10.dex */
public class HuiYanBaseConfig {
    public String license = "";
    public String licenseStr = "";
    public String modelPath = "";
    public boolean openCheckRiskMode = false;
    public HuiYanLiveMode huiYanLiveMode = HuiYanLiveMode.ACTION_REFLECT_MODE;

    public void setOpenCheckRiskMode(boolean z) {
        this.openCheckRiskMode = z;
    }

    public void setModelPath(String str) {
        this.modelPath = str;
    }

    public void setLicenseStr(String str) {
        this.licenseStr = str;
    }

    public void setLicense(String str) {
        this.license = str;
    }

    public void setHuiYanLiveMode(HuiYanLiveMode huiYanLiveMode) {
        this.huiYanLiveMode = huiYanLiveMode;
    }

    public boolean isOpenCheckRiskMode() {
        return this.openCheckRiskMode;
    }

    public String getModelPath() {
        return this.modelPath;
    }

    public String getLicenseStr() {
        return this.licenseStr;
    }

    public String getLicense() {
        return this.license;
    }

    public HuiYanLiveMode getHuiYanLiveMode() {
        return this.huiYanLiveMode;
    }
}
