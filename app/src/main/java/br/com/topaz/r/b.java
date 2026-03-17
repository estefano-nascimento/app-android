package br.com.topaz.r;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import androidx.core.location.LocationManagerCompat;
import br.com.topaz.f1.i;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o.h0;
import br.com.topaz.o.p;
import br.com.topaz.o.q;
import br.com.topaz.r.a;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class b implements br.com.topaz.r.a {
    private final PreferenceStorage a;
    private final Context b;
    private final LocationManager c;
    private final g0 d;
    private final br.com.topaz.n.b e;
    private final OFDException f;
    private final boolean g;
    private LocationListener h;
    private Location i = null;

    @Override // br.com.topaz.r.a
    public String i() {
        return a(3);
    }

    @Override // br.com.topaz.r.a
    public void h() {
        a(new a());
    }

    @Override // br.com.topaz.r.a
    public String g() {
        try {
            Location locationK = k();
            if (locationK == null) {
                byte[] bArrM = this.d.m();
                return bArrM != null ? this.e.a(bArrM) : "";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.i.getProvider());
            sb.append(":[");
            sb.append(locationK.getLatitude());
            sb.append(",");
            sb.append(locationK.getLongitude());
            sb.append(",");
            sb.append(this.i.getAccuracy());
            sb.append(",");
            sb.append(this.i.getTime());
            sb.append("]");
            String string = sb.toString();
            this.d.g(this.e.a(string));
            return string;
        } catch (Exception e) {
            this.f.b(e, "123");
            return "";
        }
    }

    @Override // br.com.topaz.r.a
    public Boolean f() {
        boolean zB = false;
        try {
            Location locationK = k();
            if (locationK != null) {
                zB = Build.VERSION.SDK_INT >= 31 ? locationK.isMock() : locationK.isFromMockProvider();
                this.a.b(zB);
            } else {
                zB = this.a.B();
            }
        } catch (Exception e) {
            this.f.b(e, "262");
        }
        return Boolean.valueOf(zB);
    }

    @Override // br.com.topaz.r.a
    public String e() {
        return a(2);
    }

    @Override // br.com.topaz.r.a
    public void d() {
        LocationListener locationListener;
        if (this.g) {
            try {
                LocationManager locationManager = this.c;
                if (locationManager == null || (locationListener = this.h) == null) {
                    return;
                }
                locationManager.removeUpdates(locationListener);
            } catch (Exception e) {
                this.f.b(e, "006");
            }
        }
    }

    @Override // br.com.topaz.r.a
    public boolean c() {
        return LocationManagerCompat.IsEnabledMessageCompanion(this.c);
    }

    @Override // br.com.topaz.r.a
    public String b() {
        return a(1);
    }

    @Override // br.com.topaz.r.a
    public void a(a.InterfaceC0129a interfaceC0129a) {
        try {
            if (!j() || !this.g) {
                interfaceC0129a.a();
                return;
            }
            C0130b c0130b = new C0130b(interfaceC0129a);
            this.h = c0130b;
            this.c.requestSingleUpdate("gps", c0130b, (Looper) null);
        } catch (SecurityException e) {
            this.f.b(e, "006");
        }
    }

    @Override // br.com.topaz.r.a
    public String a() {
        return a(4);
    }

    /* JADX INFO: renamed from: br.com.topaz.r.b$b, reason: collision with other inner class name */
    class C0130b implements LocationListener {
        final /* synthetic */ a.InterfaceC0129a a;

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            this.a.a();
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            this.a.a();
        }

        C0130b(a.InterfaceC0129a interfaceC0129a) {
            this.a = interfaceC0129a;
        }
    }

    private Location k() {
        try {
            if (j()) {
                this.i = this.c.getLastKnownLocation("gps");
            }
        } catch (SecurityException e) {
            this.f.b(e, "006");
        }
        return this.i;
    }

    private boolean j() {
        return this.b.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    class a implements a.InterfaceC0129a {
        @Override // br.com.topaz.r.a.InterfaceC0129a
        public void a() {
        }

        a() {
        }
    }

    private String a(int i) {
        Matcher matcher = Pattern.compile(".*\\[(.*),(.*),(.*),(.*)]").matcher(g());
        return matcher.find() ? matcher.group(i) : "";
    }

    public b(Context context) {
        this.b = context;
        LocationManager locationManager = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        this.c = locationManager;
        this.g = locationManager.isProviderEnabled("gps");
        MidCryptImpl midCryptImpl = new MidCryptImpl();
        br.com.topaz.i1.b bVarA = br.com.topaz.i1.c.a(context);
        i iVar = new i();
        this.e = new br.com.topaz.n.b(midCryptImpl, bVarA);
        p pVarA = q.a(context);
        this.d = pVarA;
        OFDException oFDException = new OFDException(pVarA);
        this.f = oFDException;
        this.a = new h0(context, midCryptImpl, bVarA, iVar, oFDException);
    }
}
