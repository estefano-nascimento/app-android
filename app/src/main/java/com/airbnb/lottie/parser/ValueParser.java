package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
interface ValueParser<V> {
    V ColorUtils(JsonReader jsonReader, float f) throws IOException;
}
