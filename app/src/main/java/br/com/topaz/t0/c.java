package br.com.topaz.t0;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static c f;
    private SensorManager a;
    private g0 b;
    private HashMap<String, SensorEventListener> c = new HashMap<>();
    private HandlerThread d;
    private Handler e;

    public boolean a(String str, SensorEventListener sensorEventListener, int i, int i2, int i3) {
        if (!this.d.isAlive()) {
            a();
        }
        if (this.c.containsKey(str)) {
            return a(this.c.get(str), i, i2, i3);
        }
        this.c.put(str, sensorEventListener);
        return a(sensorEventListener, i, i2, i3);
    }

    public void a(String str) {
        if (!this.c.containsKey(str) || this.c.get(str) == null) {
            return;
        }
        try {
            this.a.unregisterListener(this.c.get(str));
            if (this.d.isAlive()) {
                this.d.quitSafely();
            }
            this.c.remove(str);
        } catch (Exception e) {
            new OFDException(this.b).b(e, "099");
        }
    }

    private boolean a(SensorEventListener sensorEventListener, int i, int i2, int i3) {
        SensorManager sensorManager = this.a;
        return sensorManager.registerListener(sensorEventListener, sensorManager.getDefaultSensor(i), i2, i3, this.e);
    }

    private void a() {
        HandlerThread handlerThread = new HandlerThread("sensorThread");
        this.d = handlerThread;
        handlerThread.start();
        this.e = new Handler(this.d.getLooper());
    }

    public static c a(Context context, g0 g0Var) {
        c cVar;
        synchronized (c.class) {
            if (f == null) {
                f = new c(context, g0Var);
            }
            cVar = f;
        }
        return cVar;
    }

    private c(Context context, g0 g0Var) {
        this.a = (SensorManager) context.getSystemService("sensor");
        this.b = g0Var;
        a();
    }
}
