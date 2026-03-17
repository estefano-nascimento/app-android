package br.com.topaz.i;

import androidx.work.Data;
import androidx.work.ListenableWorker;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class x {
    private final Data a;
    private final br.com.topaz.o.p b;
    private final br.com.topaz.o.h0 c;

    public ListenableWorker.Result a() throws Throwable {
        try {
            Object obj = this.a.IsEnabledMessageCompanion.get("s");
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = this.a.IsEnabledMessageCompanion.get("n");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            Data data = this.a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object obj3 = data.IsEnabledMessageCompanion.get("t");
            if (obj3 instanceof Long) {
                jCurrentTimeMillis = ((Long) obj3).longValue();
            }
            if (str != null && str2 != null && jCurrentTimeMillis > 0 && !str.equals("IDLE")) {
                if (m.a(this.c.D(), this.b.l().h())) {
                    return ListenableWorker.Result.FlutterError();
                }
                this.c.k();
                this.c.a(a(str2, jCurrentTimeMillis, str));
                Data.Builder builder = new Data.Builder();
                builder.FlutterError.put("vc", Boolean.TRUE);
                Data data2 = new Data((Map<String, ?>) builder.FlutterError);
                Data.IsEnabledMessage(data2);
                return ListenableWorker.Result.IsEnabledMessageCompanion(data2);
            }
            return ListenableWorker.Result.FlutterError();
        } catch (Exception unused) {
            return ListenableWorker.Result.FlutterError();
        }
    }

    private static l a(String str, long j, String str2) {
        int i;
        l lVar = new l();
        lVar.a(m.a());
        lVar.a(str);
        lVar.a(Long.valueOf(j));
        lVar.c(Long.valueOf(m.b()));
        if (!str2.equals("RINGING")) {
            i = str2.equals("OFFHOOK") ? 2 : 1;
            return lVar;
        }
        lVar.a(Integer.valueOf(i));
        return lVar;
    }

    public x(Data data, br.com.topaz.o.p pVar, br.com.topaz.o.h0 h0Var) {
        this.a = data;
        this.b = pVar;
        this.c = h0Var;
    }
}
