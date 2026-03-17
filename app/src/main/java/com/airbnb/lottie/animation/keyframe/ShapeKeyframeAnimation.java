package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ShapeKeyframeAnimation extends BaseKeyframeAnimation<ShapeData, Path> {
    private final Path ColorUtilsCompanion;
    private final ShapeData Messages_gKt;

    public ShapeKeyframeAnimation(List<Keyframe<ShapeData>> list) {
        super(list);
        this.Messages_gKt = new ShapeData();
        this.ColorUtilsCompanion = new Path();
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final /* synthetic */ Path ColorUtilsCompanion(Keyframe<ShapeData> keyframe, float f) {
        this.Messages_gKt.interpolateBetween(keyframe.ToggleMessage, keyframe.ColorUtils, f);
        MiscUtils.IsEnabledMessage(this.Messages_gKt, this.ColorUtilsCompanion);
        return this.ColorUtilsCompanion;
    }
}
