package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.value.Keyframe;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
public class SplitDimensionPathKeyframeAnimation extends BaseKeyframeAnimation<PointF, PointF> {
    private final PointF ColorUtilsCompanion;
    private final BaseKeyframeAnimation<Float, Float> Messages_gKt;
    private final BaseKeyframeAnimation<Float, Float> ToggleMessageCompanion;

    public SplitDimensionPathKeyframeAnimation(BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation, BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2) {
        super(Collections.emptyList());
        this.ColorUtilsCompanion = new PointF();
        this.Messages_gKt = baseKeyframeAnimation;
        this.ToggleMessageCompanion = baseKeyframeAnimation2;
        ColorUtils(this.IsEnabledMessage);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final void ColorUtils(float f) {
        this.Messages_gKt.ColorUtils(f);
        this.ToggleMessageCompanion.ColorUtils(f);
        this.ColorUtilsCompanion.set(this.Messages_gKt.IsEnabledMessage().floatValue(), this.ToggleMessageCompanion.IsEnabledMessage().floatValue());
        for (int i = 0; i < this.IsEnabledMessageCompanion.size(); i++) {
            this.IsEnabledMessageCompanion.get(i).onValueChanged();
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final /* bridge */ /* synthetic */ PointF IsEnabledMessage() {
        return this.ColorUtilsCompanion;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    final /* bridge */ /* synthetic */ PointF ColorUtilsCompanion(Keyframe<PointF> keyframe, float f) {
        return this.ColorUtilsCompanion;
    }
}
