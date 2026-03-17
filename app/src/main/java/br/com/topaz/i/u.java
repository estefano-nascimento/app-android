package br.com.topaz.i;

import com.dynatrace.android.agent.AdkSettings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class u {
    private boolean a = false;
    private boolean b = false;
    private boolean c = false;
    private int d = 32;
    private int e = 600000;
    private int f = 10;
    private int g = 86400000;
    private int h = 128;
    private int i = 21600000;
    private boolean j = false;
    private boolean k = false;
    private String l = "";
    private Map<String, String> m = new HashMap();
    private Map<String, String> n = new HashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Map<String, String> f15o = new HashMap();
    private Map<String, String> p = new HashMap();
    private int q = 3;
    private int r = 1;
    private boolean s = false;
    private String t = "";
    private Map<String, String> u = new HashMap();
    private Map<String, String> v = new HashMap();
    private String w = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f16x = 250;
    private int y = 30;
    private String z = "";
    private String A = AdkSettings.PLATFORM_TYPE_MOBILE;
    private int B = 3600;
    private int C = 0;
    private Map<String, String> D = new HashMap();
    private Map<String, String> E = new HashMap();
    private Map<String, String> F = new HashMap();
    private Map<String, String> G = new HashMap();
    private boolean H = false;
    private List<String> I = new ArrayList();

    public String z() {
        return this.z;
    }

    public int y() {
        return this.y;
    }

    public int x() {
        return this.f16x;
    }

    public List<String> w() {
        return this.I;
    }

    public int v() {
        return this.C;
    }

    public Map<String, String> u() {
        return this.f15o;
    }

    public Map<String, String> t() {
        return this.p;
    }

    public int s() {
        return this.r;
    }

    public Map<String, String> r() {
        return this.u;
    }

    public Map<String, String> q() {
        return this.v;
    }

    public Map<String, String> p() {
        return this.D;
    }

    public Map<String, String> o() {
        return this.E;
    }

    public Map<String, String> n() {
        return this.m;
    }

    public Map<String, String> m() {
        return this.n;
    }

    public void l(int i) {
        this.y = i;
    }

    public Map<String, String> l() {
        return this.F;
    }

    public void k(int i) {
        this.f16x = i;
    }

    public Map<String, String> k() {
        return this.G;
    }

    public void j(Map<String, String> map) {
        this.f15o = map;
    }

    public void j(int i) {
        this.C = i;
    }

    public String j() {
        return this.l;
    }

    public void i(Map<String, String> map) {
        this.p = map;
    }

    public void i(int i) {
        this.r = i;
    }

    public int i() {
        return this.q;
    }

    public void h(Map<String, String> map) {
        this.u = map;
    }

    public void h(int i) {
        this.q = i;
    }

    public String h() {
        return this.t;
    }

    public void g(boolean z) {
        this.H = z;
    }

    public void g(Map<String, String> map) {
        this.v = map;
    }

    public void g(int i) {
        this.e = i;
    }

    public int g() {
        return this.e;
    }

    public void f(boolean z) {
        this.c = z;
    }

    public void f(Map<String, String> map) {
        this.D = map;
    }

    public void f(int i) {
        this.f = i;
    }

    public int f() {
        return this.f;
    }

    public void e(boolean z) {
        this.k = z;
    }

    public void e(Map<String, String> map) {
        this.E = map;
    }

    public void e(String str) {
        this.w = str;
    }

    public void e(int i) {
        this.d = i;
    }

    public int e() {
        return this.d;
    }

    public void d(boolean z) {
        this.j = z;
    }

    public void d(Map<String, String> map) {
        this.m = map;
    }

    public void d(String str) {
        this.A = str;
    }

    public void d(int i) {
        this.i = i;
    }

    public int d() {
        return this.i;
    }

    public void c(boolean z) {
        this.s = z;
    }

    public void c(Map<String, String> map) {
        this.n = map;
    }

    public void c(String str) {
        this.z = str;
    }

    public void c(int i) {
        this.g = i;
    }

    public int c() {
        return this.g;
    }

    public void b(boolean z) {
        this.a = z;
    }

    public void b(Map<String, String> map) {
        this.F = map;
    }

    public void b(String str) {
        this.l = str;
    }

    public void b(int i) {
        this.h = i;
    }

    public int b() {
        return this.h;
    }

    public void a(boolean z) {
        this.b = z;
    }

    public void a(Map<String, String> map) {
        this.G = map;
    }

    public void a(List<String> list) {
        this.I = list;
    }

    public void a(String str) {
        this.t = str;
    }

    public void a(int i) {
        this.B = i;
    }

    public u a(JSONObject jSONObject) {
        try {
            b(jSONObject.getBoolean("e"));
            a(jSONObject.getBoolean("be"));
            f(jSONObject.getBoolean("rci"));
            e(jSONObject.getInt("mcil"));
            g(jSONObject.getInt("mcd") * 1000);
            f(jSONObject.getInt("mhi"));
            c(jSONObject.getInt("icia") * 1000);
            b(jSONObject.getInt("cs"));
            d(jSONObject.getInt("macd") * 1000);
            d(jSONObject.getBoolean("ne"));
            e(jSONObject.getBoolean("nre"));
            b(jSONObject.getString("nru"));
            h(jSONObject.getInt("nci"));
            i(jSONObject.getInt("nv"));
            c(jSONObject.getBoolean("neai"));
            a(jSONObject.getString("naip"));
            d(b(jSONObject.getJSONObject("ntt")));
            c(b(jSONObject.getJSONObject("nt")));
            j(b(jSONObject.getJSONObject("nwtt")));
            i(b(jSONObject.getJSONObject("nwt")));
            h(b(jSONObject.getJSONObject("nvctt")));
            g(b(jSONObject.getJSONObject("nvct")));
            e(jSONObject.getString("vcu"));
            k(jSONObject.getInt("vcpc"));
            l(jSONObject.getInt("vcpi") * 1000);
            c(jSONObject.getString("vcpk"));
            d(jSONObject.getString("vcpki"));
            a(jSONObject.getInt("ami") * 1000);
            j(jSONObject.getInt("uciat"));
            f(b(jSONObject.getJSONObject("nuctt")));
            e(b(jSONObject.getJSONObject("nuct")));
            b(b(jSONObject.getJSONObject("nsatt")));
            a(b(jSONObject.getJSONObject("nsat")));
        } catch (JSONException unused) {
            b(false);
            d(false);
        }
        try {
            g(jSONObject.getBoolean("uaee"));
            JSONArray jSONArray = jSONObject.getJSONArray("uaert");
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
            a(arrayList);
        } catch (Exception unused2) {
            g(false);
        }
        return this;
    }

    public int a() {
        return this.B;
    }

    public boolean I() {
        return this.H;
    }

    public boolean H() {
        return this.c;
    }

    public boolean G() {
        return this.k;
    }

    public boolean F() {
        return this.j;
    }

    public boolean E() {
        return this.s;
    }

    public boolean D() {
        return this.a;
    }

    public boolean C() {
        return this.b;
    }

    public String B() {
        return this.w;
    }

    public String A() {
        return this.A;
    }

    private Map<String, String> b(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.getString(next));
        }
        return map;
    }
}
