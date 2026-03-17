package br.com.topaz.t0;

import android.hardware.SensorEvent;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.sql.Timestamp;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private f a;
    private c b;
    private b c;
    private br.com.topaz.u0.a d;
    private long e;

    public void a(SensorEvent sensorEvent) {
        if (!a()) {
            this.b.a(FirebaseAnalytics.Event.LOGIN);
            return;
        }
        if (sensorEvent.sensor.getType() == 10) {
            int i = 0;
            while (true) {
                float[] fArr = sensorEvent.values;
                if (i >= fArr.length) {
                    break;
                }
                if (a(fArr[0]) && a(sensorEvent.values[1]) && a(sensorEvent.values[2])) {
                    this.c.d();
                }
                i++;
            }
        }
        this.c.a(sensorEvent);
        this.d.b(this.c);
    }

    private boolean a(float f) {
        double d = f;
        return d < (-this.a.d()) || d > this.a.d();
    }

    private boolean a() {
        return new Timestamp(System.currentTimeMillis()).before(new Timestamp(this.e));
    }

    public e(br.com.topaz.o.g gVar, c cVar, b bVar, br.com.topaz.u0.a aVar) {
        this.a = gVar.d0();
        this.b = cVar;
        this.c = bVar;
        this.d = aVar;
        bVar.a(System.currentTimeMillis());
        this.e = bVar.c() + ((long) this.a.c());
    }
}
