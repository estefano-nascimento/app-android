package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
public class ValueCallbackKeyframeAnimation<K, A> extends BaseKeyframeAnimation<K, A> {
    private final LottieFrameInfo<A> ColorUtilsCompanion;
    private final A WakelockPlusApiCompanion;

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    final float IsEnabledMessageCompanion() {
        return 1.0f;
    }

    public ValueCallbackKeyframeAnimation(LottieValueCallback<A> lottieValueCallback) {
        this(lottieValueCallback, null);
    }

    public ValueCallbackKeyframeAnimation(LottieValueCallback<A> lottieValueCallback, A a) {
        super(Collections.emptyList());
        this.ColorUtilsCompanion = new LottieFrameInfo<>();
        IsEnabledMessageCompanion(lottieValueCallback);
        this.WakelockPlusApiCompanion = a;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final void ToggleMessageCompanion() {
        if (this.ColorUtils != null) {
            super.ToggleMessageCompanion();
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final A IsEnabledMessage() {
        LottieValueCallback<A> lottieValueCallback = this.ColorUtils;
        A a = this.WakelockPlusApiCompanion;
        return lottieValueCallback.IsEnabledMessage(lottieValueCallback.ColorUtilsCompanion.ColorUtilsCompanion(0.0f, 0.0f, a, a, this.IsEnabledMessage, this.IsEnabledMessage, this.IsEnabledMessage));
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    final A ColorUtilsCompanion(Keyframe<K> keyframe, float f) {
        return IsEnabledMessage();
    }
}
