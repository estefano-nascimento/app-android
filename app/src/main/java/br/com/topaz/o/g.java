package br.com.topaz.o;

import br.com.topaz.heartbeat.face.FaceStructure;
import br.com.topaz.heartbeat.qrcode.QRCodeStructure;
import br.com.topaz.heartbeat.securecall.SecureCallStructure;
import br.com.topaz.heartbeat.websocket.WebSocketStructure;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.dynatrace.android.agent.Global;
import com.google.firebase.dynamiclinks.DynamicLink;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private static String F1;
    private String A;
    private List<String> A0;
    private boolean A1;
    private String B;
    private boolean B0;
    private SecureCallStructure B1;
    private String C;
    private List<String> C0;
    private br.com.topaz.m0.c C1;
    private String D;
    private br.com.topaz.f.g D0;
    private f0 D1;
    private String E;
    private br.com.topaz.s.l E0;
    private WebSocketStructure E1;
    private String F;
    private br.com.topaz.m.d F0;
    private String G;
    private br.com.topaz.d.a G0;
    private String H;
    private boolean H0;
    private String I;
    private br.com.topaz.k.a I0;
    private String J;
    private br.com.topaz.heartbeat.sensors.g J0;
    private String K;
    private br.com.topaz.c1.c K0;
    private String L;
    private br.com.topaz.f0.d L0;
    private String M;
    private br.com.topaz.j0.c M0;
    private String N;
    private boolean N0;
    private String O;
    private List<String> O0;
    private String P;
    private a P0;
    private String Q;
    private d Q0;
    private String R;
    private FaceStructure R0;
    private String S;
    private boolean S0;
    private String T;
    private boolean T0;
    private String U;
    private br.com.topaz.w.c U0;
    private String V;
    private QRCodeStructure V0;
    private String W;
    private br.com.topaz.w0.c W0;
    private String X;
    private br.com.topaz.n0.c X0;
    private br.com.topaz.f1.u Y;
    private br.com.topaz.n0.f Y0;
    private String Z;
    private br.com.topaz.c0.e Z0;
    private String a;
    private String a0;
    private br.com.topaz.v.f a1;
    private String b;
    private String b0;
    private br.com.topaz.g0.f b1;
    private String c;
    private boolean c0;
    private r c1;
    private String d;
    private String d0;
    private int d1;
    private String e;
    private List<String> e0;
    private br.com.topaz.g.d e1;
    private String f;
    private int f0;
    private br.com.topaz.u0.f f1;
    private String g;
    private int g0;
    private br.com.topaz.y0.g g1;
    private String h;
    private String h0;
    private br.com.topaz.t0.f h1;
    private String i;
    private boolean i0;
    private br.com.topaz.z0.c i1;
    private String j;
    private boolean j0;
    private boolean j1;
    private String k;
    private boolean k0;
    private br.com.topaz.j.e k1;
    private String l;
    private String l0;
    private br.com.topaz.b0.g l1;
    private String m;
    private boolean m0;
    private br.com.topaz.b.e m1;
    private String n;
    private int n0;
    private br.com.topaz.b1.f n1;

    /* JADX INFO: renamed from: o */
    private String f19o = "pwe";
    private boolean o0;
    private br.com.topaz.h0.b o1;
    private String p;
    private boolean p0;
    private i p1;
    private String q;
    private boolean q0;
    private br.com.topaz.e.a q1;
    private String r;
    private boolean r0;
    private br.com.topaz.k0.i r1;
    private String s;
    private int s0;
    private br.com.topaz.i.u s1;
    private String t;
    private boolean t0;
    private br.com.topaz.u.c t1;
    private String u;
    private List<String> u0;
    private br.com.topaz.p.b u1;
    private String v;
    private boolean v0;
    private br.com.topaz.e0.f v1;
    private String w;
    private String w0;
    private br.com.topaz.e0.c w1;

    /* JADX INFO: renamed from: x */
    private String f20x;
    private boolean x0;
    private br.com.topaz.e0.j x1;
    private String y;
    private int y0;
    private br.com.topaz.e0.n y1;
    private String z;
    private int z0;
    private br.com.topaz.a0.c z1;

    public boolean z0() {
        return this.r0;
    }

    public FaceStructure z() {
        return this.R0;
    }

    public boolean y0() {
        return this.A1;
    }

    public String y() {
        return this.h0;
    }

    public boolean x0() {
        return this.q0;
    }

    public int x() {
        int i = this.f0;
        if (i <= 0 || i >= 60) {
            return i;
        }
        return 60;
    }

    public boolean w0() {
        return this.o0;
    }

    public boolean w() {
        return this.c0;
    }

    public boolean v0() {
        return this.p0;
    }

    public br.com.topaz.w.c v() {
        return this.U0;
    }

    public boolean u0() {
        return this.N0;
    }

    public br.com.topaz.v.f u() {
        return this.a1;
    }

    public boolean t0() {
        return this.v0;
    }

    public boolean t() {
        return this.j1;
    }

    public boolean s0() {
        return this.H0;
    }

    public br.com.topaz.u.c s() {
        return this.t1;
    }

    public boolean r0() {
        return this.m0;
    }

    public br.com.topaz.e0.f r() {
        return this.v1;
    }

    public WebSocketStructure q0() {
        return this.E1;
    }

    public boolean q() {
        return this.i0;
    }

    public String p0() {
        return this.Z;
    }

    public br.com.topaz.s.l p() {
        return this.E0;
    }

    public List<String> o0() {
        return this.e0;
    }

    public i o() {
        return this.p1;
    }

    public String n0() {
        return this.d0;
    }

    public int m0() {
        int i = this.g0;
        if (i < 60) {
            return 60;
        }
        return i;
    }

    public br.com.topaz.p.b m() {
        return this.u1;
    }

    public int l0() {
        return this.d1;
    }

    public br.com.topaz.m.d l() {
        return this.F0;
    }

    public br.com.topaz.e0.n k0() {
        return this.y1;
    }

    public br.com.topaz.k.a k() {
        return this.I0;
    }

    public br.com.topaz.c1.c j0() {
        return this.K0;
    }

    public br.com.topaz.j.e j() {
        return this.k1;
    }

    public br.com.topaz.b1.f i0() {
        return this.n1;
    }

    public d i() {
        return this.Q0;
    }

    public int hashCode() {
        int iHashCode = 7;
        for (Field field : getClass().getDeclaredFields()) {
            if (!field.getName().startsWith("KEY_") && !field.getName().equals("stringUtils")) {
                try {
                    iHashCode = (iHashCode * 89) + (field.get(this) != null ? field.get(this).hashCode() : 0);
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }
        return iHashCode;
    }

    public br.com.topaz.z0.c h0() {
        return this.i1;
    }

    public br.com.topaz.i.u h() {
        return this.s1;
    }

    public List<String> g0() {
        return this.A0;
    }

    public a g() {
        a aVar = this.P0;
        return aVar == null ? new a() : aVar;
    }

    public br.com.topaz.u0.f f0() {
        return this.f1;
    }

    public br.com.topaz.g.d f() {
        return this.e1;
    }

    public boolean equals(Object obj) {
        if (obj == null || !g.class.isAssignableFrom(obj.getClass())) {
            return false;
        }
        for (Field field : getClass().getDeclaredFields()) {
            if (!field.getName().startsWith("KEY_") && !field.getName().equals("stringUtils")) {
                try {
                    Object obj2 = field.get(this);
                    Object obj3 = field.get(obj);
                    if (obj2 != obj3 && !obj2.equals(obj3)) {
                        return false;
                    }
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }
        return true;
    }

    public br.com.topaz.heartbeat.sensors.g e0() {
        return this.J0;
    }

    public br.com.topaz.f.g e() {
        return this.D0;
    }

    public br.com.topaz.t0.f d0() {
        return this.h1;
    }

    public br.com.topaz.d.a d() {
        return this.G0;
    }

    public boolean c0() {
        return this.j0;
    }

    public String c(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.K);
        sb.append(d(str));
        sb.append(this.Z);
        return sb.toString();
    }

    public br.com.topaz.e.a c() {
        return this.q1;
    }

    public boolean b0() {
        return this.k0;
    }

    public boolean b(g gVar) {
        return (this.f0 == gVar.f0 && this.j0 == gVar.j0) ? false : true;
    }

    public String b(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.K);
        sb.append(d(str));
        sb.append(this.Z);
        sb.append(this.L);
        return sb.toString();
    }

    public br.com.topaz.e0.c b() {
        return this.w1;
    }

    public int a0() {
        int i = this.y0;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    boolean a(String str, String str2) {
        if (str2.equals(str)) {
            return true;
        }
        if (str.endsWith("+") || str.endsWith(Global.HYPHEN) || str.endsWith("*")) {
            String strSubstring = str.substring(0, str.length() - 2);
            String strSubstring2 = str.substring(str.length() - 1);
            int iA = br.com.topaz.f1.x.a(str2, strSubstring);
            if (strSubstring2.equals("+") && iA == 1) {
                return true;
            }
            if (strSubstring2.equals(Global.HYPHEN) && iA == 2) {
                return true;
            }
            if (strSubstring2.equals("*") && (iA == 0 || str2.contains(strSubstring))) {
                return true;
            }
        }
        return false;
    }

    public boolean a(g gVar) {
        return (this.g0 == gVar.g0 && this.i0 == gVar.i0) ? false : true;
    }

    public void a(br.com.topaz.z0.c cVar) {
        this.i1 = cVar;
    }

    public void a(br.com.topaz.y0.g gVar) {
        this.g1 = gVar;
    }

    public void a(br.com.topaz.w0.c cVar) {
        this.W0 = cVar;
    }

    public void a(br.com.topaz.v.f fVar) {
        this.a1 = fVar;
    }

    public void a(br.com.topaz.u0.f fVar) {
        this.f1 = fVar;
    }

    public void a(br.com.topaz.s.l lVar) {
        this.E0 = lVar;
    }

    public void a(r rVar) {
        this.c1 = rVar;
    }

    public void a(d dVar) {
        this.Q0 = dVar;
    }

    public void a(br.com.topaz.n0.f fVar) {
        this.Y0 = fVar;
    }

    public void a(br.com.topaz.n0.c cVar) {
        this.X0 = cVar;
    }

    public void a(br.com.topaz.m.d dVar) {
        this.F0 = dVar;
    }

    public void a(FaceStructure faceStructure) {
        this.R0 = faceStructure;
    }

    public void a(br.com.topaz.g0.f fVar) {
        this.b1 = fVar;
    }

    public void a(br.com.topaz.g.d dVar) {
        this.e1 = dVar;
    }

    public void a(br.com.topaz.f.g gVar) {
        this.D0 = gVar;
    }

    public void a(br.com.topaz.d.a aVar) {
        this.G0 = aVar;
    }

    public void a(br.com.topaz.c1.c cVar) {
        this.K0 = cVar;
    }

    public void a(br.com.topaz.c0.e eVar) {
        this.Z0 = eVar;
    }

    public void a(int i) {
        this.d1 = i;
    }

    public g a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        b(jSONObject);
        this.Z = jSONObject.getString(this.a);
        this.d0 = a(jSONObject, this.b, (String) null);
        this.e0 = a(jSONObject, "uel");
        this.f0 = jSONObject.getInt(this.c);
        this.g0 = jSONObject.getInt(this.d);
        this.h0 = jSONObject.getString(this.e);
        this.i0 = jSONObject.getBoolean(this.f);
        this.j0 = jSONObject.getBoolean(this.g);
        this.k0 = jSONObject.getBoolean(this.h);
        this.l0 = jSONObject.getString(this.i);
        this.m0 = a(jSONObject, this.j, false);
        this.o0 = a(jSONObject, this.l, false);
        this.p0 = a(jSONObject, this.m, false);
        this.q0 = a(jSONObject, this.n, false);
        this.r0 = a(jSONObject, this.f19o, false);
        this.c0 = a(jSONObject, this.X, false);
        try {
            this.n0 = jSONObject.getInt(this.k);
        } catch (JSONException unused) {
            this.n0 = 0;
            this.o0 = false;
        }
        try {
            this.s0 = jSONObject.getInt(this.p);
        } catch (JSONException unused2) {
            this.s0 = 0;
        }
        this.t0 = a(jSONObject, this.q, false);
        this.v0 = a(jSONObject, this.s, false);
        try {
            this.w0 = jSONObject.getString(this.t);
        } catch (JSONException unused3) {
            this.w0 = "";
            this.v0 = false;
        }
        this.u0 = a(jSONObject, this.r);
        this.A0 = a(jSONObject, this.f20x);
        this.x0 = a(jSONObject, this.u, false);
        try {
            this.y0 = jSONObject.getInt(this.v);
        } catch (JSONException unused4) {
            this.y0 = 0;
        }
        try {
            this.z0 = jSONObject.getInt(this.w);
        } catch (JSONException unused5) {
            this.z0 = 0;
        }
        this.B0 = a(jSONObject, this.y, true);
        this.C0 = a(jSONObject, this.z);
        try {
            a(new br.com.topaz.m.d(this.Y).a(jSONObject.getJSONObject(this.A)));
        } catch (NullPointerException | JSONException unused6) {
            this.F0 = new br.com.topaz.m.d(this.Y);
        }
        try {
            a(new br.com.topaz.f.g(this.Y).a(jSONObject.getJSONObject(this.E)));
        } catch (JSONException unused7) {
            this.D0 = new br.com.topaz.f.g(this.Y);
        }
        try {
            a(new br.com.topaz.s.l().a(jSONObject.getJSONObject("dlr")));
        } catch (JSONException unused8) {
            this.E0 = new br.com.topaz.s.l();
        }
        try {
            a(new br.com.topaz.d.a(this.Y).a(jSONObject.getJSONObject(this.F)));
        } catch (JSONException unused9) {
            this.G0 = new br.com.topaz.d.a(this.Y);
        }
        try {
            this.J0 = new br.com.topaz.heartbeat.sensors.g(this.Y).a(jSONObject.getJSONObject(this.I));
        } catch (NullPointerException | JSONException unused10) {
            this.J0 = new br.com.topaz.heartbeat.sensors.g(this.Y);
        }
        this.H0 = a(jSONObject, this.G, false);
        try {
            this.I0 = new br.com.topaz.k.a(this.Y).a(jSONObject.getJSONObject(this.H));
        } catch (JSONException unused11) {
            this.I0 = new br.com.topaz.k.a(this.Y);
        }
        try {
            a(new br.com.topaz.c1.c(this.Y).a(jSONObject.getJSONObject(this.J)));
        } catch (JSONException unused12) {
            this.K0 = new br.com.topaz.c1.c(this.Y);
        }
        try {
            this.L0 = new br.com.topaz.f0.d(this.Y).a(jSONObject.getJSONObject("n"));
        } catch (JSONException unused13) {
            this.L0 = new br.com.topaz.f0.d(this.Y);
        }
        try {
            this.M0 = new br.com.topaz.j0.c().a(jSONObject.getJSONObject("pi"));
        } catch (JSONException unused14) {
            this.M0 = new br.com.topaz.j0.c();
        }
        this.N0 = a(jSONObject, "ie", false);
        this.O0 = a(jSONObject);
        try {
            this.P0 = new a().a(jSONObject.getJSONObject("bi"));
        } catch (JSONException unused15) {
            this.P0 = new a();
        }
        try {
            a(new FaceStructure().a(jSONObject.getJSONObject("f")));
        } catch (NullPointerException | JSONException unused16) {
            this.R0 = new FaceStructure();
        }
        try {
            this.U0 = new br.com.topaz.w.c().a(jSONObject.getJSONObject("ec"));
        } catch (NullPointerException | JSONException unused17) {
            this.U0 = new br.com.topaz.w.c();
        }
        this.S0 = a(jSONObject, this.a0, false);
        this.T0 = a(jSONObject, this.b0, false);
        try {
            this.V0 = new QRCodeStructure().a(jSONObject.getJSONObject("qrc"));
        } catch (NullPointerException | JSONException unused18) {
            this.V0 = new QRCodeStructure();
        }
        try {
            a(new d().a(jSONObject.getJSONObject(this.M)));
        } catch (NullPointerException | JSONException unused19) {
            this.Q0 = new d();
        }
        try {
            a(new br.com.topaz.w0.c().a(jSONObject.getJSONObject("sw")));
        } catch (NullPointerException | JSONException unused20) {
            this.W0 = new br.com.topaz.w0.c();
        }
        try {
            a(new br.com.topaz.n0.c().a(jSONObject.getJSONObject(this.N)));
        } catch (Exception unused21) {
            a(new br.com.topaz.n0.c());
        }
        try {
            a(new br.com.topaz.n0.f().a(jSONObject.getJSONObject(this.O)));
        } catch (Exception unused22) {
            a(new br.com.topaz.n0.f());
        }
        try {
            a(new br.com.topaz.c0.e().a(jSONObject.getJSONObject("g")));
        } catch (NullPointerException | JSONException unused23) {
            this.Z0 = new br.com.topaz.c0.e();
        }
        try {
            a(new br.com.topaz.v.f(this.Y).a(jSONObject.getJSONObject(this.P)));
        } catch (NullPointerException | JSONException unused24) {
            a(new br.com.topaz.v.f(this.Y));
        }
        try {
            a(new br.com.topaz.g0.f().a(jSONObject.getJSONObject("oc")));
        } catch (NullPointerException | JSONException unused25) {
            a(new br.com.topaz.g0.f());
        }
        try {
            a(jSONObject.getInt(this.Q));
        } catch (Exception unused26) {
        }
        try {
            a(r.a(jSONObject.getJSONObject(this.R)));
        } catch (Exception unused27) {
            a(new r());
        }
        try {
            a(new br.com.topaz.g.d());
            if (jSONObject.has(this.S)) {
                this.e1 = this.e1.a(jSONObject.getJSONObject(this.S));
            }
        } catch (Exception unused28) {
        }
        try {
            a(new br.com.topaz.y0.g());
            if (jSONObject.has(this.U)) {
                a(X().a(jSONObject.getJSONObject(this.U)));
            }
        } catch (Exception unused29) {
        }
        try {
            a(new br.com.topaz.u0.f());
            if (jSONObject.has(this.T)) {
                a(f0().a(jSONObject.getJSONObject(this.T), this.d0, this.e0));
            }
        } catch (Exception unused30) {
        }
        try {
            this.h1 = new br.com.topaz.t0.f(this.Y).a(jSONObject.getJSONObject(this.V));
        } catch (Exception unused31) {
        }
        try {
            a(new br.com.topaz.z0.c().a(jSONObject.getJSONObject(DynamicLink.SocialMetaTagParameters.KEY_SOCIAL_IMAGE_LINK)));
        } catch (NullPointerException | JSONException unused32) {
            a(new br.com.topaz.z0.c());
        }
        try {
            this.k1 = new br.com.topaz.j.e().a(jSONObject.getJSONObject(this.W));
        } catch (Exception unused33) {
        }
        this.j1 = a(jSONObject, "elsv", false);
        try {
            this.l1 = new br.com.topaz.b0.g().a(jSONObject.getJSONObject("gl"));
        } catch (Exception unused34) {
            this.l1 = new br.com.topaz.b0.g();
        }
        try {
            this.m1 = new br.com.topaz.b.e().a(jSONObject.getJSONObject("as"));
        } catch (Exception unused35) {
            this.m1 = new br.com.topaz.b.e();
        }
        try {
            this.n1 = new br.com.topaz.b1.f().a(jSONObject.getJSONObject("ts"));
        } catch (Exception unused36) {
            this.n1 = new br.com.topaz.b1.f();
        }
        try {
            this.o1 = new br.com.topaz.h0.b().a(jSONObject.getJSONObject("occ"));
        } catch (Exception unused37) {
            this.o1 = new br.com.topaz.h0.b();
        }
        try {
            this.p1 = new i().a(jSONObject.getJSONObject("dmc"));
        } catch (Exception unused38) {
            this.p1 = new i();
        }
        try {
            this.q1 = new br.com.topaz.e.a().a(jSONObject.getJSONObject(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_AT));
        } catch (Exception unused39) {
            this.q1 = new br.com.topaz.e.a();
        }
        try {
            this.r1 = new br.com.topaz.k0.i().a(jSONObject.getJSONObject("pl"));
        } catch (Exception unused40) {
            this.r1 = new br.com.topaz.k0.i();
        }
        try {
            this.s1 = new br.com.topaz.i.u().a(jSONObject.getJSONObject("ciwl"));
        } catch (Exception unused41) {
            this.s1 = new br.com.topaz.i.u();
        }
        try {
            this.t1 = new br.com.topaz.u.c().a(jSONObject.getJSONObject("ed"));
        } catch (Exception unused42) {
            this.t1 = new br.com.topaz.u.c();
        }
        try {
            this.u1 = new br.com.topaz.p.b().a(jSONObject.getJSONObject("dd"));
        } catch (Exception unused43) {
            this.u1 = new br.com.topaz.p.b();
        }
        try {
            this.B1 = new SecureCallStructure().a(jSONObject.getJSONObject("sca"));
        } catch (Exception unused44) {
            this.B1 = new SecureCallStructure();
        }
        try {
            this.v1 = new br.com.topaz.e0.f().a(jSONObject.getJSONObject("ecd"));
        } catch (Exception unused45) {
            this.v1 = new br.com.topaz.e0.f();
        }
        try {
            this.w1 = new br.com.topaz.e0.c().a(jSONObject.getJSONObject("apd"));
        } catch (Exception unused46) {
            this.w1 = new br.com.topaz.e0.c();
        }
        try {
            this.x1 = new br.com.topaz.e0.j().a(jSONObject.getJSONObject("gacd"));
        } catch (Exception unused47) {
            this.x1 = new br.com.topaz.e0.j();
        }
        try {
            this.y1 = new br.com.topaz.e0.n().a(jSONObject.getJSONObject("udd"));
        } catch (Exception unused48) {
            this.y1 = new br.com.topaz.e0.n();
        }
        try {
            this.z1 = new br.com.topaz.a0.c().a(jSONObject.getJSONObject("fg"));
        } catch (Exception unused49) {
            this.z1 = new br.com.topaz.a0.c();
        }
        this.A1 = a(jSONObject, "pape", false);
        try {
            this.C1 = new br.com.topaz.m0.c().a(jSONObject.getJSONObject("pd"));
        } catch (Exception unused50) {
            this.C1 = new br.com.topaz.m0.c();
        }
        try {
            this.D1 = new f0().a(jSONObject.getJSONObject("sci"));
        } catch (JSONException unused51) {
            this.D1 = new f0();
        }
        try {
            this.E1 = new WebSocketStructure().a(jSONObject.getJSONObject("wsc"));
        } catch (Exception unused52) {
            this.E1 = new WebSocketStructure();
        }
        return this;
    }

    public br.com.topaz.b.e a() {
        return this.m1;
    }

    public SecureCallStructure Z() {
        return this.B1;
    }

    public List<String> Y() {
        return this.u0;
    }

    public br.com.topaz.y0.g X() {
        return this.g1;
    }

    public br.com.topaz.w0.c W() {
        return this.W0;
    }

    public f0 V() {
        return this.D1;
    }

    public List<String> U() {
        return this.C0;
    }

    public br.com.topaz.n0.f T() {
        return this.Y0;
    }

    public QRCodeStructure S() {
        return this.V0;
    }

    public br.com.topaz.m0.c R() {
        return this.C1;
    }

    public br.com.topaz.k0.i Q() {
        return this.r1;
    }

    public int P() {
        int i = this.n0;
        if (i < 60) {
            return 60;
        }
        return i;
    }

    public br.com.topaz.j0.c O() {
        return this.M0;
    }

    public br.com.topaz.h0.b N() {
        return this.o1;
    }

    public br.com.topaz.g0.f M() {
        return this.b1;
    }

    public br.com.topaz.f0.d L() {
        return this.L0;
    }

    public int K() {
        int i = this.z0;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public List<String> J() {
        return this.O0;
    }

    public String I() {
        return this.l0;
    }

    public br.com.topaz.c0.e H() {
        return this.Z0;
    }

    public int G() {
        return this.s0;
    }

    public br.com.topaz.b0.g F() {
        return this.l1;
    }

    public boolean E0() {
        return this.x0;
    }

    public br.com.topaz.e0.j E() {
        return this.x1;
    }

    public boolean D0() {
        return this.T0;
    }

    public String D() {
        return this.w0;
    }

    public boolean C0() {
        return this.S0;
    }

    public br.com.topaz.n0.c C() {
        return this.X0;
    }

    public boolean B0() {
        return this.B0;
    }

    public r B() {
        return this.c1;
    }

    public boolean A0() {
        return this.t0;
    }

    public br.com.topaz.a0.c A() {
        return this.z1;
    }

    public static String n() {
        return F1;
    }

    public static void e(String str) {
        F1 = str;
    }

    private String d(String str) {
        return str.replace(Global.UNDERSCORE, Global.HYPHEN);
    }

    private void b(JSONObject jSONObject) {
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("cv");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                if (a(jSONObject2.getString("v"), "4.31.0.1579451")) {
                    a(jSONObject, jSONObject2.getJSONObject(com.appsamurai.storyly.util.ui.blur.c.c));
                }
            }
        } catch (Exception unused) {
        }
    }

    public static boolean a(JSONObject jSONObject, String str, boolean z) {
        try {
            return jSONObject.getBoolean(str);
        } catch (JSONException unused) {
            return z;
        }
    }

    private void a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject2.get(next);
            if (jSONObject.has(next) && (obj instanceof JSONObject)) {
                a((JSONObject) jSONObject.get(next), (JSONObject) obj);
            } else {
                jSONObject.put(next, obj);
            }
        }
    }

    private List<String> a(JSONObject jSONObject, String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
        } catch (JSONException unused) {
        }
        return arrayList;
    }

    private List<String> a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("iul");
            for (int i = 0; i < jSONArray.length(); i++) {
                StringBuilder sb = new StringBuilder();
                sb.append(jSONArray.getString(i));
                sb.append(this.L);
                arrayList.add(sb.toString());
            }
        } catch (JSONException unused) {
        }
        return arrayList;
    }

    private String a(JSONObject jSONObject, String str, String str2) {
        try {
            return jSONObject.getString(str);
        } catch (JSONException unused) {
            return str2;
        }
    }

    public g(br.com.topaz.f1.u uVar) {
        this.a = uVar.a(16);
        this.b = uVar.a(17);
        this.c = uVar.a(18);
        this.d = uVar.a(19);
        this.e = uVar.a(20);
        this.f = uVar.a(21);
        this.g = uVar.a(22);
        this.h = uVar.a(23);
        this.i = uVar.a(24);
        this.j = uVar.a(25);
        this.k = uVar.a(26);
        this.l = uVar.a(27);
        this.m = uVar.a(28);
        this.n = uVar.a(29);
        this.p = uVar.a(30);
        this.q = uVar.a(31);
        this.r = uVar.a(32);
        this.s = uVar.a(33);
        this.t = uVar.a(34);
        this.u = uVar.a(35);
        this.v = uVar.a(36);
        this.w = uVar.a(37);
        this.f20x = uVar.a(38);
        this.y = uVar.a(39);
        this.z = uVar.a(40);
        this.A = uVar.a(42);
        this.B = uVar.a(9);
        this.C = uVar.a(10);
        this.D = uVar.a(11);
        this.E = uVar.a(43);
        this.F = uVar.a(44);
        this.G = uVar.a(45);
        this.H = uVar.a(46);
        this.I = uVar.a(47);
        this.J = uVar.a(48);
        this.M = uVar.a(123);
        this.N = uVar.a(144);
        this.O = uVar.a(200);
        this.Z = uVar.a(50);
        this.K = uVar.a(85);
        this.L = uVar.a(86);
        this.a0 = uVar.a(125);
        this.b0 = uVar.a(186);
        this.P = uVar.a(145);
        this.Q = uVar.a(TsExtractor.TS_STREAM_TYPE_AC4);
        this.R = uVar.a(173);
        this.S = uVar.a(175);
        this.U = uVar.a(176);
        this.T = uVar.a(178);
        this.V = uVar.a(179);
        this.W = uVar.a(193);
        this.X = uVar.a(197);
        this.Y = uVar;
    }
}
