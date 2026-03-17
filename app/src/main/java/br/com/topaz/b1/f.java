package br.com.topaz.b1;

import com.google.firebase.dynamiclinks.DynamicLink;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private boolean a = false;
    private List<String> b;
    private String c;
    private boolean d;
    private int e;
    private int f;
    private int g;

    public boolean g() {
        return this.d;
    }

    public boolean f() {
        return this.a;
    }

    public int e() {
        return this.e;
    }

    public int d() {
        return this.f;
    }

    public int c() {
        return this.g;
    }

    public List<String> b() {
        return this.b;
    }

    public String a() {
        return this.c;
    }

    public f a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("e");
            this.b = a(jSONObject, "ns");
            this.c = jSONObject.getString("ats");
            this.d = jSONObject.getBoolean("ieeh");
            this.e = jSONObject.getInt("sm");
            this.f = jSONObject.getInt(DynamicLink.SocialMetaTagParameters.KEY_SOCIAL_IMAGE_LINK) * 1000;
            this.g = jSONObject.getInt("rt") * 1000;
        } catch (Exception unused) {
            this.a = false;
        }
        return this;
    }

    private List<String> a(JSONObject jSONObject, String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
        } catch (JSONException unused) {
        }
        return arrayList;
    }
}
