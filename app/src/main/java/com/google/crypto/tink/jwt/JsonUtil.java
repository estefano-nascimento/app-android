package com.google.crypto.tink.jwt;

import com.google.crypto.tink.internal.JsonParser;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
final class JsonUtil {
    static boolean isValidString(String str) {
        return JsonParser.isValidString(str);
    }

    static JsonObject parseJson(String str) throws JwtInvalidException {
        try {
            return JsonParser.parse(str).getAsJsonObject();
        } catch (JsonParseException | IOException | IllegalStateException e) {
            StringBuilder sb = new StringBuilder("invalid JSON: ");
            sb.append(e);
            throw new JwtInvalidException(sb.toString());
        }
    }

    static JsonArray parseJsonArray(String str) throws JwtInvalidException {
        try {
            return JsonParser.parse(str).getAsJsonArray();
        } catch (JsonParseException | IOException | IllegalStateException e) {
            StringBuilder sb = new StringBuilder("invalid JSON: ");
            sb.append(e);
            throw new JwtInvalidException(sb.toString());
        }
    }

    private JsonUtil() {
    }
}
