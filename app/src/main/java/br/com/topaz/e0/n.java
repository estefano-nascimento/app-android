package br.com.topaz.e0;

import com.google.firebase.dynamiclinks.DynamicLink;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class n {
    private final List<String> a = new ArrayList();
    private boolean b = false;
    private int c = 0;
    private int d = 1000;
    private int e = 10;
    private int f = 4;

    public boolean f() {
        return this.b;
    }

    public int e() {
        return this.c;
    }

    public int d() {
        return this.e;
    }

    public int c() {
        return this.f;
    }

    public List<String> b() {
        return this.a;
    }

    public n a(JSONObject jSONObject) {
        try {
            this.b = jSONObject.getBoolean("e");
            this.c = jSONObject.getInt(DynamicLink.SocialMetaTagParameters.KEY_SOCIAL_IMAGE_LINK) * 1000;
            this.d = jSONObject.getInt("cd") * 1000;
            this.e = jSONObject.getInt("mf");
            this.f = jSONObject.getInt("md");
            JSONArray jSONArray = jSONObject.getJSONArray("d");
            for (int i = 0; i != jSONArray.length(); i++) {
                this.a.add(jSONArray.getString(i));
            }
        } catch (Exception unused) {
            this.b = false;
        }
        return this;
    }

    public int a() {
        return this.d;
    }
}
