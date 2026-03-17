package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
class FontParser {
    private static final JsonReader.Options IsEnabledMessageCompanion = JsonReader.Options.FlutterError("fFamily", "fName", "fStyle", "ascent");

    private FontParser() {
    }

    static Font ColorUtilsCompanion(JsonReader jsonReader) throws IOException {
        jsonReader.ColorUtilsCompanion();
        String strWakelockPlusApiCompanion = null;
        String strWakelockPlusApiCompanion2 = null;
        float fWakelockPlusApi = 0.0f;
        String strWakelockPlusApiCompanion3 = null;
        while (jsonReader.IsEnabledMessageCompanion()) {
            int iIsEnabledMessage = jsonReader.IsEnabledMessage(IsEnabledMessageCompanion);
            if (iIsEnabledMessage == 0) {
                strWakelockPlusApiCompanion = jsonReader.WakelockPlusApiCompanion();
            } else if (iIsEnabledMessage == 1) {
                strWakelockPlusApiCompanion3 = jsonReader.WakelockPlusApiCompanion();
            } else if (iIsEnabledMessage == 2) {
                strWakelockPlusApiCompanion2 = jsonReader.WakelockPlusApiCompanion();
            } else if (iIsEnabledMessage == 3) {
                fWakelockPlusApi = (float) jsonReader.WakelockPlusApi();
            } else {
                jsonReader.WakelockPlusApiCompanioncodec2();
                jsonReader.WakelockPlusApiCodec();
            }
        }
        jsonReader.IsEnabledMessage();
        return new Font(strWakelockPlusApiCompanion, strWakelockPlusApiCompanion3, strWakelockPlusApiCompanion2, fWakelockPlusApi);
    }
}
