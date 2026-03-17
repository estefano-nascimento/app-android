package br.com.topaz.o;

import android.content.Context;
import br.com.topaz.heartbeat.crypto.MidCrypt;
import com.dynatrace.android.agent.Global;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class p implements g0 {
    private final Context a;
    private br.com.topaz.n.d b;
    private br.com.topaz.f1.g c;
    private br.com.topaz.f1.u d;
    private MidCrypt e;
    private br.com.topaz.i1.b f;
    private n g;

    @Override // br.com.topaz.o.g0
    public void z() {
        c("ofd_hb_configuration");
    }

    @Override // br.com.topaz.o.g0
    public br.com.topaz.d.d y() {
        try {
            return (br.com.topaz.d.d) br.com.topaz.f1.l.a(new String(g("ofd_asms_whitelist_sender")), br.com.topaz.d.d.class);
        } catch (JsonSyntaxException | IOException unused) {
            return new br.com.topaz.d.d(new ArrayList());
        }
    }

    @Override // br.com.topaz.o.g0
    public String x() {
        try {
            return new String(g("ofd_bgp_list"));
        } catch (IOException unused) {
            return new String();
        }
    }

    @Override // br.com.topaz.o.g0
    public boolean w() {
        return d("ofd_as_whitelist");
    }

    @Override // br.com.topaz.o.g0
    public List<Map<String, String>> v() {
        r rVarB = l().B();
        if (!rVarB.e()) {
            return null;
        }
        return this.g.a(rVarB.a(), rVarB.c());
    }

    @Override // br.com.topaz.o.g0
    public br.com.topaz.d.c u() {
        try {
            return (br.com.topaz.d.c) br.com.topaz.f1.l.a(new String(g("ofd_asms_blacklist_url")), br.com.topaz.d.c.class);
        } catch (JsonSyntaxException | IOException unused) {
            return new br.com.topaz.d.c(new ArrayList());
        }
    }

    @Override // br.com.topaz.o.g0
    public boolean t() {
        return d("ofd_hb_configuration");
    }

    @Override // br.com.topaz.o.g0
    public List<j> s() {
        return h(new String(g("ofd_hb_domain_list")));
    }

    @Override // br.com.topaz.o.g0
    public HashMap<String, String> r() {
        try {
            return new br.com.topaz.b.g().a(new String(g("ofd_as_whitelist")));
        } catch (Exception unused) {
            return new HashMap<>();
        }
    }

    @Override // br.com.topaz.o.g0
    public boolean q() {
        return d("ofd_dlr2_list");
    }

    @Override // br.com.topaz.o.g0
    public boolean p() {
        return d("ofd_apd_whitelist");
    }

    @Override // br.com.topaz.o.g0
    public boolean o() {
        return d("ofd_pro_wtl");
    }

    @Override // br.com.topaz.o.g0
    public boolean n() {
        return d("ofd_hb_domain_list");
    }

    @Override // br.com.topaz.o.g0
    public void n(byte[] bArr) {
        b("ofd_ciwl_list", bArr);
    }

    @Override // br.com.topaz.o.g0
    public byte[] m() {
        try {
            return f("ofd_location_cache");
        } catch (JsonSyntaxException | IOException unused) {
            return null;
        }
    }

    @Override // br.com.topaz.o.g0
    public void m(byte[] bArr) {
        b("ofd_dlr2_list", bArr);
    }

    @Override // br.com.topaz.o.g0
    public void l(byte[] bArr) {
        b("ofd_hb_configuration", bArr);
    }

    @Override // br.com.topaz.o.g0
    public g l() {
        return new g(this.d).a(new String(g("ofd_hb_configuration")));
    }

    @Override // br.com.topaz.o.g0
    public void k(byte[] bArr) {
        b("ofd_asms_body_whitelist", bArr);
    }

    @Override // br.com.topaz.o.g0
    public br.com.topaz.i.s k() {
        try {
            return (br.com.topaz.i.s) br.com.topaz.f1.l.a(new String(g("ofd_ciwl_list")), br.com.topaz.i.s.class);
        } catch (JsonSyntaxException | IOException unused) {
            return new br.com.topaz.i.s();
        }
    }

    @Override // br.com.topaz.o.g0
    public void j(byte[] bArr) {
        b("ofd_asms_whitelist_sender", bArr);
    }

    @Override // br.com.topaz.o.g0
    public List<a0> j() {
        try {
            byte[] bArrG = g("ofd_nfl_list");
            Context context = this.a;
            return new b0(context != null ? context.getPackageName() : "").a(new String(bArrG));
        } catch (IOException | JSONException unused) {
            return new ArrayList();
        }
    }

    @Override // br.com.topaz.o.g0
    public boolean i() {
        return d("ofd_ciwl_list");
    }

    @Override // br.com.topaz.o.g0
    public void i(byte[] bArr) {
        b("ofd_hb_domain_list", bArr);
    }

    @Override // br.com.topaz.o.g0
    public boolean h() {
        return d("ofd_bgp_list");
    }

    @Override // br.com.topaz.o.g0
    public void h(byte[] bArr) {
        b("ofd_bgp_list", bArr);
    }

    @Override // br.com.topaz.o.g0
    public void g(byte[] bArr) {
        b("ofd_location_cache", bArr);
    }

    @Override // br.com.topaz.o.g0
    public List<k> g() {
        ArrayList arrayList;
        try {
            if (!d("ofd_err_cache")) {
                return new ArrayList();
            }
            synchronized (this.a) {
                byte[] bArrF = f("ofd_err_cache");
                c("ofd_err_cache");
                StringBuilder sb = new StringBuilder();
                sb.append(this.f.d());
                sb.append(this.f.c());
                arrayList = new ArrayList(Arrays.asList((k[]) new Gson().fromJson(new String(this.e.c(bArrF, sb.toString())), k[].class)));
            }
            return arrayList;
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    @Override // br.com.topaz.o.g0
    public byte[] f(String str) {
        if (!Arrays.asList(this.a.fileList()).contains(str)) {
            return this.g.b(this.c.a(str.getBytes()));
        }
        byte[] bArrB = this.g.b(str);
        b(str, bArrB);
        this.a.deleteFile(str);
        return bArrB;
    }

    @Override // br.com.topaz.o.g0
    public void f(byte[] bArr) {
        b("ofd_apd_whitelist", bArr);
    }

    @Override // br.com.topaz.o.g0
    public List<br.com.topaz.s.c> f() {
        try {
            return new br.com.topaz.s.d().a(new String(g("ofd_dlr2_list")));
        } catch (IOException unused) {
            return new ArrayList();
        }
    }

    @Override // br.com.topaz.o.g0
    public byte[] e(String str) {
        return f(str);
    }

    @Override // br.com.topaz.o.g0
    public boolean e() {
        return d("ofd_hb_event_list");
    }

    @Override // br.com.topaz.o.g0
    public void e(byte[] bArr) {
        b("ofd_nfl_list", bArr);
    }

    @Override // br.com.topaz.o.g0
    public boolean d(String str) {
        return this.g.a(this.c.a(str.getBytes())) || this.g.a(str);
    }

    @Override // br.com.topaz.o.g0
    public void d(byte[] bArr) {
        b("ofd_as_whitelist", bArr);
    }

    @Override // br.com.topaz.o.g0
    public Map<String, String> d() {
        try {
            return new br.com.topaz.e0.e().a(new String(g("ofd_apd_whitelist")));
        } catch (Exception unused) {
            return new HashMap();
        }
    }

    @Override // br.com.topaz.o.g0
    public void c(byte[] bArr) {
        b("ofd_pro_wtl", bArr);
    }

    @Override // br.com.topaz.o.g0
    public void c(String str) {
        this.g.c(this.c.a(str.getBytes()));
    }

    @Override // br.com.topaz.o.g0
    public List<String> c() {
        try {
            JSONArray jSONArray = new JSONObject(new String(g("ofd_pro_wtl"))).getJSONArray("pwl");
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
            return arrayList;
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    @Override // br.com.topaz.o.g0
    public boolean b(String str, String str2) {
        StringBuilder sb = new StringBuilder("ofd_secure_call_");
        sb.append(str);
        sb.append(Global.UNDERSCORE);
        sb.append(str2);
        return d(sb.toString());
    }

    @Override // br.com.topaz.o.g0
    public void b(byte[] bArr) {
        b("ofd_asms_blacklist_sender", bArr);
    }

    @Override // br.com.topaz.o.g0
    public void b(List<String> list) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                dataOutputStream.writeUTF(it.next());
            }
            b("ofd_hb_event_list", byteArrayOutputStream.toByteArray());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // br.com.topaz.o.g0
    public void b(String str, byte[] bArr) {
        try {
            this.g.a(this.c.a(str.getBytes()), bArr);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // br.com.topaz.o.g0
    public void b(String str) {
        List<String> listA = a();
        listA.add(str);
        b(listA);
    }

    @Override // br.com.topaz.o.g0
    public br.com.topaz.d.d b() {
        try {
            return (br.com.topaz.d.d) br.com.topaz.f1.l.a(new String(g("ofd_asms_blacklist_sender")), br.com.topaz.d.d.class);
        } catch (JsonSyntaxException | IOException unused) {
            return new br.com.topaz.d.d(new ArrayList());
        }
    }

    @Override // br.com.topaz.o.g0
    public void a(byte[] bArr, String str, String str2) {
        b(String.format("%s_%s_%s", "ofd_secure_call", str, str2), bArr);
    }

    @Override // br.com.topaz.o.g0
    public void a(byte[] bArr) {
        b("ofd_asms_blacklist_url", bArr);
    }

    @Override // br.com.topaz.o.g0
    public void a(List<k> list) {
        try {
            List<k> listG = g();
            synchronized (this.a) {
                ArrayList arrayList = new ArrayList(list);
                for (k kVar : listG) {
                    int iIndexOf = arrayList.indexOf(kVar);
                    if (iIndexOf >= 0) {
                        int iA = kVar.a();
                        k kVar2 = arrayList.get(iIndexOf);
                        kVar2.a(kVar2.a() + iA);
                    } else {
                        arrayList.add(kVar);
                    }
                }
                c(arrayList);
            }
        } catch (Exception unused) {
        }
    }

    @Override // br.com.topaz.o.g0
    public void a(String str, byte[] bArr) {
        b(str, bArr);
    }

    @Override // br.com.topaz.o.g0
    public void a(String str) {
        c(str);
    }

    @Override // br.com.topaz.o.g0
    public void a(br.com.topaz.v.h hVar) {
        try {
            List<k> listG = g();
            l();
            if (listG.size() >= l().u().e()) {
                return;
            }
            synchronized (this.a) {
                k kVar = new k(hVar);
                int iIndexOf = listG.indexOf(kVar);
                if (iIndexOf >= 0) {
                    k kVar2 = listG.get(iIndexOf);
                    kVar2.a(kVar2.a() + 1);
                } else {
                    listG.add(kVar);
                }
                c(listG);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // br.com.topaz.o.g0
    public List<String> a() {
        try {
            byte[] bArrF = f("ofd_hb_event_list");
            ArrayList arrayList = new ArrayList();
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArrF));
            while (dataInputStream.available() > 0) {
                arrayList.add(dataInputStream.readUTF());
            }
            return arrayList;
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    @Override // br.com.topaz.o.g0
    public String a(String str, String str2) {
        try {
            return new String(g(String.format("%s_%s_%s", "ofd_secure_call", str, str2)));
        } catch (JsonSyntaxException | IOException unused) {
            return "";
        }
    }

    @Override // br.com.topaz.o.g0
    public br.com.topaz.d.c A() {
        try {
            return (br.com.topaz.d.c) br.com.topaz.f1.l.a(new String(g("ofd_asms_body_whitelist")), br.com.topaz.d.c.class);
        } catch (JsonSyntaxException | IOException unused) {
            return new br.com.topaz.d.c(new ArrayList());
        }
    }

    private List<j> h(String str) throws JSONException {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONObject(str).getJSONArray("domainList");
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String string = jSONObject.names().getString(0);
            JSONArray jSONArray2 = jSONObject.getJSONArray(string);
            j jVar = new j();
            jVar.a(string);
            jVar.a(a(jSONArray2));
            arrayList.add(jVar);
        }
        return arrayList;
    }

    private byte[] g(String str) {
        return this.b.a(f(str));
    }

    private void c(List<k> list) {
        String json = new Gson().toJson(list);
        StringBuilder sb = new StringBuilder();
        sb.append(this.f.d());
        sb.append(this.f.c());
        b("ofd_err_cache", this.e.a(json, sb.toString()));
    }

    private List<String> a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(jSONArray.getString(i));
        }
        return arrayList;
    }

    public p(Context context, br.com.topaz.n.d dVar, br.com.topaz.f1.g gVar, br.com.topaz.f1.u uVar, MidCrypt midCrypt, br.com.topaz.i1.b bVar, n nVar) {
        this.a = context;
        this.b = dVar;
        this.c = gVar;
        this.d = uVar;
        this.e = midCrypt;
        this.f = bVar;
        this.g = nVar;
    }
}
