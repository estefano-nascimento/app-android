package br.com.topaz.v;

import br.com.topaz.f1.u;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private List<String> b;
    private String e;
    private int f;
    private long g;
    private long h;
    private int i;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f26o;
    private String p;
    private String q;
    private String r;
    private boolean a = false;
    private List<String> c = new ArrayList();
    private List<String> d = new ArrayList();

    public boolean i() {
        return this.a;
    }

    public List<String> h() {
        return this.b;
    }

    public int g() {
        return this.f;
    }

    public String f() {
        return this.e;
    }

    public long e() {
        return this.h;
    }

    public int d() {
        return this.i;
    }

    public long c() {
        return this.g;
    }

    public List<String> b() {
        return this.c;
    }

    public List<String> a() {
        return this.d;
    }

    public f a(JSONObject jSONObject) {
        try {
            boolean z = jSONObject.getBoolean(this.j);
            this.a = z;
            if (!z) {
                return this;
            }
            this.b = a(jSONObject, this.k);
            this.c = a(jSONObject, this.l);
            this.d = a(jSONObject, this.m);
            this.e = jSONObject.getString(this.n);
            this.f = jSONObject.getInt(this.f26o);
            this.g = jSONObject.getLong(this.p);
            this.h = jSONObject.getLong(this.q);
            this.i = jSONObject.has(this.r) ? jSONObject.getInt(this.r) : 0;
            if (this.b.size() == 0 || ((this.c.size() == 0 && this.d.size() == 0) || this.h == 0)) {
                this.a = false;
            }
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
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public f(u uVar) {
        this.j = uVar.a(146);
        this.k = uVar.a(147);
        this.l = uVar.a(148);
        this.m = uVar.a(149);
        this.n = uVar.a(ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS);
        this.f26o = uVar.a(151);
        this.p = uVar.a(152);
        this.q = uVar.a(153);
        this.r = uVar.a(154);
    }
}
