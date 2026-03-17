package com.airbnb.lottie.value;

/* JADX INFO: loaded from: classes4.dex */
public class ScaleXY {
    public float FlutterError;
    public float IsEnabledMessage;

    public ScaleXY(float f, float f2) {
        this.FlutterError = f;
        this.IsEnabledMessage = f2;
    }

    public ScaleXY() {
        this(1.0f, 1.0f);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.FlutterError);
        sb.append("x");
        sb.append(this.IsEnabledMessage);
        return sb.toString();
    }
}
