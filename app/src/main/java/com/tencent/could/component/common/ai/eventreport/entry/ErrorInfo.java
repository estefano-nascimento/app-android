package com.tencent.could.component.common.ai.eventreport.entry;

import com.google.common.net.HttpHeaders;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class ErrorInfo {
    public String business = "";
    public String origin = "";
    public String version = "";
    public String deviceInfo = "";
    public String action = "";
    public String stack = "";
    public String token = "";

    public String toJsonString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Business", this.business);
        jSONObject.put(HttpHeaders.ORIGIN, this.origin);
        jSONObject.put("Version", this.version);
        jSONObject.put("DeviceInfo", this.deviceInfo);
        jSONObject.put("Action", this.action);
        jSONObject.put("Stack", this.stack);
        jSONObject.put("Token", this.token);
        return jSONObject.toString();
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setStack(String str) {
        this.stack = str;
    }

    public void setOrigin(String str) {
        this.origin = str;
    }

    public void setDeviceInfo(String str) {
        this.deviceInfo = str;
    }

    public void setBusiness(String str) {
        this.business = str;
    }

    public void setAction(String str) {
        this.action = str;
    }

    public String getVersion() {
        return this.version;
    }

    public String getToken() {
        return this.token;
    }

    public String getStack() {
        return this.stack;
    }

    public String getOrigin() {
        return this.origin;
    }

    public String getDeviceInfo() {
        return this.deviceInfo;
    }

    public String getBusiness() {
        return this.business;
    }

    public String getAction() {
        return this.action;
    }
}
