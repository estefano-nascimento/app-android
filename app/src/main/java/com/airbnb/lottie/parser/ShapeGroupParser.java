package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
class ShapeGroupParser {
    private static JsonReader.Options ColorUtilsCompanion = JsonReader.Options.FlutterError("nm", "hd", "it");

    private ShapeGroupParser() {
    }

    static ShapeGroup ColorUtils(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strWakelockPlusApiCompanion = null;
        boolean zToggleMessage = false;
        while (jsonReader.IsEnabledMessageCompanion()) {
            int iIsEnabledMessage = jsonReader.IsEnabledMessage(ColorUtilsCompanion);
            if (iIsEnabledMessage == 0) {
                strWakelockPlusApiCompanion = jsonReader.WakelockPlusApiCompanion();
            } else if (iIsEnabledMessage == 1) {
                zToggleMessage = jsonReader.ToggleMessage();
            } else if (iIsEnabledMessage == 2) {
                jsonReader.FlutterError();
                while (jsonReader.IsEnabledMessageCompanion()) {
                    ContentModel contentModelColorUtilsCompanion = ContentModelParser.ColorUtilsCompanion(jsonReader, lottieComposition);
                    if (contentModelColorUtilsCompanion != null) {
                        arrayList.add(contentModelColorUtilsCompanion);
                    }
                }
                jsonReader.ColorUtils();
            } else {
                jsonReader.WakelockPlusApiCodec();
            }
        }
        return new ShapeGroup(strWakelockPlusApiCompanion, arrayList, zToggleMessage);
    }
}
