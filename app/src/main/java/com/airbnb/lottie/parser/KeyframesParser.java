package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.animation.keyframe.PathKeyframe;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.value.Keyframe;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class KeyframesParser {
    static JsonReader.Options FlutterError = JsonReader.Options.FlutterError("k");

    private KeyframesParser() {
    }

    static <T> List<Keyframe<T>> IsEnabledMessage(JsonReader jsonReader, LottieComposition lottieComposition, float f, ValueParser<T> valueParser) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.WakelockPlusApiCompanionExternalSyntheticLambda1() != JsonReader.Token.STRING) {
            jsonReader.ColorUtilsCompanion();
            while (jsonReader.IsEnabledMessageCompanion()) {
                if (jsonReader.IsEnabledMessage(FlutterError) == 0) {
                    if (jsonReader.WakelockPlusApiCompanionExternalSyntheticLambda1() == JsonReader.Token.BEGIN_ARRAY) {
                        jsonReader.FlutterError();
                        if (jsonReader.WakelockPlusApiCompanionExternalSyntheticLambda1() == JsonReader.Token.NUMBER) {
                            arrayList.add(KeyframeParser.IsEnabledMessage(jsonReader, lottieComposition, f, valueParser, false));
                        } else {
                            while (jsonReader.IsEnabledMessageCompanion()) {
                                arrayList.add(KeyframeParser.IsEnabledMessage(jsonReader, lottieComposition, f, valueParser, true));
                            }
                        }
                        jsonReader.ColorUtils();
                    } else {
                        arrayList.add(KeyframeParser.IsEnabledMessage(jsonReader, lottieComposition, f, valueParser, false));
                    }
                } else {
                    jsonReader.WakelockPlusApiCodec();
                }
            }
            jsonReader.IsEnabledMessage();
            ColorUtilsCompanion(arrayList);
            return arrayList;
        }
        Logger.IsEnabledMessageCompanion("Lottie doesn't support expressions.");
        lottieComposition.WakelockPlusApiCompanionExternalSyntheticLambda0.add("Lottie doesn't support expressions.");
        return arrayList;
    }

    public static <T> void ColorUtilsCompanion(List<? extends Keyframe<T>> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            Keyframe<T> keyframe = list.get(i2);
            i2++;
            Keyframe<T> keyframe2 = list.get(i2);
            keyframe.IsEnabledMessageCompanion = Float.valueOf(keyframe2.WakelockPlusApi);
            if (keyframe.ColorUtils == null && keyframe2.ToggleMessage != null) {
                keyframe.ColorUtils = keyframe2.ToggleMessage;
                if (keyframe instanceof PathKeyframe) {
                    ((PathKeyframe) keyframe).FlutterError();
                }
            }
        }
        Keyframe<T> keyframe3 = list.get(i);
        if ((keyframe3.ToggleMessage == null || keyframe3.ColorUtils == null) && list.size() > 1) {
            list.remove(keyframe3);
        }
    }
}
