package com.tencent.could.huiyansdk.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes10.dex */
public class LivenessRequest {

    @SerializedName("bestFrameImageFromTerminal")
    public String bestFrameImageFromTerminal;

    @SerializedName("CameraFingerprintPackage")
    public String cameraFingerprintPackage;

    @SerializedName("LiveData")
    public String liveData;

    @SerializedName("NeedBestFrame")
    public boolean needBestFrame = false;

    @SerializedName("Video")
    public String video;

    public void setVideo(String str) {
        this.video = str;
    }

    public void setNeedBestFrame(boolean z) {
        this.needBestFrame = z;
    }

    public void setLiveData(String str) {
        this.liveData = str;
    }

    public void setCameraFingerprintPackage(String str) {
        this.cameraFingerprintPackage = str;
    }

    public void setBestFrameImageFromTerminal(String str) {
        this.bestFrameImageFromTerminal = str;
    }

    public boolean isNeedBestFrame() {
        return this.needBestFrame;
    }

    public String getVideo() {
        return this.video;
    }

    public String getLiveData() {
        return this.liveData;
    }

    public String getCameraFingerprintPackage() {
        return this.cameraFingerprintPackage;
    }

    public String getBestFrameImageFromTerminal() {
        return this.bestFrameImageFromTerminal;
    }
}
