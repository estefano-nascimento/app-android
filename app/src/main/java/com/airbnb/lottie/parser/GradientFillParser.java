package com.airbnb.lottie.parser;

import android.graphics.Path;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.content.GradientFill;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
class GradientFillParser {
    private static final JsonReader.Options ColorUtilsCompanion = JsonReader.Options.FlutterError("nm", "g", "o", "t", "s", "e", "r", "hd");
    private static final JsonReader.Options IsEnabledMessageCompanion = JsonReader.Options.FlutterError(TtmlNode.TAG_P, "k");

    private GradientFillParser() {
    }

    static GradientFill FlutterError(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        Path.FillType fillType = Path.FillType.WINDING;
        String strWakelockPlusApiCompanion = null;
        GradientType gradientType = null;
        AnimatableGradientColorValue animatableGradientColorValueColorUtils = null;
        AnimatableIntegerValue animatableIntegerValueIsEnabledMessageCompanion = null;
        AnimatablePointValue animatablePointValueColorUtilsCompanion = null;
        AnimatablePointValue animatablePointValueColorUtilsCompanion2 = null;
        boolean zToggleMessage = false;
        while (jsonReader.IsEnabledMessageCompanion()) {
            switch (jsonReader.IsEnabledMessage(ColorUtilsCompanion)) {
                case 0:
                    strWakelockPlusApiCompanion = jsonReader.WakelockPlusApiCompanion();
                    break;
                case 1:
                    jsonReader.ColorUtilsCompanion();
                    int iToggleMessageCompanion = -1;
                    while (jsonReader.IsEnabledMessageCompanion()) {
                        int iIsEnabledMessage = jsonReader.IsEnabledMessage(IsEnabledMessageCompanion);
                        if (iIsEnabledMessage == 0) {
                            iToggleMessageCompanion = jsonReader.ToggleMessageCompanion();
                        } else if (iIsEnabledMessage == 1) {
                            animatableGradientColorValueColorUtils = AnimatableValueParser.ColorUtils(jsonReader, lottieComposition, iToggleMessageCompanion);
                        } else {
                            jsonReader.WakelockPlusApiCompanioncodec2();
                            jsonReader.WakelockPlusApiCodec();
                        }
                    }
                    jsonReader.IsEnabledMessage();
                    break;
                case 2:
                    animatableIntegerValueIsEnabledMessageCompanion = AnimatableValueParser.IsEnabledMessageCompanion(jsonReader, lottieComposition);
                    break;
                case 3:
                    gradientType = jsonReader.ToggleMessageCompanion() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    animatablePointValueColorUtilsCompanion = AnimatableValueParser.ColorUtilsCompanion(jsonReader, lottieComposition);
                    break;
                case 5:
                    animatablePointValueColorUtilsCompanion2 = AnimatableValueParser.ColorUtilsCompanion(jsonReader, lottieComposition);
                    break;
                case 6:
                    fillType = jsonReader.ToggleMessageCompanion() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zToggleMessage = jsonReader.ToggleMessage();
                    break;
                default:
                    jsonReader.WakelockPlusApiCompanioncodec2();
                    jsonReader.WakelockPlusApiCodec();
                    break;
            }
        }
        return new GradientFill(strWakelockPlusApiCompanion, gradientType, fillType, animatableGradientColorValueColorUtils, animatableIntegerValueIsEnabledMessageCompanion, animatablePointValueColorUtilsCompanion, animatablePointValueColorUtilsCompanion2, null, null, zToggleMessage);
    }
}
