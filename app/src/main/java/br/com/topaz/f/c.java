package br.com.topaz.f;

import br.com.topaz.f1.u;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private String a;
    private String b;
    private String c;

    public JsonArray a(List<b> list) {
        JsonArray jsonArray = new JsonArray();
        for (b bVar : list) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty(this.a, bVar.c());
            if (bVar.d()) {
                jsonObject.addProperty(this.b, Integer.valueOf(bVar.a()));
            }
            if (bVar.e()) {
                jsonObject.add(this.c, b(bVar.b()));
            }
            jsonArray.add(jsonObject);
        }
        return jsonArray.getAsJsonArray();
    }

    private JsonArray b(List<String> list) {
        JsonArray jsonArray = new JsonArray();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            jsonArray.add(it.next());
        }
        return jsonArray;
    }

    public c(u uVar) {
        this.a = uVar.a(81);
        this.b = uVar.a(82);
        this.c = uVar.a(83);
    }
}
