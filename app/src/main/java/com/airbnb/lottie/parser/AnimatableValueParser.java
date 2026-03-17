package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.animatable.AnimatableScaleValue;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.animatable.AnimatableTextFrame;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.ScaleXY;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AnimatableValueParser {
    private AnimatableValueParser() {
    }

    public static AnimatableFloatValue FlutterError(JsonReader jsonReader, LottieComposition lottieComposition, boolean z) throws IOException {
        return new AnimatableFloatValue(KeyframesParser.IsEnabledMessage(jsonReader, lottieComposition, 1.0f, FloatParser.ColorUtils));
    }

    static AnimatableIntegerValue IsEnabledMessageCompanion(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        return new AnimatableIntegerValue(KeyframesParser.IsEnabledMessage(jsonReader, lottieComposition, 1.0f, IntegerParser.IsEnabledMessage));
    }

    static AnimatablePointValue ColorUtilsCompanion(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        return new AnimatablePointValue(KeyframesParser.IsEnabledMessage(jsonReader, lottieComposition, Utils.IsEnabledMessageCompanion(), PointFParser.ColorUtilsCompanion));
    }

    static AnimatableScaleValue ToggleMessageCompanion(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        return new AnimatableScaleValue((List<Keyframe<ScaleXY>>) KeyframesParser.IsEnabledMessage(jsonReader, lottieComposition, 1.0f, ScaleXYParser.IsEnabledMessage));
    }

    static AnimatableShapeValue Messages_gKt(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        return new AnimatableShapeValue(KeyframesParser.IsEnabledMessage(jsonReader, lottieComposition, Utils.IsEnabledMessageCompanion(), ShapeDataParser.IsEnabledMessage));
    }

    static AnimatableTextFrame IsEnabledMessage(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        return new AnimatableTextFrame(KeyframesParser.IsEnabledMessage(jsonReader, lottieComposition, 1.0f, DocumentDataParser.ColorUtils));
    }

    static AnimatableColorValue FlutterError(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        return new AnimatableColorValue(KeyframesParser.IsEnabledMessage(jsonReader, lottieComposition, 1.0f, ColorParser.ColorUtilsCompanion));
    }

    static AnimatableGradientColorValue ColorUtils(JsonReader jsonReader, LottieComposition lottieComposition, int i) throws IOException {
        return new AnimatableGradientColorValue(KeyframesParser.IsEnabledMessage(jsonReader, lottieComposition, 1.0f, new GradientColorParser(i)));
    }

    public static AnimatableFloatValue ColorUtils(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        return new AnimatableFloatValue(KeyframesParser.IsEnabledMessage(jsonReader, lottieComposition, Utils.IsEnabledMessageCompanion(), FloatParser.ColorUtils));
    }
}
