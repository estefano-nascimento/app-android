package com.airbnb.lottie.value;

import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes9.dex */
public class LottieRelativeIntegerValueCallback extends LottieValueCallback<Integer> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.value.LottieValueCallback
    public final /* synthetic */ Integer IsEnabledMessage(LottieFrameInfo<Integer> lottieFrameInfo) {
        int iIsEnabledMessageCompanion = MiscUtils.IsEnabledMessageCompanion(lottieFrameInfo.ColorUtils.intValue(), lottieFrameInfo.FlutterError.intValue(), lottieFrameInfo.IsEnabledMessageCompanion);
        if (this.IsEnabledMessage != 0) {
            return Integer.valueOf(iIsEnabledMessageCompanion + ((Integer) this.IsEnabledMessage).intValue());
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }
}
