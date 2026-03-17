package br.com.topaz.r;

import android.content.Context;
import android.location.GnssStatus;
import android.location.GnssStatus$Callback;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import br.com.topaz.r.d;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class e extends GnssStatus$Callback implements d, LocationListener {
    private final LocationManager a;
    private final Set<d.a> b = new HashSet();
    private a c;

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
    }

    public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
        super.onSatelliteStatusChanged(gnssStatus);
        c cVar = new c();
        cVar.a(gnssStatus.getSatelliteCount());
        cVar.a(System.currentTimeMillis());
        boolean[] zArr = new boolean[gnssStatus.getSatelliteCount()];
        for (int i = 0; i != gnssStatus.getSatelliteCount(); i++) {
            zArr[i] = gnssStatus.hasEphemerisData(i);
        }
        cVar.a(zArr);
        boolean[] zArr2 = new boolean[gnssStatus.getSatelliteCount()];
        for (int i2 = 0; i2 != gnssStatus.getSatelliteCount(); i2++) {
            zArr2[i2] = gnssStatus.usedInFix(i2);
        }
        cVar.b(zArr2);
        Iterator<d.a> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().a(cVar);
        }
    }

    @Override // br.com.topaz.r.d
    public void b(d.a aVar) {
        try {
            this.b.remove(aVar);
            if (this.b.isEmpty()) {
                this.a.unregisterGnssStatusCallback(this);
                this.a.removeUpdates(this);
                this.c.a().getLooper().quit();
                this.c.join();
            }
        } catch (InterruptedException unused) {
            this.c.interrupt();
        } catch (Exception unused2) {
        }
    }

    public static class a extends Thread {
        private Handler a;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null) {
                this.a = new Handler(looperMyLooper);
                super.run();
                Looper.loop();
            }
        }

        public Handler a() {
            return this.a;
        }

        public a(Runnable runnable) {
            super(runnable);
        }
    }

    @Override // br.com.topaz.r.d
    public boolean a(d.a aVar) {
        try {
            if (this.b.isEmpty()) {
                a aVar2 = new a(new Runnable() { // from class: br.com.topaz.r.e$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a();
                    }
                });
                this.c = aVar2;
                aVar2.start();
            }
            this.b.add(aVar);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a() {
        this.a.registerGnssStatusCallback(this);
        this.a.requestLocationUpdates("gps", 0L, 0.0f, this);
    }

    public e(Context context) {
        this.a = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
    }
}
