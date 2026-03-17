package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class GradientColorKeyframeAnimation extends KeyframeAnimation<GradientColor> {
    private final GradientColor ColorUtilsCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    final /* synthetic */ Object ColorUtilsCompanion(Keyframe keyframe, float f) {
        this.ColorUtilsCompanion.lerp((GradientColor) keyframe.ToggleMessage, (GradientColor) keyframe.ColorUtils, f);
        return this.ColorUtilsCompanion;
    }

    public GradientColorKeyframeAnimation(List<Keyframe<GradientColor>> list) {
        super(list);
        GradientColor gradientColor = list.get(0).ToggleMessage;
        int size = gradientColor != null ? gradientColor.getSize() : 0;
        this.ColorUtilsCompanion = new GradientColor(new float[size], new int[size]);
    }
}
