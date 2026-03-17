package io.grpc.internal;

import com.google.common.base.Preconditions;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public final class JsonParser {
    private static final Logger FlutterError = Logger.getLogger(JsonParser.class.getName());

    private JsonParser() {
    }

    public static Object FlutterError(String str) throws IOException {
        JsonReader jsonReader = new JsonReader(new StringReader(str));
        try {
            return ColorUtils(jsonReader);
        } finally {
            try {
                jsonReader.close();
            } catch (IOException e) {
                FlutterError.log(Level.WARNING, "Failed to close", (Throwable) e);
            }
        }
    }

    /* JADX INFO: renamed from: io.grpc.internal.JsonParser$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] FlutterError;

        static {
            int[] iArr = new int[JsonToken.values().length];
            FlutterError = iArr;
            try {
                iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                FlutterError[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                FlutterError[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                FlutterError[JsonToken.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                FlutterError[JsonToken.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                FlutterError[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private static Object ColorUtils(JsonReader jsonReader) throws IOException {
        Preconditions.checkState(jsonReader.hasNext(), "unexpected end of JSON");
        switch (AnonymousClass1.FlutterError[jsonReader.peek().ordinal()]) {
            case 1:
                return FlutterError(jsonReader);
            case 2:
                return IsEnabledMessageCompanion(jsonReader);
            case 3:
                return jsonReader.nextString();
            case 4:
                return Double.valueOf(jsonReader.nextDouble());
            case 5:
                return Boolean.valueOf(jsonReader.nextBoolean());
            case 6:
                jsonReader.nextNull();
                return null;
            default:
                StringBuilder sb = new StringBuilder("Bad token: ");
                sb.append(jsonReader.getPath());
                throw new IllegalStateException(sb.toString());
        }
    }

    private static Map<String, ?> IsEnabledMessageCompanion(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (jsonReader.hasNext()) {
            linkedHashMap.put(jsonReader.nextName(), ColorUtils(jsonReader));
        }
        boolean z = jsonReader.peek() == JsonToken.END_OBJECT;
        StringBuilder sb = new StringBuilder("Bad token: ");
        sb.append(jsonReader.getPath());
        Preconditions.checkState(z, sb.toString());
        jsonReader.endObject();
        return Collections.unmodifiableMap(linkedHashMap);
    }

    private static List<?> FlutterError(JsonReader jsonReader) throws IOException {
        jsonReader.beginArray();
        ArrayList arrayList = new ArrayList();
        while (jsonReader.hasNext()) {
            arrayList.add(ColorUtils(jsonReader));
        }
        boolean z = jsonReader.peek() == JsonToken.END_ARRAY;
        StringBuilder sb = new StringBuilder("Bad token: ");
        sb.append(jsonReader.getPath());
        Preconditions.checkState(z, sb.toString());
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }
}
