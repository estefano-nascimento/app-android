package br.com.topaz.heartbeat.face;

import br.com.topaz.o.x;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class FaceStructure {
    private int A;
    private List<a> B;
    private ArrayList<x> C;
    private boolean D;
    private int E;
    private br.com.topaz.a1.d F;
    private int G;
    private int H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    private long N;
    private int O;
    private int P;
    private boolean Q;
    private int R;
    private JSONObject S = new JSONObject();
    private boolean a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private double i;
    private int j;
    private int k;
    private int l;
    private boolean m;
    private int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<String> f9o;
    private int p;
    private boolean q;
    private int r;
    private int s;
    private boolean t;
    private String u;
    private String v;
    private String w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f10x;
    private boolean y;
    private int z;

    public boolean z() {
        return this.t;
    }

    public boolean y() {
        return this.a;
    }

    public int x() {
        return this.A;
    }

    public int w() {
        return this.z;
    }

    public int v() {
        return this.E;
    }

    public String u() {
        return this.v;
    }

    public int t() {
        return this.R;
    }

    public String s() {
        return this.w;
    }

    public String r() {
        return this.u;
    }

    public long q() {
        return this.N;
    }

    public int p() {
        return this.O;
    }

    public ArrayList<x> o() {
        return this.C;
    }

    public int n() {
        return this.P;
    }

    public List<a> m() {
        return this.B;
    }

    public int l() {
        return this.s;
    }

    public int k() {
        return this.p;
    }

    public List<String> j() {
        return this.f9o;
    }

    public int i() {
        return this.H;
    }

    public int h() {
        return this.G;
    }

    public int g() {
        return this.j;
    }

    public double f() {
        return this.i;
    }

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        if (obj == null || !FaceStructure.class.isAssignableFrom(obj.getClass())) {
            return false;
        }
        for (Field field : getClass().getDeclaredFields()) {
            try {
                obj2 = field.get(this);
                obj3 = field.get(obj);
            } catch (IllegalAccessException unused) {
            }
            if (obj2 != obj3 && !obj2.equals(obj3)) {
                return false;
            }
        }
        return true;
    }

    public int e() {
        return this.l;
    }

    public int d() {
        return this.n;
    }

    public int c() {
        return this.k;
    }

    public class a {
        private int a;
        private int b;
        private String c;
        private int d;
        private boolean e;
        private String f;
        private boolean g;

        public boolean g() {
            return this.e;
        }

        public boolean f() {
            return this.g;
        }

        public String e() {
            return this.f;
        }

        public int d() {
            return this.d;
        }

        public a c(int i) {
            this.d = i;
            return this;
        }

        public int c() {
            return this.a;
        }

        public String b() {
            return this.c;
        }

        public a b(boolean z) {
            this.e = z;
            return this;
        }

        public a b(String str) {
            this.f = str;
            return this;
        }

        public a b(int i) {
            this.a = i;
            return this;
        }

        public a a(boolean z) {
            this.g = z;
            return this;
        }

        public a a(String str) {
            this.c = str;
            return this;
        }

        public a a(int i) {
            this.b = i;
            return this;
        }

        public int a() {
            return this.b;
        }

        public a() {
        }
    }

    public br.com.topaz.a1.d b() {
        return this.F;
    }

    public void a(HashMap<String, Object> map) {
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    if (str != null && str.equalsIgnoreCase("PASSIVE_FACE_LIVENESS") && ((Boolean) map.get("PASSIVE_FACE_LIVENESS")).booleanValue()) {
                        this.Q = true;
                        K();
                    }
                }
            } catch (Exception unused) {
                System.out.println("OFDHB:192");
            }
        }
    }

    public String a() {
        return this.f10x;
    }

    public FaceStructure a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("e");
        } catch (JSONException unused) {
            this.a = false;
        }
        try {
            this.b = jSONObject.getString("fbai");
        } catch (JSONException unused2) {
            this.b = "";
        }
        try {
            this.c = jSONObject.getString("fbak");
        } catch (JSONException unused3) {
            this.c = "";
        }
        try {
            this.d = jSONObject.getString("fbpi");
        } catch (JSONException unused4) {
            this.d = "";
        }
        try {
            this.e = jSONObject.getString("fbdbu");
        } catch (JSONException unused5) {
            this.e = "";
        }
        try {
            this.f = jSONObject.getString("fbgsi");
        } catch (JSONException unused6) {
            this.f = "";
        }
        try {
            this.g = jSONObject.getString("fbsb");
        } catch (JSONException unused7) {
            this.g = "";
        }
        try {
            this.h = jSONObject.getString("fbn");
        } catch (JSONException unused8) {
            this.h = "";
        }
        try {
            this.i = jSONObject.getDouble("fbmfs");
        } catch (JSONException unused9) {
            this.i = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        try {
            this.j = jSONObject.getInt("fbmt");
        } catch (JSONException unused10) {
            this.j = 0;
        }
        try {
            this.k = jSONObject.getInt("fbct");
        } catch (JSONException unused11) {
            this.k = 0;
        }
        try {
            this.l = jSONObject.getInt("fblt");
        } catch (JSONException unused12) {
            this.l = 0;
        }
        try {
            this.m = jSONObject.getBoolean("fbte");
        } catch (JSONException unused13) {
            this.m = false;
        }
        try {
            this.n = jSONObject.getInt("fbif");
        } catch (JSONException unused14) {
            this.n = 0;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("lvi");
            this.f9o = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                this.f9o.add(jSONArray.getString(i));
            }
        } catch (JSONException unused15) {
            this.f9o = new ArrayList();
        }
        try {
            this.p = jSONObject.getInt("lvin");
        } catch (JSONException unused16) {
            this.p = 0;
        }
        try {
            this.q = jSONObject.getBoolean("lvir");
        } catch (JSONException unused17) {
            this.q = false;
        }
        try {
            this.r = jSONObject.getInt("lvicf");
        } catch (JSONException unused18) {
            this.r = 0;
        }
        try {
            this.s = jSONObject.getInt("lvnf");
        } catch (JSONException unused19) {
            this.s = 0;
        }
        try {
            this.t = jSONObject.getBoolean("fre");
        } catch (JSONException unused20) {
            this.t = false;
        }
        try {
            this.u = jSONObject.getString("pk");
        } catch (JSONException unused21) {
            this.u = "";
            this.t = false;
        }
        try {
            this.v = jSONObject.getString("u");
        } catch (JSONException unused22) {
            this.v = "";
            this.t = false;
        }
        try {
            this.w = jSONObject.getString("pki");
        } catch (JSONException unused23) {
            this.w = "";
            this.t = false;
        }
        this.f10x = jSONObject.optString("bu");
        this.y = jSONObject.optBoolean("wmen");
        this.z = jSONObject.optInt("wmql", 80);
        this.A = jSONObject.optInt("wmrw", 480);
        try {
            JSONArray jSONArray2 = jSONObject.getJSONArray("wmmks");
            this.B = new ArrayList();
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                a aVarA = new a().a(jSONObject2.optInt("mal", 80)).a(jSONObject2.optString("mcl", "black")).b(jSONObject2.optInt("mpo", 3)).c(jSONObject2.optInt("msz", 40)).b(jSONObject2.optBoolean("mul")).b(jSONObject2.optString("mtx", "")).a(jSONObject2.optBoolean("mid"));
                if (!aVarA.e().equals("")) {
                    this.B.add(aVarA);
                }
            }
        } catch (JSONException unused24) {
        }
        try {
            JSONArray jSONArray3 = jSONObject.getJSONArray("wmmtd");
            this.C = new ArrayList<>();
            for (int i3 = 0; i3 < jSONArray3.length(); i3++) {
                JSONObject jSONObject3 = jSONArray3.getJSONObject(i3);
                x xVarA = new x().a(jSONObject3.optString("k", "")).b(jSONObject3.optString("v", "")).a(jSONObject3.optBoolean("mid"));
                if (!xVarA.a().equals("") && !xVarA.b().equals("")) {
                    this.C.add(xVarA);
                }
            }
        } catch (JSONException unused25) {
        }
        try {
            this.D = jSONObject.getBoolean("tre");
        } catch (JSONException unused26) {
            this.D = false;
        }
        try {
            this.E = jSONObject.getInt("trq");
        } catch (JSONException unused27) {
            this.E = 0;
            this.D = false;
        }
        try {
            this.I = jSONObject.getBoolean("pf");
        } catch (JSONException unused28) {
            this.I = false;
        }
        try {
            this.F = new br.com.topaz.a1.d().a(jSONObject.getJSONObject("t"));
        } catch (JSONException unused29) {
            this.F = new br.com.topaz.a1.d();
        }
        try {
            this.G = jSONObject.getInt("imh");
        } catch (JSONException unused30) {
            this.G = 0;
        }
        try {
            this.H = jSONObject.getInt("imw");
        } catch (JSONException unused31) {
            this.H = 0;
        }
        this.N = jSONObject.optLong("nfd");
        this.J = jSONObject.optBoolean("vfe", true);
        this.K = jSONObject.optBoolean("vftc");
        this.L = jSONObject.optBoolean("vftf");
        this.M = jSONObject.optBoolean("vfim");
        this.O = jSONObject.optInt("miffp");
        this.P = jSONObject.optInt("maffp");
        this.R = jSONObject.optInt("rto");
        try {
            this.S = jSONObject.getJSONObject("fpl");
        } catch (JSONException unused32) {
        }
        return this;
    }

    public boolean J() {
        return this.y;
    }

    public boolean I() {
        return this.L;
    }

    public boolean H() {
        return this.K;
    }

    public boolean G() {
        return this.M;
    }

    public boolean F() {
        return this.J;
    }

    public boolean E() {
        return this.D;
    }

    public boolean D() {
        return this.I;
    }

    public boolean C() {
        return this.Q;
    }

    public boolean B() {
        return this.q;
    }

    public boolean A() {
        return this.m;
    }

    private void K() throws JSONException {
        if (this.S.has("lvir")) {
            this.q = this.S.getBoolean("lvir");
        }
        if (this.S.has("lvin")) {
            this.p = this.S.getInt("lvin");
        }
        if (this.S.has("lvi")) {
            JSONArray jSONArray = this.S.getJSONArray("lvi");
            this.f9o = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                this.f9o.add(jSONArray.getString(i));
            }
        }
        if (this.S.has("lvnf")) {
            this.s = this.S.getInt("lvnf");
        }
        if (this.S.has("wmql")) {
            this.z = this.S.getInt("wmql");
        }
        if (this.S.has("wmrw")) {
            this.A = this.S.getInt("wmrw");
        }
        if (this.S.has("nfd")) {
            this.N = this.S.getLong("nfd");
        }
    }
}
