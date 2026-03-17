package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class AnimatableTextPropertiesParser {
    private static JsonReader.Options ColorUtils = JsonReader.Options.FlutterError("a");
    private static JsonReader.Options IsEnabledMessageCompanion = JsonReader.Options.FlutterError("fc", "sc", "sw", "t");

    private AnimatableTextPropertiesParser() {
    }

    public static AnimatableTextProperties FlutterError(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        jsonReader.ColorUtilsCompanion();
        AnimatableTextProperties animatableTextProperties = null;
        while (jsonReader.IsEnabledMessageCompanion()) {
            if (jsonReader.IsEnabledMessage(ColorUtils) != 0) {
                jsonReader.WakelockPlusApiCompanioncodec2();
                jsonReader.WakelockPlusApiCodec();
            } else {
                jsonReader.ColorUtilsCompanion();
                AnimatableColorValue animatableColorValueFlutterError = null;
                AnimatableColorValue animatableColorValueFlutterError2 = null;
                AnimatableFloatValue animatableFloatValueColorUtils = null;
                AnimatableFloatValue animatableFloatValueColorUtils2 = null;
                while (jsonReader.IsEnabledMessageCompanion()) {
                    int iIsEnabledMessage = jsonReader.IsEnabledMessage(IsEnabledMessageCompanion);
                    if (iIsEnabledMessage == 0) {
                        animatableColorValueFlutterError = AnimatableValueParser.FlutterError(jsonReader, lottieComposition);
                    } else if (iIsEnabledMessage == 1) {
                        animatableColorValueFlutterError2 = AnimatableValueParser.FlutterError(jsonReader, lottieComposition);
                    } else if (iIsEnabledMessage == 2) {
                        animatableFloatValueColorUtils = AnimatableValueParser.ColorUtils(jsonReader, lottieComposition);
                    } else if (iIsEnabledMessage == 3) {
                        animatableFloatValueColorUtils2 = AnimatableValueParser.ColorUtils(jsonReader, lottieComposition);
                    } else {
                        jsonReader.WakelockPlusApiCompanioncodec2();
                        jsonReader.WakelockPlusApiCodec();
                    }
                }
                jsonReader.IsEnabledMessage();
                animatableTextProperties = new AnimatableTextProperties(animatableColorValueFlutterError, animatableColorValueFlutterError2, animatableFloatValueColorUtils, animatableFloatValueColorUtils2);
            }
        }
        jsonReader.IsEnabledMessage();
        return animatableTextProperties == null ? new AnimatableTextProperties(null, null, null, null) : animatableTextProperties;
    }
}
