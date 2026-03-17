package androidx.core.location;

import android.location.LocationManager;
import androidx.core.location.LocationManagerCompat;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class LocationManagerCompat$$ExternalSyntheticLambda2 implements Callable {
    public final /* synthetic */ LocationManagerCompat.GpsStatusTransport ColorUtils;
    public final /* synthetic */ LocationManager ColorUtilsCompanion;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return Boolean.valueOf(this.ColorUtilsCompanion.addGpsStatusListener(this.ColorUtils));
    }
}
