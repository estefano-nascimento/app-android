package com.airbnb.lottie.parser;

import android.graphics.Path;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.content.ShapeFill;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.appsamurai.storyly.util.ui.blur.c;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
class ShapeFillParser {
    private static final JsonReader.Options ColorUtils = JsonReader.Options.FlutterError("nm", c.c, "o", "fillEnabled", "r", "hd");

    private ShapeFillParser() {
    }

    static ShapeFill IsEnabledMessage(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        String strWakelockPlusApiCompanion = null;
        AnimatableColorValue animatableColorValueFlutterError = null;
        AnimatableIntegerValue animatableIntegerValueIsEnabledMessageCompanion = null;
        boolean zToggleMessage = false;
        boolean zToggleMessage2 = false;
        int iToggleMessageCompanion = 1;
        while (jsonReader.IsEnabledMessageCompanion()) {
            int iIsEnabledMessage = jsonReader.IsEnabledMessage(ColorUtils);
            if (iIsEnabledMessage == 0) {
                strWakelockPlusApiCompanion = jsonReader.WakelockPlusApiCompanion();
            } else if (iIsEnabledMessage == 1) {
                animatableColorValueFlutterError = AnimatableValueParser.FlutterError(jsonReader, lottieComposition);
            } else if (iIsEnabledMessage == 2) {
                animatableIntegerValueIsEnabledMessageCompanion = AnimatableValueParser.IsEnabledMessageCompanion(jsonReader, lottieComposition);
            } else if (iIsEnabledMessage == 3) {
                zToggleMessage = jsonReader.ToggleMessage();
            } else if (iIsEnabledMessage == 4) {
                iToggleMessageCompanion = jsonReader.ToggleMessageCompanion();
            } else if (iIsEnabledMessage == 5) {
                zToggleMessage2 = jsonReader.ToggleMessage();
            } else {
                jsonReader.WakelockPlusApiCompanioncodec2();
                jsonReader.WakelockPlusApiCodec();
            }
        }
        return new ShapeFill(strWakelockPlusApiCompanion, zToggleMessage, iToggleMessageCompanion == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, animatableColorValueFlutterError, animatableIntegerValueIsEnabledMessageCompanion, zToggleMessage2);
    }
}
