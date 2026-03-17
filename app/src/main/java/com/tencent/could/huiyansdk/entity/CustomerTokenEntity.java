package com.tencent.could.huiyansdk.entity;

/* JADX INFO: loaded from: classes10.dex */
public class CustomerTokenEntity {
    public long createTime;
    public String faceIdToken;
    public boolean isSuccess;

    public CustomerTokenEntity(boolean z, String str) {
        this.createTime = -1L;
        this.isSuccess = z;
        this.faceIdToken = str;
        this.createTime = System.currentTimeMillis();
    }

    public void updateTokenEntity(boolean z, String str) {
        this.isSuccess = z;
        this.faceIdToken = str;
        this.createTime = System.currentTimeMillis();
    }

    public void reset() {
        this.isSuccess = false;
        this.faceIdToken = "";
        this.createTime = -1L;
    }

    public boolean isSuccess() {
        return this.isSuccess;
    }

    public String getFaceIdToken() {
        return this.faceIdToken;
    }

    public long getCreateTime() {
        return this.createTime;
    }
}
