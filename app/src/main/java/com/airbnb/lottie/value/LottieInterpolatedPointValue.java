package com.airbnb.lottie.value;

import android.graphics.PointF;
import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes9.dex */
public class LottieInterpolatedPointValue extends LottieInterpolatedValue<PointF> {
    private final PointF IsEnabledMessageCompanion;

    @Override // com.airbnb.lottie.value.LottieInterpolatedValue
    final /* synthetic */ PointF ColorUtilsCompanion(PointF pointF, PointF pointF2, float f) {
        PointF pointF3 = pointF;
        PointF pointF4 = pointF2;
        this.IsEnabledMessageCompanion.set(MiscUtils.IsEnabledMessageCompanion(pointF3.x, pointF4.x, f), MiscUtils.IsEnabledMessageCompanion(pointF3.y, pointF4.y, f));
        return this.IsEnabledMessageCompanion;
    }
}
