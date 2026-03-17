package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class PointFParser implements ValueParser<PointF> {
    public static final PointFParser ColorUtilsCompanion = new PointFParser();

    private PointFParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    public final /* synthetic */ PointF ColorUtils(JsonReader jsonReader, float f) throws IOException {
        JsonReader.Token tokenWakelockPlusApiCompanionExternalSyntheticLambda1 = jsonReader.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (tokenWakelockPlusApiCompanionExternalSyntheticLambda1 == JsonReader.Token.BEGIN_ARRAY) {
            return JsonUtils.ColorUtilsCompanion(jsonReader, f);
        }
        if (tokenWakelockPlusApiCompanionExternalSyntheticLambda1 == JsonReader.Token.BEGIN_OBJECT) {
            return JsonUtils.ColorUtilsCompanion(jsonReader, f);
        }
        if (tokenWakelockPlusApiCompanionExternalSyntheticLambda1 == JsonReader.Token.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.WakelockPlusApi()) * f, ((float) jsonReader.WakelockPlusApi()) * f);
            while (jsonReader.IsEnabledMessageCompanion()) {
                jsonReader.WakelockPlusApiCodec();
            }
            return pointF;
        }
        StringBuilder sb = new StringBuilder("Cannot convert json to point. Next token is ");
        sb.append(tokenWakelockPlusApiCompanionExternalSyntheticLambda1);
        throw new IllegalArgumentException(sb.toString());
    }
}
