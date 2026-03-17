package com.appsamurai.storyly.util.serialization;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final JsonArray a(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "");
        if (jsonElement instanceof JsonArray) {
            return (JsonArray) jsonElement;
        }
        return null;
    }

    public static final JsonObject b(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "");
        if (jsonElement instanceof JsonObject) {
            return (JsonObject) jsonElement;
        }
        return null;
    }

    public static final JsonPrimitive c(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "");
        if (!(jsonElement instanceof JsonNull) && (jsonElement instanceof JsonPrimitive)) {
            return (JsonPrimitive) jsonElement;
        }
        return null;
    }
}
