package com.airbnb.lottie.value;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes9.dex */
abstract class LottieInterpolatedValue<T> extends LottieValueCallback<T> {
    private final T ColorUtils;
    private final Interpolator IsEnabledMessageCompanion;
    private final T WakelockPlusApi;

    abstract T ColorUtilsCompanion(T t, T t2, float f);

    @Override // com.airbnb.lottie.value.LottieValueCallback
    public final T IsEnabledMessage(LottieFrameInfo<T> lottieFrameInfo) {
        return ColorUtilsCompanion(this.WakelockPlusApi, this.ColorUtils, this.IsEnabledMessageCompanion.getInterpolation(lottieFrameInfo.ColorUtilsCompanion));
    }
}
