package br.com.topaz.heartbeat.sensors;

import android.content.Context;
import android.hardware.SensorManager;
import android.os.Process;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static int FlutterError = 0;
    public static int IsEnabledMessage = 0;
    private static HashMap<Integer, List<b>> c = null;
    private static SensorManager d = null;
    private static a e = null;
    private static br.com.topaz.s0.b f = null;
    private static boolean g = false;
    private g0 a;
    private HashMap<Integer, Boolean> b = new HashMap<>();

    public static int IsEnabledMessageCompanion() {
        int i = FlutterError;
        int i2 = i % 6315453;
        FlutterError = i + 1;
        if (i2 != 0) {
            return IsEnabledMessage;
        }
        int iMyTid = Process.myTid();
        IsEnabledMessage = iMyTid;
        return iMyTid;
    }

    void e() {
        synchronized (this) {
            br.com.topaz.s0.b bVar = f;
            if (bVar != null) {
                try {
                    d.unregisterListener(bVar);
                } catch (Exception e2) {
                    new OFDException(this.a).b(e2, "035");
                }
            }
        }
    }

    void d() {
        synchronized (this) {
            g = false;
            e();
            c.clear();
            this.b.clear();
        }
    }

    void c() {
        synchronized (this) {
            if (g) {
                d();
            }
            g = true;
        }
    }

    public HashMap<Integer, Boolean> b() {
        HashMap<Integer, Boolean> map;
        synchronized (this) {
            map = this.b;
        }
        return map;
    }

    public void a(b bVar, int i) {
        synchronized (this) {
            if (g) {
                if (!c.containsKey(Integer.valueOf(i))) {
                    c.put(Integer.valueOf(i), new ArrayList());
                }
                c.get(Integer.valueOf(i)).add(bVar);
            }
        }
    }

    void a(int i, int i2, int i3, int i4) {
        synchronized (this) {
            try {
                br.com.topaz.s0.b bVar = f;
                if (bVar == null) {
                    f = new br.com.topaz.s0.b(d.a(this.a.l(), this, i2));
                } else {
                    bVar.a(i2);
                }
                SensorManager sensorManager = d;
                this.b.put(Integer.valueOf(i), Boolean.valueOf(sensorManager.registerListener(f, sensorManager.getDefaultSensor(i), i3, i4)));
            } catch (Exception e2) {
                new OFDException(this.a).b(e2, "034");
            }
        }
    }

    public HashMap<Integer, List<b>> a() {
        HashMap<Integer, List<b>> map;
        synchronized (this) {
            map = c;
        }
        return map;
    }

    public static a a(Context context) {
        a aVar;
        synchronized (a.class) {
            if (e == null) {
                e = new a(context);
            }
            aVar = e;
        }
        return aVar;
    }

    private a(Context context) {
        c = new HashMap<>();
        d = (SensorManager) context.getSystemService("sensor");
        this.a = q.a(context);
    }
}
