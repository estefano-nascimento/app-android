package androidx.core.location;

import android.location.GpsSatellite;
import android.location.GpsStatus;
import androidx.core.util.Preconditions;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
class GpsStatusWrapper extends GnssStatusCompat {
    private Iterator<GpsSatellite> ColorUtils;
    private final GpsStatus ColorUtilsCompanion;
    private GpsSatellite FlutterError;
    private int IsEnabledMessage;
    private int IsEnabledMessageCompanion;

    GpsStatusWrapper(GpsStatus gpsStatus) {
        GpsStatus gpsStatus2 = (GpsStatus) Preconditions.IsEnabledMessage(gpsStatus);
        this.ColorUtilsCompanion = gpsStatus2;
        this.IsEnabledMessage = -1;
        this.ColorUtils = gpsStatus2.getSatellites().iterator();
        this.IsEnabledMessageCompanion = -1;
        this.FlutterError = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GpsStatusWrapper) {
            return this.ColorUtilsCompanion.equals(((GpsStatusWrapper) obj).ColorUtilsCompanion);
        }
        return false;
    }

    public int hashCode() {
        return this.ColorUtilsCompanion.hashCode();
    }
}
