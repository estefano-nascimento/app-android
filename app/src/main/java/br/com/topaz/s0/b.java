package br.com.topaz.s0;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import br.com.topaz.heartbeat.sensors.d;

/* JADX INFO: loaded from: classes2.dex */
public class b implements SensorEventListener {
    private d a;

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        try {
            this.a.a(sensorEvent);
        } catch (Error | Exception unused) {
        }
    }

    public void a(int i) {
        try {
            this.a.a(i);
        } catch (Error | Exception unused) {
        }
    }

    public b(d dVar) {
        this.a = dVar;
    }
}
