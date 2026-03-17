package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class PathParser implements ValueParser<PointF> {
    public static final PathParser IsEnabledMessage = new PathParser();

    private PathParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    public final /* synthetic */ PointF ColorUtils(JsonReader jsonReader, float f) throws IOException {
        return JsonUtils.ColorUtilsCompanion(jsonReader, f);
    }
}
