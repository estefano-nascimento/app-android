package br.com.topaz.c0;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import br.com.topaz.heartbeat.utils.OFDException;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private Context a;
    private e b;
    private OFDException c;
    private LocationManager d;
    private LocationListener e;
    private f f = new f();
    private c g;
    private AtomicBoolean h;
    private HandlerThread i;
    private HandlerThread j;
    private boolean k;

    public interface c {
        void a();

        void a(f fVar);
    }

    public void d() {
        if (this.h.compareAndSet(true, false)) {
            this.d.removeUpdates(this.e);
            this.i.quit();
            this.j.quit();
            this.g.a(this.f);
        }
    }

    public void c() {
        try {
            if (!this.b.e() || !a() || !this.k) {
                this.g.a();
                return;
            }
            HandlerThread handlerThread = new HandlerThread("gt");
            this.i = handlerThread;
            handlerThread.start();
            this.e = new a();
            b();
            this.f.a(SystemClock.elapsedRealtime());
            this.d.requestLocationUpdates("gps", this.b.b(), 0.0f, this.e, this.i.getLooper());
        } catch (SecurityException e) {
            this.c.b(e, "094");
        }
    }

    public void a(c cVar) {
        this.g = cVar;
    }

    private void b() {
        HandlerThread handlerThread = new HandlerThread(TtmlNode.TAG_TT);
        this.j = handlerThread;
        handlerThread.start();
        new Handler(this.j.getLooper()).postDelayed(new b(), this.b.c());
    }

    class a implements LocationListener {
        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (d.this.f.a().size() >= d.this.b.d()) {
                d.this.d();
                return;
            }
            br.com.topaz.c0.b bVar = new br.com.topaz.c0.b();
            bVar.b(SystemClock.elapsedRealtime());
            bVar.e(location.getLatitude());
            bVar.f(location.getLongitude());
            bVar.b(location.getAltitude());
            bVar.a(location.getAccuracy());
            bVar.c(location.getBearing());
            bVar.g(location.getSpeed());
            if (Build.VERSION.SDK_INT >= 26) {
                bVar.i(location.getVerticalAccuracyMeters());
                bVar.d(location.getBearingAccuracyDegrees());
                bVar.h(location.getSpeedAccuracyMetersPerSecond());
            }
            bVar.c(location.getTime());
            bVar.a(location.getElapsedRealtimeNanos());
            d.this.f.a().add(bVar);
        }

        a() {
        }
    }

    class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            d.this.d();
            d.this.j.quitSafely();
        }

        b() {
        }
    }

    private boolean a() {
        return this.a.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    public d(Context context, e eVar, OFDException oFDException) {
        this.k = false;
        this.a = context;
        this.b = eVar;
        this.c = oFDException;
        LocationManager locationManager = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        this.d = locationManager;
        this.k = locationManager.isProviderEnabled("gps");
        this.h = new AtomicBoolean(true);
    }
}
