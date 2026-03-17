package com.airbnb.lottie.value;

import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes9.dex */
public class LottieInterpolatedFloatValue extends LottieInterpolatedValue<Float> {
    @Override // com.airbnb.lottie.value.LottieInterpolatedValue
    final /* synthetic */ Float ColorUtilsCompanion(Float f, Float f2, float f3) {
        return Float.valueOf(MiscUtils.IsEnabledMessageCompanion(f.floatValue(), f2.floatValue(), f3));
    }
}
