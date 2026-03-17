package com.airbnb.lottie.value;

import android.graphics.PointF;
import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes9.dex */
public class LottieRelativePointValueCallback extends LottieValueCallback<PointF> {
    private final PointF ColorUtils = new PointF();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.value.LottieValueCallback
    public final /* synthetic */ PointF IsEnabledMessage(LottieFrameInfo<PointF> lottieFrameInfo) {
        this.ColorUtils.set(MiscUtils.IsEnabledMessageCompanion(lottieFrameInfo.ColorUtils.x, lottieFrameInfo.FlutterError.x, lottieFrameInfo.IsEnabledMessageCompanion), MiscUtils.IsEnabledMessageCompanion(lottieFrameInfo.ColorUtils.y, lottieFrameInfo.FlutterError.y, lottieFrameInfo.IsEnabledMessageCompanion));
        if (this.IsEnabledMessage == 0) {
            throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
        }
        PointF pointF = (PointF) this.IsEnabledMessage;
        this.ColorUtils.offset(pointF.x, pointF.y);
        return this.ColorUtils;
    }
}
