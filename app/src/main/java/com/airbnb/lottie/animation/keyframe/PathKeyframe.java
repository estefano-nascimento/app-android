package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;

/* JADX INFO: loaded from: classes4.dex */
public class PathKeyframe extends Keyframe<PointF> {
    Path FlutterError;
    private final Keyframe<PointF> WakelockPlusApiCompanionExternalSyntheticLambda1;

    public PathKeyframe(LottieComposition lottieComposition, Keyframe<PointF> keyframe) {
        super(lottieComposition, keyframe.ToggleMessage, keyframe.ColorUtils, keyframe.Messages_gKt, keyframe.WakelockPlusApi, keyframe.IsEnabledMessageCompanion);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = keyframe;
        FlutterError();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void FlutterError() {
        boolean z = (this.ColorUtils == 0 || this.ToggleMessage == 0 || !((PointF) this.ToggleMessage).equals(((PointF) this.ColorUtils).x, ((PointF) this.ColorUtils).y)) ? false : true;
        if (this.ColorUtils == 0 || z) {
            return;
        }
        this.FlutterError = Utils.FlutterError((PointF) this.ToggleMessage, (PointF) this.ColorUtils, this.WakelockPlusApiCompanionExternalSyntheticLambda1.WakelockPlusApiCompanion, this.WakelockPlusApiCompanionExternalSyntheticLambda1.ToggleMessageCompanion);
    }
}
