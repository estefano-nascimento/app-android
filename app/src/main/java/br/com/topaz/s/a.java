package br.com.topaz.s;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends HashMap<String, h> {
    public void a(String str, h hVar) {
        put(str, hVar);
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, h> entry : entrySet()) {
            jSONObject.put(entry.getValue().b(), entry.getValue().e());
        }
        return jSONObject;
    }

    public h a(String str) {
        return get(str);
    }

    public a a(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            put(next, new h((JSONObject) jSONObject.get(next)));
        }
        return this;
    }
}
