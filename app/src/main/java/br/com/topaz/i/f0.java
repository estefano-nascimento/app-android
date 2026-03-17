package br.com.topaz.i;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f0 {
    private boolean a;

    public boolean a() {
        return this.a;
    }

    public f0 a(String str) {
        try {
            this.a = new JSONObject(str).getBoolean("1");
        } catch (Exception unused) {
            this.a = false;
        }
        return this;
    }
}
