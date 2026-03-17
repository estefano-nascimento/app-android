package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.model.content.ShapePath;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ShapeContent implements PathContent, BaseKeyframeAnimation.AnimationListener {
    private final boolean ColorUtils;
    private final String FlutterError;
    private boolean IsEnabledMessage;
    private final LottieDrawable IsEnabledMessageCompanion;
    private final BaseKeyframeAnimation<?, Path> WakelockPlusApi;
    private final Path ColorUtilsCompanion = new Path();
    private CompoundTrimPathContent WakelockPlusApiCompanion = new CompoundTrimPathContent();

    public ShapeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapePath shapePath) {
        this.FlutterError = shapePath.getName();
        this.ColorUtils = shapePath.isHidden();
        this.IsEnabledMessageCompanion = lottieDrawable;
        BaseKeyframeAnimation<ShapeData, Path> baseKeyframeAnimationCreateAnimation = shapePath.getShapePath().createAnimation();
        this.WakelockPlusApi = baseKeyframeAnimationCreateAnimation;
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        baseKeyframeAnimationCreateAnimation.IsEnabledMessageCompanion.add(this);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public void onValueChanged() {
        this.IsEnabledMessage = false;
        this.IsEnabledMessageCompanion.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
        for (int i = 0; i < list.size(); i++) {
            Content content = list.get(i);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.WakelockPlusApi == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.WakelockPlusApiCompanion.ColorUtilsCompanion.add(trimPathContent);
                    trimPathContent.IsEnabledMessage.add(this);
                }
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    public final Path ColorUtils() {
        if (this.IsEnabledMessage) {
            return this.ColorUtilsCompanion;
        }
        this.ColorUtilsCompanion.reset();
        if (this.ColorUtils) {
            this.IsEnabledMessage = true;
            return this.ColorUtilsCompanion;
        }
        this.ColorUtilsCompanion.set(this.WakelockPlusApi.IsEnabledMessage());
        this.ColorUtilsCompanion.setFillType(Path.FillType.EVEN_ODD);
        this.WakelockPlusApiCompanion.IsEnabledMessage(this.ColorUtilsCompanion);
        this.IsEnabledMessage = true;
        return this.ColorUtilsCompanion;
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.FlutterError;
    }
}
