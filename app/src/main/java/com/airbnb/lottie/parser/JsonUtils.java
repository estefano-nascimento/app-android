package com.airbnb.lottie.parser;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class JsonUtils {
    private static final JsonReader.Options FlutterError = JsonReader.Options.FlutterError("x", "y");

    private JsonUtils() {
    }

    static int ColorUtils(JsonReader jsonReader) throws IOException {
        jsonReader.FlutterError();
        int iWakelockPlusApi = (int) (jsonReader.WakelockPlusApi() * 255.0d);
        int iWakelockPlusApi2 = (int) (jsonReader.WakelockPlusApi() * 255.0d);
        int iWakelockPlusApi3 = (int) (jsonReader.WakelockPlusApi() * 255.0d);
        while (jsonReader.IsEnabledMessageCompanion()) {
            jsonReader.WakelockPlusApiCodec();
        }
        jsonReader.ColorUtils();
        return Color.argb(255, iWakelockPlusApi, iWakelockPlusApi2, iWakelockPlusApi3);
    }

    static List<PointF> ColorUtils(JsonReader jsonReader, float f) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.FlutterError();
        while (jsonReader.WakelockPlusApiCompanionExternalSyntheticLambda1() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.FlutterError();
            arrayList.add(ColorUtilsCompanion(jsonReader, f));
            jsonReader.ColorUtils();
        }
        jsonReader.ColorUtils();
        return arrayList;
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.parser.JsonUtils$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IsEnabledMessage;

        static {
            int[] iArr = new int[JsonReader.Token.values().length];
            IsEnabledMessage = iArr;
            try {
                iArr[JsonReader.Token.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessage[JsonReader.Token.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessage[JsonReader.Token.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static PointF ColorUtilsCompanion(JsonReader jsonReader, float f) throws IOException {
        int i = AnonymousClass1.IsEnabledMessage[jsonReader.WakelockPlusApiCompanionExternalSyntheticLambda1().ordinal()];
        if (i == 1) {
            float fWakelockPlusApi = (float) jsonReader.WakelockPlusApi();
            float fWakelockPlusApi2 = (float) jsonReader.WakelockPlusApi();
            while (jsonReader.IsEnabledMessageCompanion()) {
                jsonReader.WakelockPlusApiCodec();
            }
            return new PointF(fWakelockPlusApi * f, fWakelockPlusApi2 * f);
        }
        if (i == 2) {
            jsonReader.FlutterError();
            float fWakelockPlusApi3 = (float) jsonReader.WakelockPlusApi();
            float fWakelockPlusApi4 = (float) jsonReader.WakelockPlusApi();
            while (jsonReader.WakelockPlusApiCompanionExternalSyntheticLambda1() != JsonReader.Token.END_ARRAY) {
                jsonReader.WakelockPlusApiCodec();
            }
            jsonReader.ColorUtils();
            return new PointF(fWakelockPlusApi3 * f, fWakelockPlusApi4 * f);
        }
        if (i != 3) {
            StringBuilder sb = new StringBuilder("Unknown point starts with ");
            sb.append(jsonReader.WakelockPlusApiCompanionExternalSyntheticLambda1());
            throw new IllegalArgumentException(sb.toString());
        }
        jsonReader.ColorUtilsCompanion();
        float fFlutterError = 0.0f;
        float fFlutterError2 = 0.0f;
        while (jsonReader.IsEnabledMessageCompanion()) {
            int iIsEnabledMessage = jsonReader.IsEnabledMessage(FlutterError);
            if (iIsEnabledMessage == 0) {
                fFlutterError = FlutterError(jsonReader);
            } else if (iIsEnabledMessage == 1) {
                fFlutterError2 = FlutterError(jsonReader);
            } else {
                jsonReader.WakelockPlusApiCompanioncodec2();
                jsonReader.WakelockPlusApiCodec();
            }
        }
        jsonReader.IsEnabledMessage();
        return new PointF(fFlutterError * f, fFlutterError2 * f);
    }

    static float FlutterError(JsonReader jsonReader) throws IOException {
        JsonReader.Token tokenWakelockPlusApiCompanionExternalSyntheticLambda1 = jsonReader.WakelockPlusApiCompanionExternalSyntheticLambda1();
        int i = AnonymousClass1.IsEnabledMessage[tokenWakelockPlusApiCompanionExternalSyntheticLambda1.ordinal()];
        if (i == 1) {
            return (float) jsonReader.WakelockPlusApi();
        }
        if (i == 2) {
            jsonReader.FlutterError();
            float fWakelockPlusApi = (float) jsonReader.WakelockPlusApi();
            while (jsonReader.IsEnabledMessageCompanion()) {
                jsonReader.WakelockPlusApiCodec();
            }
            jsonReader.ColorUtils();
            return fWakelockPlusApi;
        }
        StringBuilder sb = new StringBuilder("Unknown value for token of type ");
        sb.append(tokenWakelockPlusApiCompanionExternalSyntheticLambda1);
        throw new IllegalArgumentException(sb.toString());
    }
}
