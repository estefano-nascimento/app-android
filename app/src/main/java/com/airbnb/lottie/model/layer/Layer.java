package com.airbnb.lottie.model.layer;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTextFrame;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.value.Keyframe;
import com.dynatrace.android.agent.Global;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class Layer {
    private final LottieComposition composition;
    private final boolean hidden;
    private final List<Keyframe<Float>> inOutKeyframes;
    private final long layerId;
    private final String layerName;
    private final LayerType layerType;
    private final List<Mask> masks;
    private final MatteType matteType;
    private final long parentId;
    private final int preCompHeight;
    private final int preCompWidth;
    private final String refId;
    private final List<ContentModel> shapes;
    private final int solidColor;
    private final int solidHeight;
    private final int solidWidth;
    private final float startFrame;
    private final AnimatableTextFrame text;
    private final AnimatableTextProperties textProperties;
    private final AnimatableFloatValue timeRemapping;
    private final float timeStretch;
    private final AnimatableTransform transform;

    public enum LayerType {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum MatteType {
        NONE,
        ADD,
        INVERT,
        UNKNOWN
    }

    public Layer(List<ContentModel> list, LottieComposition lottieComposition, String str, long j, LayerType layerType, long j2, String str2, List<Mask> list2, AnimatableTransform animatableTransform, int i, int i2, int i3, float f, float f2, int i4, int i5, AnimatableTextFrame animatableTextFrame, AnimatableTextProperties animatableTextProperties, List<Keyframe<Float>> list3, MatteType matteType, AnimatableFloatValue animatableFloatValue, boolean z) {
        this.shapes = list;
        this.composition = lottieComposition;
        this.layerName = str;
        this.layerId = j;
        this.layerType = layerType;
        this.parentId = j2;
        this.refId = str2;
        this.masks = list2;
        this.transform = animatableTransform;
        this.solidWidth = i;
        this.solidHeight = i2;
        this.solidColor = i3;
        this.timeStretch = f;
        this.startFrame = f2;
        this.preCompWidth = i4;
        this.preCompHeight = i5;
        this.text = animatableTextFrame;
        this.textProperties = animatableTextProperties;
        this.inOutKeyframes = list3;
        this.matteType = matteType;
        this.timeRemapping = animatableFloatValue;
        this.hidden = z;
    }

    public String toString() {
        return toString("");
    }

    public String toString(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(getName());
        sb.append(Global.NEWLINE);
        Layer layerFlutterError = this.composition.WakelockPlusApiCompanion.FlutterError(getParentId());
        if (layerFlutterError != null) {
            sb.append("\t\tParents: ");
            sb.append(layerFlutterError.getName());
            Layer layerFlutterError2 = this.composition.WakelockPlusApiCompanion.FlutterError(layerFlutterError.getParentId());
            while (layerFlutterError2 != null) {
                sb.append("->");
                sb.append(layerFlutterError2.getName());
                layerFlutterError2 = this.composition.WakelockPlusApiCompanion.FlutterError(layerFlutterError2.getParentId());
            }
            sb.append(str);
            sb.append(Global.NEWLINE);
        }
        if (!getMasks().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(getMasks().size());
            sb.append(Global.NEWLINE);
        }
        if (getSolidWidth() != 0 && getSolidHeight() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(getSolidWidth()), Integer.valueOf(getSolidHeight()), Integer.valueOf(getSolidColor())));
        }
        if (!this.shapes.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (ContentModel contentModel : this.shapes) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(contentModel);
                sb.append(Global.NEWLINE);
            }
        }
        return sb.toString();
    }

    float getStartProgress() {
        float f = this.startFrame;
        LottieComposition lottieComposition = this.composition;
        return f / (lottieComposition.ColorUtilsCompanion - lottieComposition.WakelockPlusApiCompanioncodec2);
    }

    public boolean isHidden() {
        return this.hidden;
    }

    AnimatableTransform getTransform() {
        return this.transform;
    }

    float getTimeStretch() {
        return this.timeStretch;
    }

    AnimatableFloatValue getTimeRemapping() {
        return this.timeRemapping;
    }

    AnimatableTextProperties getTextProperties() {
        return this.textProperties;
    }

    AnimatableTextFrame getText() {
        return this.text;
    }

    int getSolidWidth() {
        return this.solidWidth;
    }

    int getSolidHeight() {
        return this.solidHeight;
    }

    int getSolidColor() {
        return this.solidColor;
    }

    List<ContentModel> getShapes() {
        return this.shapes;
    }

    String getRefId() {
        return this.refId;
    }

    int getPreCompWidth() {
        return this.preCompWidth;
    }

    int getPreCompHeight() {
        return this.preCompHeight;
    }

    long getParentId() {
        return this.parentId;
    }

    String getName() {
        return this.layerName;
    }

    MatteType getMatteType() {
        return this.matteType;
    }

    List<Mask> getMasks() {
        return this.masks;
    }

    public LayerType getLayerType() {
        return this.layerType;
    }

    List<Keyframe<Float>> getInOutKeyframes() {
        return this.inOutKeyframes;
    }

    public long getId() {
        return this.layerId;
    }

    LottieComposition getComposition() {
        return this.composition;
    }
}
