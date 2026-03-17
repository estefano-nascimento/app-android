package br.com.topaz.a1;

import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class e extends br.com.topaz.heartbeat.telemetry.a {
    private transient long j;
    private transient long k;

    public void g(long j) {
        this.j = j;
    }

    public void f(long j) {
        this.k = j;
    }

    public void e(long j) {
        this.i.put("lt", Long.valueOf(j));
    }

    public void b(int i) {
        this.i.put("vc", Integer.valueOf(i));
    }

    public long b() {
        return this.j;
    }

    public long a() {
        return this.k;
    }

    public e() {
        this.i = new HashMap<>();
    }
}
