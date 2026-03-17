package br.com.topaz.j;

import br.com.topaz.f1.v;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import com.google.android.material.timepicker.TimeModel;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private final g0 a;
    private final Lock b = new ReentrantLock();

    public void a(long j) {
        try {
            try {
                this.b.lock();
                this.a.b(new v().a(192), String.format(Locale.US, TimeModel.NUMBER_FORMAT, Long.valueOf(j)).getBytes(StandardCharsets.UTF_8));
            } catch (Exception unused) {
                OFDException.a("185");
            }
        } finally {
            this.b.unlock();
        }
    }

    public long a() {
        long j;
        try {
            try {
                this.b.lock();
                j = Long.parseLong(new String(this.a.f(new v().a(192)), StandardCharsets.UTF_8));
            } catch (Exception unused) {
                OFDException.a("186");
                j = -1;
            }
            return j;
        } finally {
            this.b.unlock();
        }
    }

    public static d a(g0 g0Var) {
        return new d(g0Var);
    }

    public d(g0 g0Var) {
        this.a = g0Var;
    }
}
