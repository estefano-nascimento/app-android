package com.airbnb.lottie.animation.content;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class TrimPathContent implements Content, BaseKeyframeAnimation.AnimationListener {
    public final BaseKeyframeAnimation<?, Float> ColorUtils;
    public final BaseKeyframeAnimation<?, Float> ColorUtilsCompanion;
    public final boolean FlutterError;
    final List<BaseKeyframeAnimation.AnimationListener> IsEnabledMessage = new ArrayList();
    public final BaseKeyframeAnimation<?, Float> IsEnabledMessageCompanion;
    final ShapeTrimPath.Type WakelockPlusApi;
    private final String WakelockPlusApiCompanion;

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
    }

    public TrimPathContent(BaseLayer baseLayer, ShapeTrimPath shapeTrimPath) {
        this.WakelockPlusApiCompanion = shapeTrimPath.getName();
        this.FlutterError = shapeTrimPath.isHidden();
        this.WakelockPlusApi = shapeTrimPath.getType();
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationCreateAnimation = shapeTrimPath.getStart().createAnimation();
        this.IsEnabledMessageCompanion = baseKeyframeAnimationCreateAnimation;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationCreateAnimation2 = shapeTrimPath.getEnd().createAnimation();
        this.ColorUtilsCompanion = baseKeyframeAnimationCreateAnimation2;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationCreateAnimation3 = shapeTrimPath.getOffset().createAnimation();
        this.ColorUtils = baseKeyframeAnimationCreateAnimation3;
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation3);
        baseKeyframeAnimationCreateAnimation.IsEnabledMessageCompanion.add(this);
        baseKeyframeAnimationCreateAnimation2.IsEnabledMessageCompanion.add(this);
        baseKeyframeAnimationCreateAnimation3.IsEnabledMessageCompanion.add(this);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public void onValueChanged() {
        for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
            this.IsEnabledMessage.get(i).onValueChanged();
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.WakelockPlusApiCompanion;
    }
}
