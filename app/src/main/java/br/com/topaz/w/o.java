package br.com.topaz.w;

import br.com.topaz.f1.s;
import br.com.topaz.heartbeat.crypto.MidCrypt;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o0.d;
import br.com.topaz.w.c;
import com.dynatrace.android.agent.AdkSettings;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class o extends br.com.topaz.d1.a {
    private c b;
    private br.com.topaz.o.m c;
    private br.com.topaz.o0.d d;
    private g0 e;
    private br.com.topaz.w0.d f;
    private OFDException g;
    private HashMap<String, String> h;
    private s i;
    private MidCrypt j;
    private br.com.topaz.n.c k;
    private k l;
    private int m;
    private l n;

    /* JADX INFO: renamed from: o */
    private f f28o;

    public interface c {
        void b();

        void e();
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        c.a aVarA;
        try {
            if (f()) {
                return;
            }
            br.com.topaz.o.g gVarL = this.e.l();
            try {
                aVarA = gVarL.v().a(this.c.c());
            } catch (NullPointerException unused) {
                aVarA = null;
            }
            String strA = a(aVarA);
            br.com.topaz.w0.c cVarW = gVarL.W();
            if (cVarW.d()) {
                strA = a(strA, "53", cVarW.a(), cVarW.c(), cVarW.b());
            }
            String strA2 = strA;
            br.com.topaz.o.d dVarI = gVarL.i();
            if (dVarI.e()) {
                strA2 = a(strA2, "55", dVarI.a(), dVarI.c(), dVarI.b());
            }
            br.com.topaz.o.a aVarG = gVarL.g();
            if (aVarG.d()) {
                strA2 = a(strA2, "56", aVarG.a(), aVarG.c(), aVarG.b());
            }
            this.k.c(gVarL.y());
            String strA3 = this.k.a(strA2);
            String strA4 = this.j.a(strA2.getBytes());
            this.h.put("x-ct-id", b(this.c.c()));
            this.h.put("x-u-id", strA4);
            this.h.put("x-u-c", AdkSettings.PLATFORM_TYPE_MOBILE);
            if (gVarL.w()) {
                this.f28o.a(this.h);
            }
            a(a(gVarL).a(), strA3, this.h, true);
        } catch (Exception e) {
            this.g.b(e, "008");
        }
    }

    public void a(c cVar) {
        this.b = cVar;
    }

    public void a(l lVar) {
        this.n = lVar;
    }

    private boolean g() {
        return !this.e.l().b0() || this.f.g();
    }

    private boolean f() {
        return c() && !this.e.l().B0();
    }

    public void d() {
        if (this.e.e()) {
            try {
                List<String> listA = this.e.a();
                this.e.b(new ArrayList());
                Iterator<String> it = listA.iterator();
                while (it.hasNext()) {
                    br.com.topaz.o.l lVarA = a(it.next());
                    HashMap<String, String> mapB = lVarA.b();
                    mapB.put("x-u-c", String.valueOf(Integer.valueOf(mapB.get("x-u-c")).intValue() + 1));
                    lVarA.a(mapB);
                    this.m = 0;
                    a(lVarA.c(), lVarA.a(), lVarA.b(), false);
                }
            } catch (Exception e) {
                this.g.b(e, "009");
            }
        }
    }

    private boolean c() {
        return this.c.e();
    }

    static /* synthetic */ int c(o oVar) {
        int i = oVar.m;
        oVar.m = i + 1;
        return i;
    }

    private String b(String str) {
        return (str.isEmpty() && c()) ? this.l.a("LG") : this.l.a(str);
    }

    public void a(List<String> list, String str, HashMap<String, String> map, boolean z) {
        int size = list.size();
        int i = this.m;
        if (size - 1 < i) {
            a(str, list, map);
            return;
        }
        String str2 = list.get(i);
        try {
            if (g()) {
                this.d.b(str2, map, str, new a(z, list, str, map));
            } else {
                a(str, list, map);
            }
        } catch (IOException | JSONException e) {
            this.g.b(e, "085");
        }
    }

    private void a(String str, List<String> list, HashMap<String, String> map) {
        this.e.b(this.i.c(new br.com.topaz.o.l(str, list, map)));
        this.b.e();
    }

    private String a(String str, String str2, String str3, int i, int i2) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray(str2);
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                arrayList.add(jSONArray.getJSONObject(i3));
            }
            Collections.sort(arrayList, new b(str2, str3, i == 1));
            List listSubList = arrayList.subList(0, i2 > 0 ? Math.min(i2, arrayList.size()) : arrayList.size());
            jSONObject.remove(str2);
            jSONObject.put(str2, new JSONArray((Collection) listSubList));
            return jSONObject.toString();
        } catch (JSONException e) {
            if (str2.equals("53")) {
                this.g.b(e, "082");
            }
            if (str2.equals("55")) {
                this.g.b(e, "081");
            }
            if (str2.equals("56")) {
                this.g.b(e, "083");
            }
            return str;
        }
    }

    class a implements d.a {
        final /* synthetic */ boolean a;
        final /* synthetic */ List b;
        final /* synthetic */ String c;
        final /* synthetic */ HashMap d;

        @Override // br.com.topaz.o0.d.a
        public void onFailure(int i) {
            o.c(o.this);
            o.this.a(this.b, this.c, this.d, this.a);
        }

        @Override // br.com.topaz.o0.d.a
        public void a(int i, byte[] bArr) {
            if (this.a) {
                o.this.d();
                o.this.b.b();
            }
        }

        a(boolean z, List list, String str, HashMap map) {
            this.a = z;
            this.b = list;
            this.c = str;
            this.d = map;
        }
    }

    private String a(c.a aVar) {
        if (aVar == null) {
            return new Gson().toJson(this.c);
        }
        int iB = aVar.b();
        List<String> listA = aVar.a();
        ArrayList arrayList = new ArrayList();
        for (String str : listA) {
            if (!str.contains(".")) {
                arrayList.add(br.com.topaz.f1.f.a(str, br.com.topaz.o.m.class));
            }
        }
        Gson gsonCreate = new GsonBuilder().addSerializationExclusionStrategy(new e(arrayList, iB)).create();
        return iB == 2 ? new m(gsonCreate.toJson(this.c), this.g).a(aVar) : gsonCreate.toJson(this.c);
    }

    class b implements Comparator<JSONObject> {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ boolean c;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a */
        public int compare(JSONObject jSONObject, JSONObject jSONObject2) {
            Object obj;
            String str;
            String str2;
            Boolean bool;
            Boolean bool2;
            Long l;
            Long l2;
            Integer num;
            Integer num2;
            try {
                if (this.a.equals("55")) {
                    obj = jSONObject.getJSONObject("i").get(this.b);
                    jSONObject2 = jSONObject2.getJSONObject("i");
                } else {
                    obj = jSONObject.get(this.b);
                }
                Object obj2 = jSONObject2.get(this.b);
                if (obj instanceof Integer) {
                    if (this.c) {
                        num2 = (Integer) obj;
                        num = (Integer) obj2;
                    } else {
                        Integer num3 = (Integer) obj2;
                        num = (Integer) obj;
                        num2 = num3;
                    }
                    return num2.compareTo(num);
                }
                if (obj instanceof Long) {
                    if (this.c) {
                        l2 = (Long) obj;
                        l = (Long) obj2;
                    } else {
                        Long l3 = (Long) obj2;
                        l = (Long) obj;
                        l2 = l3;
                    }
                    return l2.compareTo(l);
                }
                if (obj instanceof Boolean) {
                    if (this.c) {
                        bool2 = (Boolean) obj;
                        bool = (Boolean) obj2;
                    } else {
                        Boolean bool3 = (Boolean) obj2;
                        bool = (Boolean) obj;
                        bool2 = bool3;
                    }
                    return bool2.compareTo(bool);
                }
                if (this.c) {
                    str2 = (String) obj;
                    str = (String) obj2;
                } else {
                    String str3 = (String) obj2;
                    str = (String) obj;
                    str2 = str3;
                }
                return str2.compareToIgnoreCase(str);
            } catch (Exception unused) {
                return 0;
            }
        }

        b(String str, String str2, boolean z) {
            this.a = str;
            this.b = str2;
            this.c = z;
        }
    }

    private l a(br.com.topaz.o.g gVar) {
        l lVar = this.n;
        if (lVar != null) {
            return lVar;
        }
        String strN0 = gVar.n0();
        if (this.c.c().equals("SN") && gVar.e0().e() && !gVar.e0().a().isEmpty()) {
            strN0 = gVar.e0().a();
        }
        if (this.c.c().equals("HB_L") && gVar.H().e() && !gVar.H().a().isEmpty()) {
            strN0 = gVar.H().a();
        }
        l lVarA = l.a(strN0, gVar.o0());
        this.n = lVarA;
        return lVarA;
    }

    private br.com.topaz.o.l a(String str) {
        try {
            return (br.com.topaz.o.l) this.i.b(str, br.com.topaz.o.l.class);
        } catch (Exception unused) {
            return new br.com.topaz.o.l(str, this.e.l().o0(), new HashMap());
        }
    }

    public o(br.com.topaz.x.a aVar, br.com.topaz.o.m mVar, br.com.topaz.o0.d dVar, g0 g0Var, br.com.topaz.w0.d dVar2, HashMap<String, String> map, s sVar, MidCrypt midCrypt, br.com.topaz.n.c cVar, OFDException oFDException, k kVar, f fVar) {
        super(aVar);
        this.c = mVar;
        this.d = dVar;
        this.e = g0Var;
        this.f = dVar2;
        this.g = oFDException;
        this.h = map;
        this.i = sVar;
        this.j = midCrypt;
        this.k = cVar;
        this.l = kVar;
        this.f28o = fVar;
        this.m = 0;
    }
}
