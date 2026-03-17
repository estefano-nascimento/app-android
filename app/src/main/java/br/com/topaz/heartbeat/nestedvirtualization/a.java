package br.com.topaz.heartbeat.nestedvirtualization;

import br.com.topaz.e0.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends JSONObject {
    long c() {
        return optLong("3", 0L);
    }

    void b(long j) {
        try {
            put("3", j);
        } catch (Exception unused) {
        }
    }

    long b() {
        return optLong("2", 0L);
    }

    void a(long j) {
        try {
            put("2", j);
        } catch (Exception unused) {
        }
    }

    void a(int i) {
        try {
            put("1", i);
        } catch (Exception unused) {
        }
    }

    public Long a(f fVar) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!fVar.c()) {
                return null;
            }
            int iA = a();
            if ((iA == 162 || iA == 163) && jCurrentTimeMillis < b() + ((long) fVar.a())) {
                return Long.valueOf(b());
            }
        } catch (Exception unused) {
        }
        return null;
    }

    int a() {
        return optInt("1", 0);
    }

    public a(String str) {
        super(str);
    }

    public a() {
    }
}
