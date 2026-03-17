package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class FloatParser implements ValueParser<Float> {
    public static final FloatParser ColorUtils = new FloatParser();

    private FloatParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    public final /* synthetic */ Float ColorUtils(JsonReader jsonReader, float f) throws IOException {
        return Float.valueOf(JsonUtils.FlutterError(jsonReader) * f);
    }
}
