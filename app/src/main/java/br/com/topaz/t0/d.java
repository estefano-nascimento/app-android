package br.com.topaz.t0;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* JADX INFO: loaded from: classes2.dex */
public class d implements SensorEventListener {
    private static e a;

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        a.a(sensorEvent);
    }

    public d(br.com.topaz.o.g gVar, c cVar, br.com.topaz.u0.a aVar) {
        a = new e(gVar, cVar, new b(), aVar);
    }
}
