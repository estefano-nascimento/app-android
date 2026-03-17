package br.com.topaz.e0;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    public Map<String, String> a(String str) {
        HashMap map = new HashMap();
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("wl");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                map.put(jSONObject.getString("pn"), jSONObject.getString("s2"));
            }
            return map;
        } catch (Exception unused) {
            return new HashMap();
        }
    }
}
