package androidx.core.location;

import android.location.GnssStatus;
import android.location.GpsStatus;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
public abstract class GnssStatusCompat {

    public static abstract class Callback {
        public void FlutterError() {
        }

        public void FlutterError(GnssStatusCompat gnssStatusCompat) {
        }

        public void IsEnabledMessage() {
        }

        public void IsEnabledMessage(int i) {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ConstellationType {
    }

    public static GnssStatusCompat ix_(GnssStatus gnssStatus) {
        return new GnssStatusWrapper(gnssStatus);
    }

    public static GnssStatusCompat ColorUtilsCompanion(GpsStatus gpsStatus) {
        return new GpsStatusWrapper(gpsStatus);
    }

    GnssStatusCompat() {
    }
}
