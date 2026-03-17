package br.com.topaz.o;

import br.com.topaz.heartbeat.crypto.MidCrypt;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class o {
    private final n a;
    private final MidCrypt b;
    private final br.com.topaz.f1.u c;

    public void a(String str, String str2, String str3) {
        List<Map<String, String>> listA = a();
        HashMap map = new HashMap();
        map.put(Constants.KEY, str);
        map.put("value", str2);
        map.put(Constants.TIMESTAMP, str3);
        listA.add(map);
        if (listA.size() > 30) {
            listA = listA.subList(listA.size() - 30, listA.size());
        }
        this.a.a("KLJLKROZPXIUCIU", this.b.a(a(listA), this.c.a(174)));
    }

    public List<Map<String, String>> a() {
        try {
            return a(b());
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    private String b() {
        return new String(this.b.c(this.a.b("KLJLKROZPXIUCIU"), this.c.a(174)));
    }

    private List<Map<String, String>> a(String str) throws JSONException {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONArray(str);
        for (int i = 0; i < jSONArray.length(); i++) {
            HashMap map = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    private String a(List<Map<String, String>> list) {
        return new JSONArray((Collection) list).toString();
    }

    public o(n nVar, MidCrypt midCrypt, br.com.topaz.f1.u uVar) {
        this.a = nVar;
        this.b = midCrypt;
        this.c = uVar;
    }
}
