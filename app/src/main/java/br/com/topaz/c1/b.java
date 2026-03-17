package br.com.topaz.c1;

import br.com.topaz.f1.u;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class b {
    private final u a;
    private int b;
    private int c;
    private long d;
    private String e;
    private String f;
    private boolean g;

    public boolean f() {
        String str = this.e;
        return (str == null || str.isEmpty()) ? false : true;
    }

    public String e() {
        return this.e;
    }

    public boolean d() {
        return this.g;
    }

    public int c() {
        return this.c;
    }

    public String b() {
        return this.f;
    }

    public b a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.e = jSONObject.getString(this.a.a(137));
            this.f = jSONObject.getString(this.a.a(TsExtractor.TS_STREAM_TYPE_DTS));
            this.c = jSONObject.getInt(this.a.a(139));
            this.b = jSONObject.getInt(this.a.a(140));
            this.d = jSONObject.getLong(this.a.a(141));
            this.g = jSONObject.getBoolean(this.a.a(142));
        } catch (JSONException unused) {
            this.e = "";
            this.f = "";
            this.d = 0L;
            this.c = 0;
            this.b = 0;
            this.g = false;
        }
        return this;
    }

    public int a() {
        return this.b;
    }

    public b(u uVar) {
        this.a = uVar;
    }
}
