package br.com.topaz.e0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private long a = 0;
    private List<Map<String, Object>> b = new ArrayList();

    public String c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray((Collection) a());
        jSONObject.put("t", b());
        jSONObject.put("d", jSONArray);
        return jSONObject.toString();
    }

    public long b() {
        return this.a;
    }

    public void a(long j) {
        this.a = j;
    }

    public List<Map<String, Object>> a() {
        return this.b;
    }

    public a a(String str) {
        a aVar = new a();
        try {
            JSONObject jSONObject = new JSONObject(str);
            aVar.a(jSONObject.optLong("t"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("d");
            if (jSONArrayOptJSONArray == null) {
                return aVar;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                Iterator<String> itKeys = jSONObject2.keys();
                HashMap map = new HashMap();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject2.get(next));
                }
                aVar.a().add(map);
            }
            return aVar;
        } catch (Exception unused) {
            return new a();
        }
    }
}
