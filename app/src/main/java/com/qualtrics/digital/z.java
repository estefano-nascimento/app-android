package com.qualtrics.digital;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
class z extends AbstractC0372a implements JsonDeserializer {
    z() {
    }

    @Override // com.google.gson.JsonDeserializer
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public LogicSet deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(m.class, new n());
        ArrayList arrayList = new ArrayList();
        a(asJsonObject, arrayList, gsonBuilder, m.class);
        return new LogicSet(asJsonObject.get("Type").getAsString(), arrayList);
    }
}
