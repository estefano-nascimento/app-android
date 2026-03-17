package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.content.ShapeData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MaskKeyframeAnimation {
    public final List<BaseKeyframeAnimation<Integer, Integer>> ColorUtilsCompanion;
    public final List<Mask> FlutterError;
    public final List<BaseKeyframeAnimation<ShapeData, Path>> IsEnabledMessageCompanion;

    public MaskKeyframeAnimation(List<Mask> list) {
        this.FlutterError = list;
        this.IsEnabledMessageCompanion = new ArrayList(list.size());
        this.ColorUtilsCompanion = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.IsEnabledMessageCompanion.add(list.get(i).getMaskPath().createAnimation());
            this.ColorUtilsCompanion.add(list.get(i).getOpacity().createAnimation());
        }
    }
}
