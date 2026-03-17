package br.com.topaz.heartbeat.sensors;

import android.hardware.SensorEvent;
import br.com.topaz.heartbeat.sensors.g;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private static d e;
    private a a;
    private Timestamp b;
    private List<g.a> c;
    private HashMap<Integer, Long> d = new HashMap<>();

    public void a(SensorEvent sensorEvent) {
        if (!a()) {
            this.a.e();
            return;
        }
        if (b(sensorEvent)) {
            this.d.put(Integer.valueOf(sensorEvent.sensor.getType()), Long.valueOf(System.currentTimeMillis()));
            b bVar = new b();
            bVar.a = sensorEvent.timestamp;
            if (sensorEvent.values != null) {
                for (int i = 0; i < sensorEvent.values.length; i++) {
                    bVar.b.put(String.valueOf(i), Float.valueOf(sensorEvent.values[i]));
                }
            }
            this.a.a(bVar, sensorEvent.sensor.getType());
        }
    }

    public void a(int i) {
        synchronized (this) {
            this.b = new Timestamp(System.currentTimeMillis() + ((long) (i * 1000)));
        }
    }

    private boolean b(SensorEvent sensorEvent) {
        int iB = 0;
        if (this.c == null) {
            return false;
        }
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        for (g.a aVar : this.c) {
            if (aVar.a() == sensorEvent.sensor.getType()) {
                iB = aVar.b();
            }
        }
        return timestamp.after(new Timestamp((this.d.get(Integer.valueOf(sensorEvent.sensor.getType())) == null ? 0L : this.d.get(Integer.valueOf(sensorEvent.sensor.getType())).longValue()) + ((long) (iB / 1000))));
    }

    private boolean a() {
        return new Timestamp(System.currentTimeMillis()).before(this.b);
    }

    public static d a(br.com.topaz.o.g gVar, a aVar, int i) {
        if (e == null) {
            e = new d(gVar, aVar, i);
        }
        return e;
    }

    protected d(br.com.topaz.o.g gVar, a aVar, int i) {
        this.a = aVar;
        this.b = new Timestamp(System.currentTimeMillis() + ((long) (i * 1000)));
        this.c = gVar.e0().b();
    }
}
