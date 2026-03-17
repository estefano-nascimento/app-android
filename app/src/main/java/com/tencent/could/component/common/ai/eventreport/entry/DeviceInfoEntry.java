package com.tencent.could.component.common.ai.eventreport.entry;

import com.tencent.could.component.common.ai.eventreport.api.EventReportConfig;
import io.flutter.plugins.firebase.crashlytics.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class DeviceInfoEntry {
    public String deviceModel;
    public String deviceToken;
    public String osVersion;
    public String packageName;
    public String sdkVersion;

    public DeviceInfoEntry() {
        String str = EventReportConfig.STRING_INIT;
        this.packageName = str;
        this.sdkVersion = str;
        this.osVersion = str;
        this.deviceModel = str;
        this.deviceToken = str;
    }

    public String toJsonString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("packageName", this.packageName);
        jSONObject.put("sdkVersion", this.sdkVersion);
        jSONObject.put("osVersion", this.osVersion);
        jSONObject.put("deviceModel", this.deviceModel);
        jSONObject.put("deviceToken", this.deviceToken);
        jSONObject.put(Constants.TIMESTAMP, System.currentTimeMillis() / 1000);
        return jSONObject.toString();
    }

    public void setSdkVersion(String str) {
        this.sdkVersion = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setOsVersion(String str) {
        this.osVersion = str;
    }

    public void setDeviceToken(String str) {
        this.deviceToken = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public String getSdkVersion() {
        return this.sdkVersion;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public String getDeviceToken() {
        return this.deviceToken;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }
}
