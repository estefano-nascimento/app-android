package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
class MergePathsParser {
    private static final JsonReader.Options IsEnabledMessageCompanion = JsonReader.Options.FlutterError("nm", "mm", "hd");

    private MergePathsParser() {
    }

    static MergePaths ColorUtilsCompanion(JsonReader jsonReader) throws IOException {
        String strWakelockPlusApiCompanion = null;
        boolean zToggleMessage = false;
        MergePaths.MergePathsMode mergePathsModeForId = null;
        while (jsonReader.IsEnabledMessageCompanion()) {
            int iIsEnabledMessage = jsonReader.IsEnabledMessage(IsEnabledMessageCompanion);
            if (iIsEnabledMessage == 0) {
                strWakelockPlusApiCompanion = jsonReader.WakelockPlusApiCompanion();
            } else if (iIsEnabledMessage == 1) {
                mergePathsModeForId = MergePaths.MergePathsMode.forId(jsonReader.ToggleMessageCompanion());
            } else if (iIsEnabledMessage == 2) {
                zToggleMessage = jsonReader.ToggleMessage();
            } else {
                jsonReader.WakelockPlusApiCompanioncodec2();
                jsonReader.WakelockPlusApiCodec();
            }
        }
        return new MergePaths(strWakelockPlusApiCompanion, mergePathsModeForId, zToggleMessage);
    }
}
