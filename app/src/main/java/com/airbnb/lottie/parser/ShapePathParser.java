package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.content.ShapePath;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
class ShapePathParser {
    static JsonReader.Options ColorUtilsCompanion = JsonReader.Options.FlutterError("nm", "ind", "ks", "hd");

    private ShapePathParser() {
    }

    static ShapePath ColorUtils(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        String strWakelockPlusApiCompanion = null;
        int iToggleMessageCompanion = 0;
        boolean zToggleMessage = false;
        AnimatableShapeValue animatableShapeValueMessages_gKt = null;
        while (jsonReader.IsEnabledMessageCompanion()) {
            int iIsEnabledMessage = jsonReader.IsEnabledMessage(ColorUtilsCompanion);
            if (iIsEnabledMessage == 0) {
                strWakelockPlusApiCompanion = jsonReader.WakelockPlusApiCompanion();
            } else if (iIsEnabledMessage == 1) {
                iToggleMessageCompanion = jsonReader.ToggleMessageCompanion();
            } else if (iIsEnabledMessage == 2) {
                animatableShapeValueMessages_gKt = AnimatableValueParser.Messages_gKt(jsonReader, lottieComposition);
            } else if (iIsEnabledMessage == 3) {
                zToggleMessage = jsonReader.ToggleMessage();
            } else {
                jsonReader.WakelockPlusApiCodec();
            }
        }
        return new ShapePath(strWakelockPlusApiCompanion, iToggleMessageCompanion, animatableShapeValueMessages_gKt, zToggleMessage);
    }
}
