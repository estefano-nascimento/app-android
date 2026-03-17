package br.com.topaz.a1;

import br.com.topaz.w.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private boolean a = false;
    private l b;

    public boolean b() {
        return this.a;
    }

    public l a() {
        return this.b;
    }

    public d a(JSONObject jSONObject) {
        try {
            a(jSONObject.getBoolean("e"));
            a(l.a(jSONObject.get("u")));
        } catch (Exception unused) {
            a(false);
        }
        return this;
    }

    private void a(boolean z) {
        this.a = z;
    }

    private void a(l lVar) {
        this.b = lVar;
    }
}
