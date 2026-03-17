package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.content.RectangleShape;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
class RectangleShapeParser {
    private static JsonReader.Options ColorUtilsCompanion = JsonReader.Options.FlutterError("nm", TtmlNode.TAG_P, "s", "r", "hd");

    private RectangleShapeParser() {
    }

    static RectangleShape ColorUtils(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        String strWakelockPlusApiCompanion = null;
        AnimatableValue<PointF, PointF> animatableValueColorUtilsCompanion = null;
        AnimatablePointValue animatablePointValueColorUtilsCompanion = null;
        AnimatableFloatValue animatableFloatValueColorUtils = null;
        boolean zToggleMessage = false;
        while (jsonReader.IsEnabledMessageCompanion()) {
            int iIsEnabledMessage = jsonReader.IsEnabledMessage(ColorUtilsCompanion);
            if (iIsEnabledMessage == 0) {
                strWakelockPlusApiCompanion = jsonReader.WakelockPlusApiCompanion();
            } else if (iIsEnabledMessage == 1) {
                animatableValueColorUtilsCompanion = AnimatablePathValueParser.ColorUtilsCompanion(jsonReader, lottieComposition);
            } else if (iIsEnabledMessage == 2) {
                animatablePointValueColorUtilsCompanion = AnimatableValueParser.ColorUtilsCompanion(jsonReader, lottieComposition);
            } else if (iIsEnabledMessage == 3) {
                animatableFloatValueColorUtils = AnimatableValueParser.ColorUtils(jsonReader, lottieComposition);
            } else if (iIsEnabledMessage == 4) {
                zToggleMessage = jsonReader.ToggleMessage();
            } else {
                jsonReader.WakelockPlusApiCodec();
            }
        }
        return new RectangleShape(strWakelockPlusApiCompanion, animatableValueColorUtilsCompanion, animatablePointValueColorUtilsCompanion, animatableFloatValueColorUtils, zToggleMessage);
    }
}
