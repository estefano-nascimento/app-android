package com.airbnb.lottie.value;

import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes9.dex */
public class LottieInterpolatedIntegerValue extends LottieInterpolatedValue<Integer> {
    @Override // com.airbnb.lottie.value.LottieInterpolatedValue
    final /* synthetic */ Integer ColorUtilsCompanion(Integer num, Integer num2, float f) {
        return Integer.valueOf(MiscUtils.IsEnabledMessageCompanion(num.intValue(), num2.intValue(), f));
    }
}
