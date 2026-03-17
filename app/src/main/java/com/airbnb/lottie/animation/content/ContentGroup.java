package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.KeyPathElement;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ContentGroup implements DrawingContent, PathContent, BaseKeyframeAnimation.AnimationListener, KeyPathElement {
    private final boolean ColorUtils;
    final Matrix ColorUtilsCompanion;
    private final LottieDrawable FlutterError;
    TransformKeyframeAnimation IsEnabledMessage;
    private final List<Content> IsEnabledMessageCompanion;
    private final Path ToggleMessage;
    private final RectF ToggleMessageCompanion;
    private List<PathContent> WakelockPlusApi;
    private final String WakelockPlusApiCompanion;

    private static List<Content> IsEnabledMessageCompanion(LottieDrawable lottieDrawable, BaseLayer baseLayer, List<ContentModel> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            Content content = list.get(i).toContent(lottieDrawable, baseLayer);
            if (content != null) {
                arrayList.add(content);
            }
        }
        return arrayList;
    }

    private static AnimatableTransform IsEnabledMessageCompanion(List<ContentModel> list) {
        for (int i = 0; i < list.size(); i++) {
            ContentModel contentModel = list.get(i);
            if (contentModel instanceof AnimatableTransform) {
                return (AnimatableTransform) contentModel;
            }
        }
        return null;
    }

    public ContentGroup(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeGroup shapeGroup) {
        this(lottieDrawable, baseLayer, shapeGroup.getName(), shapeGroup.isHidden(), IsEnabledMessageCompanion(lottieDrawable, baseLayer, shapeGroup.getItems()), IsEnabledMessageCompanion(shapeGroup.getItems()));
    }

    ContentGroup(LottieDrawable lottieDrawable, BaseLayer baseLayer, String str, boolean z, List<Content> list, AnimatableTransform animatableTransform) {
        this.ColorUtilsCompanion = new Matrix();
        this.ToggleMessage = new Path();
        this.ToggleMessageCompanion = new RectF();
        this.WakelockPlusApiCompanion = str;
        this.FlutterError = lottieDrawable;
        this.ColorUtils = z;
        this.IsEnabledMessageCompanion = list;
        if (animatableTransform != null) {
            TransformKeyframeAnimation transformKeyframeAnimationCreateAnimation = animatableTransform.createAnimation();
            this.IsEnabledMessage = transformKeyframeAnimationCreateAnimation;
            transformKeyframeAnimationCreateAnimation.ColorUtils(baseLayer);
            this.IsEnabledMessage.IsEnabledMessage(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            Content content = list.get(size);
            if (content instanceof GreedyContent) {
                arrayList.add((GreedyContent) content);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((GreedyContent) arrayList.get(size2)).ColorUtilsCompanion(list.listIterator(list.size()));
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public void onValueChanged() {
        this.FlutterError.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.IsEnabledMessageCompanion.size());
        arrayList.addAll(list);
        for (int size = this.IsEnabledMessageCompanion.size() - 1; size >= 0; size--) {
            Content content = this.IsEnabledMessageCompanion.get(size);
            content.setContents(arrayList, this.IsEnabledMessageCompanion.subList(0, size));
            arrayList.add(content);
        }
    }

    final List<PathContent> IsEnabledMessageCompanion() {
        if (this.WakelockPlusApi == null) {
            this.WakelockPlusApi = new ArrayList();
            for (int i = 0; i < this.IsEnabledMessageCompanion.size(); i++) {
                Content content = this.IsEnabledMessageCompanion.get(i);
                if (content instanceof PathContent) {
                    this.WakelockPlusApi.add((PathContent) content);
                }
            }
        }
        return this.WakelockPlusApi;
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    public final Path ColorUtils() {
        this.ColorUtilsCompanion.reset();
        TransformKeyframeAnimation transformKeyframeAnimation = this.IsEnabledMessage;
        if (transformKeyframeAnimation != null) {
            this.ColorUtilsCompanion.set(transformKeyframeAnimation.ColorUtilsCompanion());
        }
        this.ToggleMessage.reset();
        if (this.ColorUtils) {
            return this.ToggleMessage;
        }
        for (int size = this.IsEnabledMessageCompanion.size() - 1; size >= 0; size--) {
            Content content = this.IsEnabledMessageCompanion.get(size);
            if (content instanceof PathContent) {
                this.ToggleMessage.addPath(((PathContent) content).ColorUtils(), this.ColorUtilsCompanion);
            }
        }
        return this.ToggleMessage;
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void draw(Canvas canvas, Matrix matrix, int i) {
        if (this.ColorUtils) {
            return;
        }
        this.ColorUtilsCompanion.set(matrix);
        TransformKeyframeAnimation transformKeyframeAnimation = this.IsEnabledMessage;
        if (transformKeyframeAnimation != null) {
            this.ColorUtilsCompanion.preConcat(transformKeyframeAnimation.ColorUtilsCompanion());
            i = (int) (((((this.IsEnabledMessage.ColorUtilsCompanion == null ? 100 : this.IsEnabledMessage.ColorUtilsCompanion.IsEnabledMessage().intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        for (int size = this.IsEnabledMessageCompanion.size() - 1; size >= 0; size--) {
            Content content = this.IsEnabledMessageCompanion.get(size);
            if (content instanceof DrawingContent) {
                ((DrawingContent) content).draw(canvas, this.ColorUtilsCompanion, i);
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        this.ColorUtilsCompanion.set(matrix);
        TransformKeyframeAnimation transformKeyframeAnimation = this.IsEnabledMessage;
        if (transformKeyframeAnimation != null) {
            this.ColorUtilsCompanion.preConcat(transformKeyframeAnimation.ColorUtilsCompanion());
        }
        this.ToggleMessageCompanion.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.IsEnabledMessageCompanion.size() - 1; size >= 0; size--) {
            Content content = this.IsEnabledMessageCompanion.get(size);
            if (content instanceof DrawingContent) {
                ((DrawingContent) content).getBounds(this.ToggleMessageCompanion, this.ColorUtilsCompanion, z);
                rectF.union(this.ToggleMessageCompanion);
            }
        }
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        if (keyPath.matches(getName(), i)) {
            if (!"__container".equals(getName())) {
                keyPath2 = keyPath2.addKey(getName());
                if (keyPath.fullyResolvesTo(getName(), i)) {
                    list.add(keyPath2.resolve(this));
                }
            }
            if (keyPath.propagateToChildren(getName(), i)) {
                int iIncrementDepthBy = keyPath.incrementDepthBy(getName(), i);
                for (int i2 = 0; i2 < this.IsEnabledMessageCompanion.size(); i2++) {
                    Content content = this.IsEnabledMessageCompanion.get(i2);
                    if (content instanceof KeyPathElement) {
                        ((KeyPathElement) content).resolveKeyPath(keyPath, i + iIncrementDepthBy, list, keyPath2);
                    }
                }
            }
        }
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t, LottieValueCallback<T> lottieValueCallback) {
        TransformKeyframeAnimation transformKeyframeAnimation = this.IsEnabledMessage;
        if (transformKeyframeAnimation != null) {
            transformKeyframeAnimation.IsEnabledMessageCompanion(t, lottieValueCallback);
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.WakelockPlusApiCompanion;
    }
}
