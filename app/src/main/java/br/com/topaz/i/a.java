package br.com.topaz.i;

import com.google.firebase.dynamiclinks.DynamicLink;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private long a;
    private long b;
    private long c;
    private long d;
    private long e;
    private long f;
    private long g;
    private long h;
    private long i;
    private String j = "";
    private int k;
    private int l;

    public String m() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("n", this.a);
        jSONObject.put("nct", this.b);
        jSONObject.put("s", this.c);
        jSONObject.put("sct", this.d);
        jSONObject.put("bc", this.e);
        jSONObject.put("bct", this.f);
        jSONObject.put("cbt", this.g);
        jSONObject.put("bdc", this.h);
        jSONObject.put("bdct", this.i);
        jSONObject.put("cid", this.j);
        jSONObject.put(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_CT, this.k);
        jSONObject.put("pi", this.l);
        return jSONObject.toString();
    }

    public long l() {
        return this.d;
    }

    public long k() {
        return this.c;
    }

    public int j() {
        return this.l;
    }

    public void i(long j) {
        this.d = j;
    }

    public long i() {
        return this.b;
    }

    public void h(long j) {
        this.c = j;
    }

    public long h() {
        return this.a;
    }

    public void g(long j) {
        this.b = j;
    }

    public String g() {
        return this.j;
    }

    public void f(long j) {
        this.a = j;
    }

    public int f() {
        return this.k;
    }

    public void e(long j) {
        this.g = j;
    }

    public long e() {
        return this.g;
    }

    public void d(long j) {
        this.i = j;
    }

    public long d() {
        return this.i;
    }

    public void c(long j) {
        this.h = j;
    }

    public long c() {
        return this.h;
    }

    public void b(String str) {
        this.j = str;
    }

    public void b(long j) {
        this.f = j;
    }

    public void b(int i) {
        this.l = i;
    }

    public long b() {
        return this.f;
    }

    public void a(long j) {
        this.e = j;
    }

    public void a(int i) {
        this.k = i;
    }

    public a a(String str) {
        a aVar = new a();
        try {
            JSONObject jSONObject = new JSONObject(str);
            aVar.f(jSONObject.getLong("n"));
            aVar.g(jSONObject.getLong("nct"));
            aVar.h(jSONObject.getLong("s"));
            aVar.i(jSONObject.getLong("sct"));
            aVar.a(jSONObject.getLong("bc"));
            aVar.b(jSONObject.getLong("bct"));
            aVar.e(jSONObject.getLong("cbt"));
            aVar.c(jSONObject.getLong("bdc"));
            aVar.d(jSONObject.getLong("bdct"));
            aVar.b(jSONObject.getString("cid"));
            aVar.a(jSONObject.getInt(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_CT));
            aVar.b(jSONObject.getInt("pi"));
        } catch (Exception unused) {
        }
        return aVar;
    }

    public long a() {
        return this.e;
    }
}
