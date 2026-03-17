package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.ScaleXY;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class ScaleXYParser implements ValueParser<ScaleXY> {
    public static final ScaleXYParser IsEnabledMessage = new ScaleXYParser();

    private ScaleXYParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    public final /* synthetic */ ScaleXY ColorUtils(JsonReader jsonReader, float f) throws IOException {
        boolean z = jsonReader.WakelockPlusApiCompanionExternalSyntheticLambda1() == JsonReader.Token.BEGIN_ARRAY;
        if (z) {
            jsonReader.FlutterError();
        }
        float fWakelockPlusApi = (float) jsonReader.WakelockPlusApi();
        float fWakelockPlusApi2 = (float) jsonReader.WakelockPlusApi();
        while (jsonReader.IsEnabledMessageCompanion()) {
            jsonReader.WakelockPlusApiCodec();
        }
        if (z) {
            jsonReader.ColorUtils();
        }
        return new ScaleXY((fWakelockPlusApi / 100.0f) * f, (fWakelockPlusApi2 / 100.0f) * f);
    }
}
