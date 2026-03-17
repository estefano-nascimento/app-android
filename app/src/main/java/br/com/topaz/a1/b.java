package br.com.topaz.a1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class b extends br.com.topaz.heartbeat.telemetry.a {
    private transient long j;
    private transient List<c> k;

    public void e(long j) {
        this.j = j;
    }

    public void a(c cVar) {
        if (this.k == null) {
            this.k = new ArrayList();
            HashMap<String, Object> map = new HashMap<>();
            map.put("fc", this.k);
            a(map);
        }
        this.k.add(cVar);
    }

    public long a() {
        return this.j;
    }
}
