package com.tencent.could.huiyansdk.entity;

/* JADX INFO: loaded from: classes10.dex */
public class HuiYanOsAuthResult {
    public String token = "";

    public String toString() {
        StringBuilder sb = new StringBuilder("HuiYanOsAuthResult{, token='");
        sb.append(this.token);
        sb.append("''}");
        return sb.toString();
    }

    public void setToken(String str) {
        this.token = str;
    }

    public String getToken() {
        return this.token;
    }
}
