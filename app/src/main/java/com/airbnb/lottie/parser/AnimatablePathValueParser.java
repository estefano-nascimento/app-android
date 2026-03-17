package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatablePathValue;
import com.airbnb.lottie.model.animatable.AnimatableSplitDimensionPathValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class AnimatablePathValueParser {
    private static JsonReader.Options FlutterError = JsonReader.Options.FlutterError("k", "x", "y");

    private AnimatablePathValueParser() {
    }

    public static AnimatablePathValue IsEnabledMessageCompanion(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.WakelockPlusApiCompanionExternalSyntheticLambda1() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.FlutterError();
            while (jsonReader.IsEnabledMessageCompanion()) {
                arrayList.add(PathKeyframeParser.ColorUtils(jsonReader, lottieComposition));
            }
            jsonReader.ColorUtils();
            KeyframesParser.ColorUtilsCompanion(arrayList);
        } else {
            arrayList.add(new Keyframe(JsonUtils.ColorUtilsCompanion(jsonReader, Utils.IsEnabledMessageCompanion())));
        }
        return new AnimatablePathValue(arrayList);
    }

    static AnimatableValue<PointF, PointF> ColorUtilsCompanion(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        jsonReader.ColorUtilsCompanion();
        AnimatablePathValue animatablePathValueIsEnabledMessageCompanion = null;
        AnimatableFloatValue animatableFloatValueColorUtils = null;
        boolean z = false;
        AnimatableFloatValue animatableFloatValueColorUtils2 = null;
        while (jsonReader.WakelockPlusApiCompanionExternalSyntheticLambda1() != JsonReader.Token.END_OBJECT) {
            int iIsEnabledMessage = jsonReader.IsEnabledMessage(FlutterError);
            if (iIsEnabledMessage == 0) {
                animatablePathValueIsEnabledMessageCompanion = IsEnabledMessageCompanion(jsonReader, lottieComposition);
            } else if (iIsEnabledMessage != 1) {
                if (iIsEnabledMessage == 2) {
                    if (jsonReader.WakelockPlusApiCompanionExternalSyntheticLambda1() == JsonReader.Token.STRING) {
                        jsonReader.WakelockPlusApiCodec();
                        z = true;
                    } else {
                        animatableFloatValueColorUtils = AnimatableValueParser.ColorUtils(jsonReader, lottieComposition);
                    }
                } else {
                    jsonReader.WakelockPlusApiCompanioncodec2();
                    jsonReader.WakelockPlusApiCodec();
                }
            } else if (jsonReader.WakelockPlusApiCompanionExternalSyntheticLambda1() == JsonReader.Token.STRING) {
                jsonReader.WakelockPlusApiCodec();
                z = true;
            } else {
                animatableFloatValueColorUtils2 = AnimatableValueParser.ColorUtils(jsonReader, lottieComposition);
            }
        }
        jsonReader.IsEnabledMessage();
        if (z) {
            Logger.IsEnabledMessageCompanion("Lottie doesn't support expressions.");
            lottieComposition.WakelockPlusApiCompanionExternalSyntheticLambda0.add("Lottie doesn't support expressions.");
        }
        return animatablePathValueIsEnabledMessageCompanion != null ? animatablePathValueIsEnabledMessageCompanion : new AnimatableSplitDimensionPathValue(animatableFloatValueColorUtils2, animatableFloatValueColorUtils);
    }
}
