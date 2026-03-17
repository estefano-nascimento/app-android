package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.content.CircleShape;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
class CircleShapeParser {
    private static JsonReader.Options IsEnabledMessageCompanion = JsonReader.Options.FlutterError("nm", TtmlNode.TAG_P, "s", "hd", "d");

    private CircleShapeParser() {
    }

    static CircleShape ColorUtils(JsonReader jsonReader, LottieComposition lottieComposition, int i) throws IOException {
        boolean z = i == 3;
        boolean zToggleMessage = false;
        String strWakelockPlusApiCompanion = null;
        AnimatableValue<PointF, PointF> animatableValueColorUtilsCompanion = null;
        AnimatablePointValue animatablePointValueColorUtilsCompanion = null;
        while (jsonReader.IsEnabledMessageCompanion()) {
            int iIsEnabledMessage = jsonReader.IsEnabledMessage(IsEnabledMessageCompanion);
            if (iIsEnabledMessage == 0) {
                strWakelockPlusApiCompanion = jsonReader.WakelockPlusApiCompanion();
            } else if (iIsEnabledMessage == 1) {
                animatableValueColorUtilsCompanion = AnimatablePathValueParser.ColorUtilsCompanion(jsonReader, lottieComposition);
            } else if (iIsEnabledMessage == 2) {
                animatablePointValueColorUtilsCompanion = AnimatableValueParser.ColorUtilsCompanion(jsonReader, lottieComposition);
            } else if (iIsEnabledMessage == 3) {
                zToggleMessage = jsonReader.ToggleMessage();
            } else if (iIsEnabledMessage == 4) {
                z = jsonReader.ToggleMessageCompanion() == 3;
            } else {
                jsonReader.WakelockPlusApiCompanioncodec2();
                jsonReader.WakelockPlusApiCodec();
            }
        }
        return new CircleShape(strWakelockPlusApiCompanion, animatableValueColorUtilsCompanion, animatablePointValueColorUtilsCompanion, z, zToggleMessage);
    }
}
