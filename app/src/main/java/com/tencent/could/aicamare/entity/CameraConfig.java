package com.tencent.could.aicamare.entity;

import com.tencent.could.aicamare.enums.CameraZoom;

/* JADX INFO: loaded from: classes10.dex */
public class CameraConfig {
    public boolean isSupportZoom = false;
    public boolean isBackCamera = false;
    public boolean isByteDataBuffer = true;
    public boolean isMainThread = false;
    public boolean isLand = false;
    public int preWidth = 1920;
    public int preHeight = 1080;
    public int minFps = 24;
    public int maxFps = 30;
    public boolean mustDiffMinAndMaxFps = false;
    public CameraZoom zoom = CameraZoom.ZOOM_1X;

    public void setZoom(CameraZoom cameraZoom) {
        this.zoom = cameraZoom;
    }

    public void setSupportZoom(boolean z) {
        this.isSupportZoom = z;
    }

    public void setPreWidth(int i) {
        this.preWidth = i;
    }

    public void setPreHeight(int i) {
        this.preHeight = i;
    }

    public void setMustDiffMinAndMaxFps(boolean z) {
        this.mustDiffMinAndMaxFps = z;
    }

    public void setMinFps(int i) {
        this.minFps = i;
    }

    public void setMaxFps(int i) {
        this.maxFps = i;
    }

    public void setMainThread(boolean z) {
        this.isMainThread = z;
    }

    public void setLand(boolean z) {
        this.isLand = z;
    }

    public void setByteDataBuffer(boolean z) {
        this.isByteDataBuffer = z;
    }

    public void setBackCamera(boolean z) {
        this.isBackCamera = z;
    }

    public boolean isSupportZoom() {
        return this.isSupportZoom;
    }

    public boolean isMustDiffMinAndMaxFps() {
        return this.mustDiffMinAndMaxFps;
    }

    public boolean isMainThread() {
        return this.isMainThread;
    }

    public boolean isLand() {
        return this.isLand;
    }

    public boolean isByteDataBuffer() {
        return this.isByteDataBuffer;
    }

    public boolean isBackCamera() {
        return this.isBackCamera;
    }

    public CameraZoom getZoom() {
        return this.zoom;
    }

    public int getPreWidth() {
        return this.preWidth;
    }

    public int getPreHeight() {
        return this.preHeight;
    }

    public int getMinFps() {
        return this.minFps;
    }

    public int getMaxFps() {
        return this.maxFps;
    }
}
