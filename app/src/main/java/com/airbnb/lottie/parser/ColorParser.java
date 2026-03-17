package com.airbnb.lottie.parser;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class ColorParser implements ValueParser<Integer> {
    public static final ColorParser ColorUtilsCompanion = new ColorParser();

    private ColorParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    public final /* synthetic */ Integer ColorUtils(JsonReader jsonReader, float f) throws IOException {
        boolean z = jsonReader.WakelockPlusApiCompanionExternalSyntheticLambda1() == JsonReader.Token.BEGIN_ARRAY;
        if (z) {
            jsonReader.FlutterError();
        }
        double dWakelockPlusApi = jsonReader.WakelockPlusApi();
        double dWakelockPlusApi2 = jsonReader.WakelockPlusApi();
        double dWakelockPlusApi3 = jsonReader.WakelockPlusApi();
        double dWakelockPlusApi4 = jsonReader.WakelockPlusApi();
        if (z) {
            jsonReader.ColorUtils();
        }
        if (dWakelockPlusApi <= 1.0d && dWakelockPlusApi2 <= 1.0d && dWakelockPlusApi3 <= 1.0d && dWakelockPlusApi4 <= 1.0d) {
            dWakelockPlusApi *= 255.0d;
            dWakelockPlusApi2 *= 255.0d;
            dWakelockPlusApi3 *= 255.0d;
            dWakelockPlusApi4 *= 255.0d;
        }
        return Integer.valueOf(Color.argb((int) dWakelockPlusApi4, (int) dWakelockPlusApi, (int) dWakelockPlusApi2, (int) dWakelockPlusApi3));
    }
}
