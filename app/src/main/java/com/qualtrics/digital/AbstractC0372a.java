package com.qualtrics.digital;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.qualtrics.digital.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes10.dex */
abstract class AbstractC0372a {
    AbstractC0372a() {
    }

    void a(JsonObject jsonObject, ArrayList arrayList, GsonBuilder gsonBuilder, Class cls) {
        int i = 0;
        while (true) {
            StringBuilder sb = new StringBuilder("");
            sb.append(i);
            if (!jsonObject.has(sb.toString())) {
                return;
            }
            Gson gsonCreate = gsonBuilder.create();
            StringBuilder sb2 = new StringBuilder("");
            sb2.append(i);
            arrayList.add(gsonCreate.fromJson((JsonElement) jsonObject.getAsJsonObject(sb2.toString()), cls));
            i++;
        }
    }
}
