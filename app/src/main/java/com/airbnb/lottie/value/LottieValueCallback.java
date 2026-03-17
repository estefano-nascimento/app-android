package com.airbnb.lottie.value;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;

/* JADX INFO: loaded from: classes4.dex */
public class LottieValueCallback<T> {
    public final LottieFrameInfo<T> ColorUtilsCompanion;
    public BaseKeyframeAnimation<?, ?> FlutterError;
    protected T IsEnabledMessage;

    public LottieValueCallback() {
        this.ColorUtilsCompanion = new LottieFrameInfo<>();
        this.IsEnabledMessage = null;
    }

    public LottieValueCallback(T t) {
        this.ColorUtilsCompanion = new LottieFrameInfo<>();
        this.IsEnabledMessage = t;
    }

    public T IsEnabledMessage(LottieFrameInfo<T> lottieFrameInfo) {
        return this.IsEnabledMessage;
    }
}
