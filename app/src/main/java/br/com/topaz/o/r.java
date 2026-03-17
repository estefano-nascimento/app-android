package br.com.topaz.o;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    private boolean a;
    private boolean b;
    private List<String> c;
    private List<String> d;
    private int e;

    public boolean e() {
        return this.b;
    }

    public boolean d() {
        return this.a;
    }

    public List<String> c() {
        return this.d;
    }

    public void b(boolean z) {
        this.b = z;
    }

    public void b(List<String> list) {
        this.d = list;
    }

    public int b() {
        return this.e;
    }

    public void a(boolean z) {
        this.a = z;
    }

    public void a(List<String> list) {
        this.c = list;
    }

    public void a(int i) {
        this.e = i;
    }

    public List<String> a() {
        return this.c;
    }

    public static r a(JSONObject jSONObject) {
        r rVar = new r();
        try {
            rVar.a(jSONObject.getBoolean("fse"));
            rVar.a(jSONObject.getInt("mc"));
            rVar.b(jSONObject.getBoolean("mse"));
            ArrayList arrayList = new ArrayList();
            if (jSONObject.has("fl")) {
                JSONArray jSONArray = jSONObject.getJSONArray("fl");
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.getString(i));
                }
            }
            rVar.a(arrayList);
            ArrayList arrayList2 = new ArrayList();
            if (jSONObject.has("pl")) {
                JSONArray jSONArray2 = jSONObject.getJSONArray("pl");
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    arrayList2.add(jSONArray2.getString(i2));
                }
            }
            rVar.b(arrayList2);
        } catch (Exception unused) {
            rVar.a(false);
            rVar.b(false);
        }
        return rVar;
    }
}
