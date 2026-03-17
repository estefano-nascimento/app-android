package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.Repeater;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.appsamurai.storyly.util.ui.blur.c;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
class RepeaterParser {
    private static JsonReader.Options ColorUtilsCompanion = JsonReader.Options.FlutterError("nm", c.c, "o", "tr", "hd");

    private RepeaterParser() {
    }

    static Repeater ColorUtils(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        String strWakelockPlusApiCompanion = null;
        AnimatableFloatValue animatableFloatValueFlutterError = null;
        AnimatableFloatValue animatableFloatValueFlutterError2 = null;
        AnimatableTransform animatableTransformColorUtilsCompanion = null;
        boolean zToggleMessage = false;
        while (jsonReader.IsEnabledMessageCompanion()) {
            int iIsEnabledMessage = jsonReader.IsEnabledMessage(ColorUtilsCompanion);
            if (iIsEnabledMessage == 0) {
                strWakelockPlusApiCompanion = jsonReader.WakelockPlusApiCompanion();
            } else if (iIsEnabledMessage == 1) {
                animatableFloatValueFlutterError = AnimatableValueParser.FlutterError(jsonReader, lottieComposition, false);
            } else if (iIsEnabledMessage == 2) {
                animatableFloatValueFlutterError2 = AnimatableValueParser.FlutterError(jsonReader, lottieComposition, false);
            } else if (iIsEnabledMessage == 3) {
                animatableTransformColorUtilsCompanion = AnimatableTransformParser.ColorUtilsCompanion(jsonReader, lottieComposition);
            } else if (iIsEnabledMessage == 4) {
                zToggleMessage = jsonReader.ToggleMessage();
            } else {
                jsonReader.WakelockPlusApiCodec();
            }
        }
        return new Repeater(strWakelockPlusApiCompanion, animatableFloatValueFlutterError, animatableFloatValueFlutterError2, animatableTransformColorUtilsCompanion, zToggleMessage);
    }
}
