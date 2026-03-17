package com.tencent.youtu.ytagreflectlivecheck.jni.model;

/* JADX INFO: loaded from: classes10.dex */
public class ColorImgData {
    public long capture_time;
    public String checksum;
    public String image;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f256x;
    public int y;

    public void setY(int i) {
        this.y = i;
    }

    public void setX(int i) {
        this.f256x = i;
    }

    public void setImage(String str) {
        this.image = str;
    }

    public void setCapture_time(long j) {
        this.capture_time = j;
    }

    public int getY() {
        return this.y;
    }

    public int getX() {
        return this.f256x;
    }

    public String getImage() {
        return this.image;
    }

    public long getCapture_time() {
        return this.capture_time;
    }
}
