package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.parser.moshi.JsonReader;
import io.ktor.http.ContentDisposition;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
class FontCharacterParser {
    private static final JsonReader.Options IsEnabledMessage = JsonReader.Options.FlutterError("ch", ContentDisposition.Parameters.Size, "w", "style", "fFamily", "data");
    private static final JsonReader.Options ColorUtilsCompanion = JsonReader.Options.FlutterError("shapes");

    private FontCharacterParser() {
    }

    static FontCharacter ColorUtils(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.ColorUtilsCompanion();
        String strWakelockPlusApiCompanion = null;
        String strWakelockPlusApiCompanion2 = null;
        double dWakelockPlusApi = 0.0d;
        double dWakelockPlusApi2 = 0.0d;
        char cCharAt = 0;
        while (jsonReader.IsEnabledMessageCompanion()) {
            int iIsEnabledMessage = jsonReader.IsEnabledMessage(IsEnabledMessage);
            if (iIsEnabledMessage == 0) {
                cCharAt = jsonReader.WakelockPlusApiCompanion().charAt(0);
            } else if (iIsEnabledMessage == 1) {
                dWakelockPlusApi = jsonReader.WakelockPlusApi();
            } else if (iIsEnabledMessage == 2) {
                dWakelockPlusApi2 = jsonReader.WakelockPlusApi();
            } else if (iIsEnabledMessage == 3) {
                strWakelockPlusApiCompanion = jsonReader.WakelockPlusApiCompanion();
            } else if (iIsEnabledMessage == 4) {
                strWakelockPlusApiCompanion2 = jsonReader.WakelockPlusApiCompanion();
            } else if (iIsEnabledMessage == 5) {
                jsonReader.ColorUtilsCompanion();
                while (jsonReader.IsEnabledMessageCompanion()) {
                    if (jsonReader.IsEnabledMessage(ColorUtilsCompanion) == 0) {
                        jsonReader.FlutterError();
                        while (jsonReader.IsEnabledMessageCompanion()) {
                            arrayList.add((ShapeGroup) ContentModelParser.ColorUtilsCompanion(jsonReader, lottieComposition));
                        }
                        jsonReader.ColorUtils();
                    } else {
                        jsonReader.WakelockPlusApiCompanioncodec2();
                        jsonReader.WakelockPlusApiCodec();
                    }
                }
                jsonReader.IsEnabledMessage();
            } else {
                jsonReader.WakelockPlusApiCompanioncodec2();
                jsonReader.WakelockPlusApiCodec();
            }
        }
        jsonReader.IsEnabledMessage();
        return new FontCharacter(arrayList, cCharAt, dWakelockPlusApi, dWakelockPlusApi2, strWakelockPlusApiCompanion, strWakelockPlusApiCompanion2);
    }
}
