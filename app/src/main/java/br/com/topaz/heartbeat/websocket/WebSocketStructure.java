package br.com.topaz.heartbeat.websocket;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class WebSocketStructure {
    private boolean a;
    private int b;
    private int c;
    private String d;
    private int e;
    private boolean f;
    private int g;
    private String h;
    private boolean i;
    private long j = 200;

    public boolean j() {
        return this.i;
    }

    public boolean i() {
        return this.f;
    }

    public boolean h() {
        return this.a;
    }

    public int g() {
        return this.e;
    }

    public String f() {
        return this.d;
    }

    public int e() {
        return this.b;
    }

    public int d() {
        return this.c;
    }

    public int c() {
        return this.g;
    }

    public String b() {
        return this.h;
    }

    public WebSocketStructure a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("e");
            this.b = jSONObject.getInt(TtmlNode.TAG_P);
            this.c = jSONObject.getInt("nop");
            this.d = jSONObject.getString("pk");
            this.e = jSONObject.getInt("pki");
            this.f = jSONObject.getBoolean("s");
            this.g = jSONObject.getInt("it") * 1000;
            this.h = jSONObject.getString("ci");
            this.i = jSONObject.getBoolean("kl");
            this.j = jSONObject.optLong("avd", 200L);
            return this;
        } catch (Exception unused) {
            return new WebSocketStructure();
        }
    }

    public long a() {
        return this.j;
    }
}
