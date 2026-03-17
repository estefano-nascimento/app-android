package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.dynamiclinks.DynamicLink;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
class PolystarShapeParser {
    private static final JsonReader.Options FlutterError = JsonReader.Options.FlutterError("nm", "sy", DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, TtmlNode.TAG_P, "r", "or", "os", "ir", "is", "hd");

    private PolystarShapeParser() {
    }

    static PolystarShape IsEnabledMessageCompanion(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        String strWakelockPlusApiCompanion = null;
        PolystarShape.Type typeForValue = null;
        AnimatableFloatValue animatableFloatValueFlutterError = null;
        AnimatableValue<PointF, PointF> animatableValueColorUtilsCompanion = null;
        AnimatableFloatValue animatableFloatValueFlutterError2 = null;
        AnimatableFloatValue animatableFloatValueColorUtils = null;
        AnimatableFloatValue animatableFloatValueColorUtils2 = null;
        AnimatableFloatValue animatableFloatValueFlutterError3 = null;
        AnimatableFloatValue animatableFloatValueFlutterError4 = null;
        boolean zToggleMessage = false;
        while (jsonReader.IsEnabledMessageCompanion()) {
            switch (jsonReader.IsEnabledMessage(FlutterError)) {
                case 0:
                    strWakelockPlusApiCompanion = jsonReader.WakelockPlusApiCompanion();
                    break;
                case 1:
                    typeForValue = PolystarShape.Type.forValue(jsonReader.ToggleMessageCompanion());
                    break;
                case 2:
                    animatableFloatValueFlutterError = AnimatableValueParser.FlutterError(jsonReader, lottieComposition, false);
                    break;
                case 3:
                    animatableValueColorUtilsCompanion = AnimatablePathValueParser.ColorUtilsCompanion(jsonReader, lottieComposition);
                    break;
                case 4:
                    animatableFloatValueFlutterError2 = AnimatableValueParser.FlutterError(jsonReader, lottieComposition, false);
                    break;
                case 5:
                    animatableFloatValueColorUtils2 = AnimatableValueParser.ColorUtils(jsonReader, lottieComposition);
                    break;
                case 6:
                    animatableFloatValueFlutterError4 = AnimatableValueParser.FlutterError(jsonReader, lottieComposition, false);
                    break;
                case 7:
                    animatableFloatValueColorUtils = AnimatableValueParser.ColorUtils(jsonReader, lottieComposition);
                    break;
                case 8:
                    animatableFloatValueFlutterError3 = AnimatableValueParser.FlutterError(jsonReader, lottieComposition, false);
                    break;
                case 9:
                    zToggleMessage = jsonReader.ToggleMessage();
                    break;
                default:
                    jsonReader.WakelockPlusApiCompanioncodec2();
                    jsonReader.WakelockPlusApiCodec();
                    break;
            }
        }
        return new PolystarShape(strWakelockPlusApiCompanion, typeForValue, animatableFloatValueFlutterError, animatableValueColorUtilsCompanion, animatableFloatValueFlutterError2, animatableFloatValueColorUtils, animatableFloatValueColorUtils2, animatableFloatValueFlutterError3, animatableFloatValueFlutterError4, zToggleMessage);
    }
}
