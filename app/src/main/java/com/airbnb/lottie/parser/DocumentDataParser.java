package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class DocumentDataParser implements ValueParser<DocumentData> {
    public static final DocumentDataParser ColorUtils = new DocumentDataParser();
    private static final JsonReader.Options IsEnabledMessage = JsonReader.Options.FlutterError("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of");

    private DocumentDataParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    public final /* synthetic */ DocumentData ColorUtils(JsonReader jsonReader, float f) throws IOException {
        DocumentData.Justification justification = DocumentData.Justification.CENTER;
        jsonReader.ColorUtilsCompanion();
        DocumentData.Justification justification2 = justification;
        String strWakelockPlusApiCompanion = null;
        String strWakelockPlusApiCompanion2 = null;
        double dWakelockPlusApi = 0.0d;
        double dWakelockPlusApi2 = 0.0d;
        double dWakelockPlusApi3 = 0.0d;
        double dWakelockPlusApi4 = 0.0d;
        int iToggleMessageCompanion = 0;
        int iColorUtils = 0;
        int iColorUtils2 = 0;
        boolean zToggleMessage = true;
        while (jsonReader.IsEnabledMessageCompanion()) {
            switch (jsonReader.IsEnabledMessage(IsEnabledMessage)) {
                case 0:
                    strWakelockPlusApiCompanion = jsonReader.WakelockPlusApiCompanion();
                    break;
                case 1:
                    strWakelockPlusApiCompanion2 = jsonReader.WakelockPlusApiCompanion();
                    break;
                case 2:
                    dWakelockPlusApi = jsonReader.WakelockPlusApi();
                    break;
                case 3:
                    int iToggleMessageCompanion2 = jsonReader.ToggleMessageCompanion();
                    if (iToggleMessageCompanion2 > DocumentData.Justification.CENTER.ordinal() || iToggleMessageCompanion2 < 0) {
                        justification2 = DocumentData.Justification.CENTER;
                    } else {
                        justification2 = DocumentData.Justification.values()[iToggleMessageCompanion2];
                    }
                    break;
                case 4:
                    iToggleMessageCompanion = jsonReader.ToggleMessageCompanion();
                    break;
                case 5:
                    dWakelockPlusApi2 = jsonReader.WakelockPlusApi();
                    break;
                case 6:
                    dWakelockPlusApi3 = jsonReader.WakelockPlusApi();
                    break;
                case 7:
                    iColorUtils = JsonUtils.ColorUtils(jsonReader);
                    break;
                case 8:
                    iColorUtils2 = JsonUtils.ColorUtils(jsonReader);
                    break;
                case 9:
                    dWakelockPlusApi4 = jsonReader.WakelockPlusApi();
                    break;
                case 10:
                    zToggleMessage = jsonReader.ToggleMessage();
                    break;
                default:
                    jsonReader.WakelockPlusApiCompanioncodec2();
                    jsonReader.WakelockPlusApiCodec();
                    break;
            }
        }
        jsonReader.IsEnabledMessage();
        return new DocumentData(strWakelockPlusApiCompanion, strWakelockPlusApiCompanion2, dWakelockPlusApi, justification2, iToggleMessageCompanion, dWakelockPlusApi2, dWakelockPlusApi3, iColorUtils, iColorUtils2, dWakelockPlusApi4, zToggleMessage);
    }
}
