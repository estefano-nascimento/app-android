package br.com.topaz.w;

import android.util.Base64;
import br.com.topaz.f1.s;
import br.com.topaz.heartbeat.utils.OFDException;
import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private final OFDException a;
    private final br.com.topaz.q.a b;
    private final br.com.topaz.q.e c;
    private final br.com.topaz.f1.o d;
    private final s e;

    public void a(Map<String, String> map) {
        String str;
        try {
            if (!map.containsKey("x-u-id") || (str = map.get("x-u-id")) == null) {
                return;
            }
            map.put("x-ct-a", a(this.e.b(a()), a(str)));
        } catch (Exception e) {
            this.a.b(e, "219");
        }
    }

    private HashMap<String, String> a() {
        a aVar = new a();
        aVar.put("1", this.b.f());
        aVar.put("2", this.b.b());
        aVar.put("3", "4.31.0.1579451");
        aVar.put("4", this.c.j());
        aVar.put("5", EventMetricsAggregator.OS_NAME);
        aVar.put("6", Long.toString(System.currentTimeMillis()));
        aVar.put("7", this.d.a());
        return aVar;
    }

    public static class a extends HashMap<String, String> {
        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String put(String str, String str2) {
            if (str2 == null || str2.isEmpty()) {
                return null;
            }
            return (String) super.put(str, str2);
        }
    }

    public static String a(String str, int i) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        byte[] bArr = new byte[bytes.length];
        for (int i2 = 0; i2 != bytes.length; i2++) {
            bArr[i2] = (byte) (bytes[i2] ^ i);
        }
        return Base64.encodeToString(bArr, 10);
    }

    private int a(String str) {
        return Integer.parseInt(str.substring(str.length() - 2), 16);
    }

    public f(OFDException oFDException, br.com.topaz.q.a aVar, br.com.topaz.q.e eVar, br.com.topaz.f1.o oVar, s sVar) {
        this.a = oFDException;
        this.b = aVar;
        this.c = eVar;
        this.d = oVar;
        this.e = sVar;
    }
}
