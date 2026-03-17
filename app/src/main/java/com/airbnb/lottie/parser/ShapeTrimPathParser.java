package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
class ShapeTrimPathParser {
    private static JsonReader.Options FlutterError = JsonReader.Options.FlutterError("s", "e", "o", "nm", "m", "hd");

    private ShapeTrimPathParser() {
    }

    static ShapeTrimPath IsEnabledMessageCompanion(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        String strWakelockPlusApiCompanion = null;
        ShapeTrimPath.Type typeForId = null;
        AnimatableFloatValue animatableFloatValueFlutterError = null;
        AnimatableFloatValue animatableFloatValueFlutterError2 = null;
        AnimatableFloatValue animatableFloatValueFlutterError3 = null;
        boolean zToggleMessage = false;
        while (jsonReader.IsEnabledMessageCompanion()) {
            int iIsEnabledMessage = jsonReader.IsEnabledMessage(FlutterError);
            if (iIsEnabledMessage == 0) {
                animatableFloatValueFlutterError = AnimatableValueParser.FlutterError(jsonReader, lottieComposition, false);
            } else if (iIsEnabledMessage == 1) {
                animatableFloatValueFlutterError2 = AnimatableValueParser.FlutterError(jsonReader, lottieComposition, false);
            } else if (iIsEnabledMessage == 2) {
                animatableFloatValueFlutterError3 = AnimatableValueParser.FlutterError(jsonReader, lottieComposition, false);
            } else if (iIsEnabledMessage == 3) {
                strWakelockPlusApiCompanion = jsonReader.WakelockPlusApiCompanion();
            } else if (iIsEnabledMessage == 4) {
                typeForId = ShapeTrimPath.Type.forId(jsonReader.ToggleMessageCompanion());
            } else if (iIsEnabledMessage == 5) {
                zToggleMessage = jsonReader.ToggleMessage();
            } else {
                jsonReader.WakelockPlusApiCodec();
            }
        }
        return new ShapeTrimPath(strWakelockPlusApiCompanion, typeForId, animatableFloatValueFlutterError, animatableFloatValueFlutterError2, animatableFloatValueFlutterError3, zToggleMessage);
    }
}
