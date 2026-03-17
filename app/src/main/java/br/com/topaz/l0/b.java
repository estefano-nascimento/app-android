package br.com.topaz.l0;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b extends HashMap<String, d> {
    public void a(String str, d dVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".");
        String string = sb.toString();
        try {
            Map map = (Map) dVar.b();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append((String) map.get("s2"));
            string = sb2.toString();
        } catch (Exception unused) {
        }
        put(string, dVar);
    }

    public JSONObject a() {
        return new JSONObject(this);
    }

    public d a(String str) {
        return get(str);
    }

    public b a(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            put(next, new d((JSONObject) jSONObject.get(next)));
        }
        return this;
    }
}
