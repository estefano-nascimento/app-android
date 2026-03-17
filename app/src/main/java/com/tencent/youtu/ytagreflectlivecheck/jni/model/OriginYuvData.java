package com.tencent.youtu.ytagreflectlivecheck.jni.model;

/* JADX INFO: loaded from: classes10.dex */
public class OriginYuvData {
    public int height;
    public int width;
    public byte[] yuvData;

    public void setYuvData(byte[] bArr) {
        this.yuvData = bArr;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public byte[] getYuvData() {
        return this.yuvData;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }
}
