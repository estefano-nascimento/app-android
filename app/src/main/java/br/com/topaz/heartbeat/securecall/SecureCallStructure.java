package br.com.topaz.heartbeat.securecall;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class SecureCallStructure {
    private String b;
    private int c;
    private List<String> d;
    private boolean f;
    private int g;
    private boolean a = false;
    private List<String> e = new ArrayList();

    public boolean g() {
        return this.a;
    }

    public boolean f() {
        return this.f;
    }

    public String e() {
        return this.b;
    }

    public int d() {
        return this.c;
    }

    public List<String> c() {
        return this.d;
    }

    public int b() {
        return this.g;
    }

    public void a(List<String> list) {
        this.e = list;
    }

    public void a(int i) {
        this.c = i;
    }

    public List<String> a() {
        return this.e;
    }

    public SecureCallStructure a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("e");
            this.b = jSONObject.getString("u");
            JSONArray jSONArray = jSONObject.getJSONArray("sl");
            this.d = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                this.d.add(jSONArray.getString(i));
            }
            a(jSONObject.optInt("ui", 36000) * 1000);
            b(jSONObject);
            this.f = jSONObject.getBoolean("de");
            this.g = jSONObject.optInt("dr", 1);
        } catch (JSONException unused) {
            this.a = false;
            this.b = "";
            this.d = new ArrayList();
            a(new ArrayList());
            this.c = 3600000;
            this.g = 0;
        }
        return this;
    }

    private void b(JSONObject jSONObject) {
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("dc");
            for (int i = 0; i < jSONArray.length(); i++) {
                a().add(jSONArray.getString(i));
            }
        } catch (JSONException unused) {
            a(new ArrayList());
        }
    }
}
