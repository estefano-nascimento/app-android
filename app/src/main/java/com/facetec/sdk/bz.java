package com.facetec.sdk;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.ExpandableListView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Timer;

/* JADX INFO: loaded from: classes4.dex */
class bz implements SensorEventListener {
    private static /* synthetic */ boolean h = true;
    private Timer b;
    private Context c;
    private Timer d;
    private WeakReference<d> a = new WeakReference<>(null);
    private WeakReference<cn> i = new WeakReference<>(null);
    private boolean f = false;
    private boolean j = false;
    private int g = 0;
    private Sensor e = d().getDefaultSensor(5);

    @FunctionalInterface
    interface d {
        void onDarkLightDetected();
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    static bz a(Context context) {
        if (context == null) {
            return null;
        }
        return new bz(context);
    }

    private SensorManager d() {
        return (SensorManager) this.c.getSystemService("sensor");
    }

    private bz(Context context) {
        this.c = context.getApplicationContext();
    }

    final void d(d dVar, cn cnVar) {
        synchronized (this) {
            this.a = new WeakReference<>(dVar);
            this.i = new WeakReference<>(cnVar);
            if (this.e != null) {
                new Handler().postDelayed(new Runnable() { // from class: com.facetec.sdk.bz$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.c(this);
                    }
                }, 50L);
                this.j = true;
            }
            dg dgVar = new dg(new Runnable() { // from class: com.facetec.sdk.bz$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f$0.j();
                }
            });
            Timer timer = new Timer();
            this.b = timer;
            try {
                timer.scheduleAtFixedRate(dgVar, 500L, 1000L);
            } catch (IllegalStateException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(bz bzVar) {
        d().registerListener(bzVar, this.e, 0);
    }

    private void a() {
        synchronized (this) {
            if (this.d == null) {
                Timer timer = new Timer();
                this.d = timer;
                try {
                    timer.schedule(new dg(new Runnable() { // from class: com.facetec.sdk.bz$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.e();
                        }
                    }), 200L);
                } catch (IllegalStateException unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        d dVar = this.a.get();
        if (dVar != null) {
            dVar.onDarkLightDetected();
            c();
        }
    }

    private void b() {
        Timer timer = this.d;
        if (timer != null) {
            timer.cancel();
            this.d = null;
        }
    }

    final void c() {
        this.f = true;
        final Sensor sensor = this.e;
        if (sensor != null) {
            this.e = null;
            dk.e(new Runnable() { // from class: com.facetec.sdk.bz$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.e(sensor);
                }
            });
        }
        b();
        Timer timer = this.b;
        if (timer != null) {
            timer.cancel();
            this.b = null;
        }
        this.a.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(Sensor sensor) {
        d().unregisterListener(this, sensor);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (this.f) {
            return;
        }
        this.g = 0;
        if (sensorEvent.values[0] < 3.0f) {
            a();
        } else {
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j() throws Throwable {
        Object objJ$56fe9f7;
        this.g++;
        cn cnVar = this.i.get();
        if (cnVar != null) {
            if ((!this.j || this.g > 1) && (objJ$56fe9f7 = cnVar.j$56fe9f7()) != null) {
                Object objD = al.d(-1677945636);
                float f = 0.0f;
                if (objD == null) {
                    objD = al.c((char) (5485 - ExpandableListView.getPackedPositionChild(0L)), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), ExpandableListView.getPackedPositionType(0L) + 24, 1007939108, false, com.appsamurai.storyly.util.ui.blur.c.c, null);
                }
                byte[] bArr = (byte[]) ((Field) objD).get(objJ$56fe9f7);
                Object objD2 = al.d(-1679792678);
                if (objD2 == null) {
                    objD2 = al.c((char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 5487), Drawable.resolveOpacity(0, 0), 24 - TextUtils.getOffsetBefore("", 0), 1007623970, false, "a", null);
                }
                int i = ((Field) objD2).getInt(objJ$56fe9f7);
                Object objD3 = al.d(-1676098594);
                if (objD3 == null) {
                    objD3 = al.c((char) (5485 - ((byte) KeyEvent.getModifierMetaStateMask())), Color.green(0), 23 - TextUtils.lastIndexOf("", '0'), 1006090534, false, "e", null);
                }
                int i2 = ((Field) objD3).getInt(objJ$56fe9f7);
                if (!h && Looper.myLooper() == Looper.getMainLooper()) {
                    throw new AssertionError();
                }
                int i3 = i * i2;
                int i4 = i3 / 4;
                int i5 = 0;
                for (int i6 = 1; i6 <= i3; i6 += 4) {
                    i5 += bArr[i6 - 1] & 255;
                    if (i6 % 8421504 == 0) {
                        f += i5 / i4;
                        i5 = 0;
                    }
                }
                if (((int) (f + (i5 / i4))) < 75.0f) {
                    a();
                } else {
                    b();
                }
            }
        }
    }
}
