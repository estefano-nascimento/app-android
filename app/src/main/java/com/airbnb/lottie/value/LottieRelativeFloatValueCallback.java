package com.airbnb.lottie.value;

import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes9.dex */
public class LottieRelativeFloatValueCallback extends LottieValueCallback<Float> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.value.LottieValueCallback
    public final /* synthetic */ Float IsEnabledMessage(LottieFrameInfo<Float> lottieFrameInfo) {
        float fIsEnabledMessageCompanion = MiscUtils.IsEnabledMessageCompanion(lottieFrameInfo.ColorUtils.floatValue(), lottieFrameInfo.FlutterError.floatValue(), lottieFrameInfo.IsEnabledMessageCompanion);
        if (this.IsEnabledMessage != 0) {
            return Float.valueOf(fIsEnabledMessageCompanion + ((Float) this.IsEnabledMessage).floatValue());
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }
}
