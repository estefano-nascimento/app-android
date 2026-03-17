package br.com.topaz.g;

import com.dynatrace.android.agent.AdkSettings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private final List<b> a;

    public List<Map<String, Long>> c() {
        ArrayList arrayList = new ArrayList();
        for (b bVar : this.a) {
            HashMap map = new HashMap(2);
            map.put(AdkSettings.PLATFORM_TYPE_MOBILE, bVar.b());
            map.put("1", Long.valueOf(bVar.a()));
            arrayList.add(map);
        }
        return arrayList;
    }

    public String b() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (b bVar : this.a) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AdkSettings.PLATFORM_TYPE_MOBILE, bVar.b());
            jSONObject.put("1", bVar.a());
            jSONArray.put(jSONObject);
        }
        return jSONArray.toString();
    }

    public void a(int i, int i2) {
        b bVar = new b();
        bVar.a(Long.valueOf(System.currentTimeMillis()));
        bVar.a(i);
        this.a.add(bVar);
        while (this.a.size() > i2) {
            this.a.remove(0);
        }
    }

    public b a() {
        int size = this.a.size();
        if (size > 0) {
            return this.a.get(size - 1);
        }
        return null;
    }

    public static a a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                b bVar = new b();
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                bVar.a(Long.valueOf(jSONObject.getLong(AdkSettings.PLATFORM_TYPE_MOBILE)));
                bVar.a(jSONObject.getInt("1"));
                arrayList.add(bVar);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return new a(arrayList);
    }

    private a(List<b> list) {
        this.a = list;
    }

    public a() {
        this.a = new ArrayList();
    }
}
