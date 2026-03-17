package br.com.topaz.l0;

import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.k0.f;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d extends HashMap<String, Object> {
    public Object l() {
        return get("w");
    }

    public void k(String str) {
        put("w", str);
    }

    public Object k() {
        return get("t");
    }

    public void j(String str) {
        put("t", str);
    }

    public Object j() {
        return get("sh");
    }

    public void i(String str) {
        put("sh", str);
    }

    public Object i() {
        return get("o");
    }

    public void h(String str) {
        put("o", str);
    }

    public Object h() {
        return get("md");
    }

    public void g(String str) {
        put("md", str);
    }

    public Object g() {
        return get("lastUpdate");
    }

    public void f(String str) {
        put("lastUpdate", str);
    }

    public Object f() {
        return get("i");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return (dVar.g() == null || g() == null || !dVar.g().equals(g())) ? false : true;
    }

    public void e(String str) {
        put("i", str);
    }

    public Object e() {
        return get("installationDate");
    }

    public void d(String str) {
        put("installationDate", str);
    }

    public Object d() {
        return get("s");
    }

    public void c(String str) {
        put("s", str);
    }

    public Object c() {
        return get("detectionDate");
    }

    public void b(String str) {
        put("detectionDate", str);
    }

    public Object b() {
        return get(com.appsamurai.storyly.util.ui.blur.c.c);
    }

    public void a(JSONObject jSONObject) {
        putAll(b(jSONObject));
    }

    public void a(String str) {
        put("a", str);
    }

    public void a(Object obj) {
        put(com.appsamurai.storyly.util.ui.blur.c.c, obj);
    }

    public void a(int i) {
        put(TtmlNode.TAG_P, Integer.valueOf(i));
    }

    public Object a() {
        return get("a");
    }

    private Map<String, Object> b(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objB = jSONObject.get(next);
            if (objB instanceof JSONObject) {
                objB = b((JSONObject) objB);
            }
            map.put(next, objB);
        }
        return map;
    }

    private static String a(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZZZZ");
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        return simpleDateFormat.format(date);
    }

    public static d a(f fVar, OFDException oFDException) {
        br.com.topaz.k0.a aVar = new br.com.topaz.k0.a(oFDException);
        Date dateC = fVar.c();
        Date dateE = fVar.e();
        d dVar = new d(aVar.a(fVar.j()), aVar.b(fVar.j()), dateC, new Date(), dateE, aVar.a(fVar.i()), fVar.d(), Boolean.valueOf(fVar.b() != null ? fVar.b().booleanValue() : false), fVar.k(), fVar.h());
        dVar.a(fVar.a());
        dVar.h(fVar.f());
        dVar.k(fVar.l());
        return dVar;
    }

    public d(JSONObject jSONObject) {
        a(jSONObject);
    }

    public d(String str, String str2, Date date, Date date2, Date date3, Object obj, String str3, Boolean bool, String str4, int i) {
        g(str);
        i(str2);
        d(a(date));
        b(a(date2));
        f(a(date3));
        a(obj);
        e(str3);
        c(Boolean.toString(bool.booleanValue()));
        j(str4);
        if (i > 0) {
            a(i);
        }
    }

    public d() {
    }
}
