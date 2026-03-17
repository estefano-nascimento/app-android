package br.com.topaz.g0;

import android.os.Process;
import br.com.topaz.o.x;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f {
    public static int FlutterError;
    public static int IsEnabledMessageCompanion;
    private String b;
    private int c;
    private b q;
    private br.com.topaz.a1.d s;
    private List<String> a = new ArrayList();
    private boolean d = false;
    private boolean e = false;
    private int f = 0;
    private int g = 0;
    private boolean h = false;
    private int i = 80;
    private boolean j = false;
    private boolean k = false;
    private boolean l = false;
    private List<d> m = new ArrayList();
    private int n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6o = 0;
    private int p = 0;
    private List<x> r = new ArrayList();
    private boolean t = false;
    private int u = 10;
    private int v = 80;
    private int w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f7x = false;
    private int y = 44;
    private int z = 30;
    private int A = 3;
    private int B = 2;
    private int C = 5;
    private int D = 100;

    public static int ColorUtils() {
        int i = FlutterError;
        int i2 = i % 7768384;
        FlutterError = i + 1;
        if (i2 != 0) {
            return IsEnabledMessageCompanion;
        }
        int iMyTid = Process.myTid();
        IsEnabledMessageCompanion = iMyTid;
        return iMyTid;
    }

    public boolean z() {
        return this.f7x;
    }

    public boolean y() {
        return this.h;
    }

    public boolean x() {
        return this.d;
    }

    public boolean w() {
        return this.j;
    }

    public List<String> v() {
        return this.a;
    }

    public int u() {
        return this.n;
    }

    public String t() {
        return this.b;
    }

    public int s() {
        return this.c;
    }

    public List<d> r() {
        return this.m;
    }

    public br.com.topaz.a1.d q() {
        return this.s;
    }

    public int p() {
        return this.C;
    }

    public int o() {
        return this.B;
    }

    public int n() {
        return this.z;
    }

    public int m() {
        return this.A;
    }

    public int l() {
        return this.y;
    }

    public int k() {
        return this.D;
    }

    public List<x> j() {
        return this.r;
    }

    public int i() {
        return this.u;
    }

    public b h() {
        return this.q;
    }

    public int g() {
        return this.v;
    }

    public int f() {
        return this.i;
    }

    public boolean e() {
        return this.t;
    }

    public int d() {
        return this.p;
    }

    public int c() {
        return this.g;
    }

    public int b() {
        return this.f6o;
    }

    public void a(int i) {
        this.p = i;
    }

    public f a(JSONObject jSONObject) {
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("ul");
            for (int i = 0; i < jSONArray.length(); i++) {
                this.a.add(jSONArray.getString(i));
            }
            this.b = jSONObject.getString("pk");
            this.c = jSONObject.getInt("pki");
            this.d = jSONObject.getBoolean("e");
            this.e = jSONObject.getBoolean("ri");
            this.g = jSONObject.getInt("cia");
            this.h = jSONObject.getBoolean("fa");
            this.i = jSONObject.getInt("icr");
            this.j = jSONObject.getBoolean("efa");
            this.k = jSONObject.getBoolean("sjc");
            this.l = jSONObject.getBoolean("ssi");
            this.n = jSONObject.getInt("rto");
            this.f6o = jSONObject.optInt("bd", 0);
            this.t = jSONObject.optBoolean("emka", false);
            this.u = jSONObject.optInt("mka", 10);
            this.v = jSONObject.optInt("kat", 80);
            a(jSONObject.has("cp") ? jSONObject.getInt("cp") : 0);
            this.q = new b().a(jSONObject);
            this.w = jSONObject.optInt("ato", 0);
            JSONArray jSONArray2 = jSONObject.getJSONArray("kw");
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                this.m.add(new d().a(jSONArray2.getJSONObject(i2)));
            }
            try {
                JSONArray jSONArray3 = jSONObject.getJSONArray("wmmtd");
                for (int i3 = 0; i3 < jSONArray3.length(); i3++) {
                    JSONObject jSONObject2 = jSONArray3.getJSONObject(i3);
                    x xVarA = new x().a(jSONObject2.optString("k", "")).b(jSONObject2.optString("v", "")).a(jSONObject2.optBoolean("mid"));
                    if (!xVarA.a().equals("") && !xVarA.b().equals("")) {
                        this.r.add(xVarA);
                    }
                }
            } catch (JSONException unused) {
            }
            this.f7x = jSONObject.optBoolean("mrze", false);
            this.y = jSONObject.optInt("mmac", 44);
            this.z = jSONObject.optInt("mmic", 30);
            this.A = jSONObject.optInt("mmal", 3);
            this.B = jSONObject.optInt("mmil", 2);
            this.C = jSONObject.optInt("mmipc", 5);
            this.D = jSONObject.optInt("mmgb", 100);
        } catch (JSONException unused2) {
            this.d = false;
        }
        try {
            this.s = new br.com.topaz.a1.d().a(jSONObject.getJSONObject("t"));
        } catch (JSONException unused3) {
            this.s = new br.com.topaz.a1.d();
        }
        return this;
    }

    public int a() {
        return this.w;
    }

    public boolean B() {
        return this.l;
    }

    public boolean A() {
        return this.k;
    }
}
