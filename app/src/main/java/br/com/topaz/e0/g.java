package br.com.topaz.e0;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private long a = 0;
    private boolean b = false;

    public String c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("t", a());
        jSONObject.put(com.appsamurai.storyly.util.ui.blur.c.c, b());
        return jSONObject.toString();
    }

    public boolean b() {
        return this.b;
    }

    public void a(boolean z) {
        this.b = z;
    }

    public void a(long j) {
        this.a = j;
    }

    public g a(String str) {
        g gVar = new g();
        try {
            JSONObject jSONObject = new JSONObject(str);
            gVar.a(jSONObject.optLong("t", 0L));
            gVar.a(jSONObject.optBoolean(com.appsamurai.storyly.util.ui.blur.c.c, false));
            return gVar;
        } catch (Exception unused) {
            return new g();
        }
    }

    public long a() {
        return this.a;
    }
}
