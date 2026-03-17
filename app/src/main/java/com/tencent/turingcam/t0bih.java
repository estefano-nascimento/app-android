package com.tencent.turingcam;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import com.dynatrace.android.agent.Global;

/* JADX INFO: loaded from: classes10.dex */
public class t0bih implements LocationListener {
    public static final Ww1Z6<t0bih> c = new spXPg();
    public final ShGzN[] a = new ShGzN[3];
    public volatile int b = 0;

    public static class ShGzN {
        public long a;
        public String b;
    }

    public class spXPg extends Ww1Z6<t0bih> {
        @Override // com.tencent.turingcam.Ww1Z6
        public t0bih a() {
            return new t0bih();
        }
    }

    public String a() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.a) {
            int length = this.b;
            do {
                ShGzN shGzN = this.a[this.b];
                if (shGzN == null) {
                    break;
                }
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(shGzN.a);
                sb.append(Global.COLON);
                sb.append(shGzN.b);
                length = (length + 1) % this.a.length;
            } while (length != this.b);
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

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
        if (location != null && location.isFromMockProvider()) {
            synchronized (this.a) {
                ShGzN shGzN = this.a[this.b];
                if (shGzN == null) {
                    shGzN = new ShGzN();
                    this.a[this.b] = shGzN;
                }
                this.b = (this.b + 1) % this.a.length;
                shGzN.a = System.currentTimeMillis();
                shGzN.b = location.getProvider();
            }
        }
    }
}
