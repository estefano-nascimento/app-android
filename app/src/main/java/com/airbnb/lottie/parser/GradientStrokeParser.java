package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.content.GradientStroke;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
class GradientStrokeParser {
    private static JsonReader.Options IsEnabledMessageCompanion = JsonReader.Options.FlutterError("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");
    private static final JsonReader.Options IsEnabledMessage = JsonReader.Options.FlutterError(TtmlNode.TAG_P, "k");
    private static final JsonReader.Options FlutterError = JsonReader.Options.FlutterError("n", "v");

    private GradientStrokeParser() {
    }

    static GradientStroke IsEnabledMessageCompanion(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        AnimatableGradientColorValue animatableGradientColorValue;
        ArrayList arrayList = new ArrayList();
        float fWakelockPlusApi = 0.0f;
        String strWakelockPlusApiCompanion = null;
        GradientType gradientType = null;
        AnimatableGradientColorValue animatableGradientColorValueColorUtils = null;
        AnimatableIntegerValue animatableIntegerValueIsEnabledMessageCompanion = null;
        AnimatablePointValue animatablePointValueColorUtilsCompanion = null;
        AnimatablePointValue animatablePointValueColorUtilsCompanion2 = null;
        AnimatableFloatValue animatableFloatValueColorUtils = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        AnimatableFloatValue animatableFloatValue = null;
        boolean zToggleMessage = false;
        while (jsonReader.IsEnabledMessageCompanion()) {
            switch (jsonReader.IsEnabledMessage(IsEnabledMessageCompanion)) {
                case 0:
                    strWakelockPlusApiCompanion = jsonReader.WakelockPlusApiCompanion();
                    break;
                case 1:
                    jsonReader.ColorUtilsCompanion();
                    int iToggleMessageCompanion = -1;
                    while (jsonReader.IsEnabledMessageCompanion()) {
                        int iIsEnabledMessage = jsonReader.IsEnabledMessage(IsEnabledMessage);
                        if (iIsEnabledMessage != 0) {
                            animatableGradientColorValue = animatableGradientColorValueColorUtils;
                            if (iIsEnabledMessage == 1) {
                                animatableGradientColorValueColorUtils = AnimatableValueParser.ColorUtils(jsonReader, lottieComposition, iToggleMessageCompanion);
                            } else {
                                jsonReader.WakelockPlusApiCompanioncodec2();
                                jsonReader.WakelockPlusApiCodec();
                            }
                        } else {
                            animatableGradientColorValue = animatableGradientColorValueColorUtils;
                            iToggleMessageCompanion = jsonReader.ToggleMessageCompanion();
                        }
                        animatableGradientColorValueColorUtils = animatableGradientColorValue;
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
                    animatableFloatValueColorUtils = AnimatableValueParser.ColorUtils(jsonReader, lottieComposition);
                    break;
                case 7:
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.ToggleMessageCompanion() - 1];
                    break;
                case 8:
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.ToggleMessageCompanion() - 1];
                    break;
                case 9:
                    fWakelockPlusApi = (float) jsonReader.WakelockPlusApi();
                    break;
                case 10:
                    zToggleMessage = jsonReader.ToggleMessage();
                    break;
                case 11:
                    jsonReader.FlutterError();
                    while (jsonReader.IsEnabledMessageCompanion()) {
                        jsonReader.ColorUtilsCompanion();
                        AnimatableFloatValue animatableFloatValueColorUtils2 = null;
                        String strWakelockPlusApiCompanion2 = null;
                        while (jsonReader.IsEnabledMessageCompanion()) {
                            int iIsEnabledMessage2 = jsonReader.IsEnabledMessage(FlutterError);
                            if (iIsEnabledMessage2 != 0) {
                                AnimatableFloatValue animatableFloatValue2 = animatableFloatValue;
                                if (iIsEnabledMessage2 == 1) {
                                    animatableFloatValueColorUtils2 = AnimatableValueParser.ColorUtils(jsonReader, lottieComposition);
                                } else {
                                    jsonReader.WakelockPlusApiCompanioncodec2();
                                    jsonReader.WakelockPlusApiCodec();
                                }
                                animatableFloatValue = animatableFloatValue2;
                            } else {
                                strWakelockPlusApiCompanion2 = jsonReader.WakelockPlusApiCompanion();
                            }
                        }
                        AnimatableFloatValue animatableFloatValue3 = animatableFloatValue;
                        jsonReader.IsEnabledMessage();
                        String str = strWakelockPlusApiCompanion2;
                        if (str.equals("o")) {
                            animatableFloatValue = animatableFloatValueColorUtils2;
                        } else {
                            if (str.equals("d") || str.equals("g")) {
                                lottieComposition.WakelockPlusApi = true;
                                arrayList.add(animatableFloatValueColorUtils2);
                            }
                            animatableFloatValue = animatableFloatValue3;
                        }
                    }
                    AnimatableFloatValue animatableFloatValue4 = animatableFloatValue;
                    jsonReader.ColorUtils();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                    }
                    animatableFloatValue = animatableFloatValue4;
                    break;
                default:
                    jsonReader.WakelockPlusApiCompanioncodec2();
                    jsonReader.WakelockPlusApiCodec();
                    break;
            }
        }
        return new GradientStroke(strWakelockPlusApiCompanion, gradientType, animatableGradientColorValueColorUtils, animatableIntegerValueIsEnabledMessageCompanion, animatablePointValueColorUtilsCompanion, animatablePointValueColorUtilsCompanion2, animatableFloatValueColorUtils, lineCapType, lineJoinType, fWakelockPlusApi, arrayList, animatableFloatValue, zToggleMessage);
    }
}
