package androidx.core.location;

import android.location.GnssMeasurementsEvent;
import android.location.GnssMeasurementsEvent$Callback;
import android.location.GnssStatus;
import android.location.GnssStatus$Callback;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.LocationRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.collection.SimpleArrayMap;
import androidx.core.location.GnssStatusCompat;
import androidx.core.os.ExecutorCompat;
import androidx.core.util.Consumer;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public final class LocationManagerCompat {
    static final WeakHashMap<LocationListenerKey, WeakReference<LocationListenerTransport>> IsEnabledMessage = new WeakHashMap<>();

    public static boolean IsEnabledMessageCompanion(LocationManager locationManager) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Api28Impl.ColorUtilsCompanion(locationManager);
        }
        return locationManager.isProviderEnabled("network") || locationManager.isProviderEnabled("gps");
    }

    public static void FlutterError(LocationManager locationManager, String str, LocationRequestCompat locationRequestCompat, LocationListenerCompat locationListenerCompat, Looper looper) {
        if (Build.VERSION.SDK_INT >= 31) {
            Api31Impl.iy_(locationManager, str, locationRequestCompat.iB_(), ExecutorCompat.ColorUtils(new Handler(looper)), locationListenerCompat);
        } else {
            if (Api19Impl.ColorUtils(locationManager, str, locationRequestCompat, locationListenerCompat, looper)) {
                return;
            }
            locationManager.requestLocationUpdates(str, locationRequestCompat.ColorUtils(), locationRequestCompat.IsEnabledMessageCompanion(), locationListenerCompat, looper);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class GnssListenersHolder {
        static final SimpleArrayMap<Object, Object> FlutterError = new SimpleArrayMap<>();
        static final SimpleArrayMap<GnssMeasurementsEvent$Callback, GnssMeasurementsEvent$Callback> ColorUtils = new SimpleArrayMap<>();

        private GnssListenersHolder() {
        }
    }

    private LocationManagerCompat() {
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class LocationListenerKey {
        final LocationListenerCompat ColorUtilsCompanion;
        final String IsEnabledMessageCompanion;

        public boolean equals(Object obj) {
            if (!(obj instanceof LocationListenerKey)) {
                return false;
            }
            LocationListenerKey locationListenerKey = (LocationListenerKey) obj;
            return this.IsEnabledMessageCompanion.equals(locationListenerKey.IsEnabledMessageCompanion) && this.ColorUtilsCompanion.equals(locationListenerKey.ColorUtilsCompanion);
        }

        public int hashCode() {
            return ObjectsCompat.IsEnabledMessage(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class LocationListenerTransport implements LocationListener {
        volatile LocationListenerKey ColorUtilsCompanion;
        final Executor IsEnabledMessageCompanion;

        @Override // android.location.LocationListener
        public void onLocationChanged(final Location location) {
            if (this.ColorUtilsCompanion == null) {
                return;
            }
            this.IsEnabledMessageCompanion.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    this.IsEnabledMessage.FlutterError(location);
                }
            });
        }

        /* synthetic */ void FlutterError(Location location) {
            LocationListenerKey locationListenerKey = this.ColorUtilsCompanion;
            if (locationListenerKey == null) {
                return;
            }
            locationListenerKey.ColorUtilsCompanion.onLocationChanged(location);
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(final List<Location> list) {
            if (this.ColorUtilsCompanion == null) {
                return;
            }
            this.IsEnabledMessageCompanion.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.ColorUtilsCompanion.IsEnabledMessageCompanion(list);
                }
            });
        }

        /* synthetic */ void IsEnabledMessageCompanion(List list) {
            LocationListenerKey locationListenerKey = this.ColorUtilsCompanion;
            if (locationListenerKey == null) {
                return;
            }
            locationListenerKey.ColorUtilsCompanion.onLocationChanged((List<Location>) list);
        }

        @Override // android.location.LocationListener
        public void onFlushComplete(final int i) {
            if (this.ColorUtilsCompanion == null) {
                return;
            }
            this.IsEnabledMessageCompanion.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.FlutterError.IsEnabledMessageCompanion(i);
                }
            });
        }

        /* synthetic */ void IsEnabledMessageCompanion(int i) {
            LocationListenerKey locationListenerKey = this.ColorUtilsCompanion;
            if (locationListenerKey == null) {
                return;
            }
            locationListenerKey.ColorUtilsCompanion.onFlushComplete(i);
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(final String str, final int i, final Bundle bundle) {
            if (this.ColorUtilsCompanion == null) {
                return;
            }
            this.IsEnabledMessageCompanion.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.ColorUtilsCompanion.IsEnabledMessage(str, i, bundle);
                }
            });
        }

        /* synthetic */ void IsEnabledMessage(String str, int i, Bundle bundle) {
            LocationListenerKey locationListenerKey = this.ColorUtilsCompanion;
            if (locationListenerKey == null) {
                return;
            }
            locationListenerKey.ColorUtilsCompanion.onStatusChanged(str, i, bundle);
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(final String str) {
            if (this.ColorUtilsCompanion == null) {
                return;
            }
            this.IsEnabledMessageCompanion.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.ColorUtilsCompanion.IsEnabledMessageCompanion(str);
                }
            });
        }

        /* synthetic */ void IsEnabledMessageCompanion(String str) {
            LocationListenerKey locationListenerKey = this.ColorUtilsCompanion;
            if (locationListenerKey == null) {
                return;
            }
            locationListenerKey.ColorUtilsCompanion.onProviderEnabled(str);
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(final String str) {
            if (this.ColorUtilsCompanion == null) {
                return;
            }
            this.IsEnabledMessageCompanion.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat$LocationListenerTransport$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.FlutterError.IsEnabledMessage(str);
                }
            });
        }

        /* synthetic */ void IsEnabledMessage(String str) {
            LocationListenerKey locationListenerKey = this.ColorUtilsCompanion;
            if (locationListenerKey == null) {
                return;
            }
            locationListenerKey.ColorUtilsCompanion.onProviderDisabled(str);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class GnssMeasurementsTransport extends GnssMeasurementsEvent$Callback {
        final GnssMeasurementsEvent$Callback ColorUtils;
        volatile Executor IsEnabledMessage;

        public void onGnssMeasurementsReceived(final GnssMeasurementsEvent gnssMeasurementsEvent) {
            final Executor executor = this.IsEnabledMessage;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.IsEnabledMessage.iz_(executor, gnssMeasurementsEvent);
                }
            });
        }

        /* synthetic */ void iz_(Executor executor, GnssMeasurementsEvent gnssMeasurementsEvent) {
            if (this.IsEnabledMessage != executor) {
                return;
            }
            this.ColorUtils.onGnssMeasurementsReceived(gnssMeasurementsEvent);
        }

        public void onStatusChanged(final int i) {
            final Executor executor = this.IsEnabledMessage;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.FlutterError.ColorUtils(executor, i);
                }
            });
        }

        /* synthetic */ void ColorUtils(Executor executor, int i) {
            if (this.IsEnabledMessage != executor) {
                return;
            }
            this.ColorUtils.onStatusChanged(i);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class GnssStatusTransport extends GnssStatus$Callback {
        final GnssStatusCompat.Callback ColorUtils;

        public void onStarted() {
            this.ColorUtils.IsEnabledMessage();
        }

        public void onStopped() {
            this.ColorUtils.FlutterError();
        }

        public void onFirstFix(int i) {
            this.ColorUtils.IsEnabledMessage(i);
        }

        public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            this.ColorUtils.FlutterError(GnssStatusCompat.ix_(gnssStatus));
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class PreRGnssStatusTransport extends GnssStatus$Callback {
        volatile Executor ColorUtils;
        final GnssStatusCompat.Callback IsEnabledMessageCompanion;

        public void onStarted() {
            final Executor executor = this.ColorUtils;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.FlutterError.IsEnabledMessage(executor);
                }
            });
        }

        /* synthetic */ void IsEnabledMessage(Executor executor) {
            if (this.ColorUtils != executor) {
                return;
            }
            this.IsEnabledMessageCompanion.IsEnabledMessage();
        }

        public void onStopped() {
            final Executor executor = this.ColorUtils;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.IsEnabledMessage.FlutterError(executor);
                }
            });
        }

        /* synthetic */ void FlutterError(Executor executor) {
            if (this.ColorUtils != executor) {
                return;
            }
            this.IsEnabledMessageCompanion.FlutterError();
        }

        public void onFirstFix(final int i) {
            final Executor executor = this.ColorUtils;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.ColorUtilsCompanion.IsEnabledMessageCompanion(executor, i);
                }
            });
        }

        /* synthetic */ void IsEnabledMessageCompanion(Executor executor, int i) {
            if (this.ColorUtils != executor) {
                return;
            }
            this.IsEnabledMessageCompanion.IsEnabledMessage(i);
        }

        public void onSatelliteStatusChanged(final GnssStatus gnssStatus) {
            final Executor executor = this.ColorUtils;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.ColorUtilsCompanion.iA_(executor, gnssStatus);
                }
            });
        }

        /* synthetic */ void iA_(Executor executor, GnssStatus gnssStatus) {
            if (this.ColorUtils != executor) {
                return;
            }
            this.IsEnabledMessageCompanion.FlutterError(GnssStatusCompat.ix_(gnssStatus));
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class GpsStatusTransport implements GpsStatus.Listener {
        final GnssStatusCompat.Callback ColorUtilsCompanion;
        volatile Executor IsEnabledMessage;
        private final LocationManager IsEnabledMessageCompanion;

        /* synthetic */ void IsEnabledMessage(Executor executor) {
            if (this.IsEnabledMessage != executor) {
                return;
            }
            this.ColorUtilsCompanion.IsEnabledMessage();
        }

        /* synthetic */ void IsEnabledMessageCompanion(Executor executor) {
            if (this.IsEnabledMessage != executor) {
                return;
            }
            this.ColorUtilsCompanion.FlutterError();
        }

        /* synthetic */ void ColorUtilsCompanion(Executor executor, int i) {
            if (this.IsEnabledMessage != executor) {
                return;
            }
            this.ColorUtilsCompanion.IsEnabledMessage(i);
        }

        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int i) {
            GpsStatus gpsStatus;
            final Executor executor = this.IsEnabledMessage;
            if (executor == null) {
                return;
            }
            if (i == 1) {
                executor.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat$GpsStatusTransport$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.IsEnabledMessageCompanion.IsEnabledMessage(executor);
                    }
                });
                return;
            }
            if (i == 2) {
                executor.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat$GpsStatusTransport$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(executor);
                    }
                });
                return;
            }
            if (i != 3) {
                if (i != 4 || (gpsStatus = this.IsEnabledMessageCompanion.getGpsStatus(null)) == null) {
                    return;
                }
                final GnssStatusCompat gnssStatusCompatColorUtilsCompanion = GnssStatusCompat.ColorUtilsCompanion(gpsStatus);
                executor.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat$GpsStatusTransport$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(executor, gnssStatusCompatColorUtilsCompanion);
                    }
                });
                return;
            }
            GpsStatus gpsStatus2 = this.IsEnabledMessageCompanion.getGpsStatus(null);
            if (gpsStatus2 != null) {
                final int timeToFirstFix = gpsStatus2.getTimeToFirstFix();
                executor.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat$GpsStatusTransport$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.IsEnabledMessage.ColorUtilsCompanion(executor, timeToFirstFix);
                    }
                });
            }
        }

        /* synthetic */ void IsEnabledMessageCompanion(Executor executor, GnssStatusCompat gnssStatusCompat) {
            if (this.IsEnabledMessage != executor) {
                return;
            }
            this.ColorUtilsCompanion.FlutterError(gnssStatusCompat);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class CancellableLocationListener implements LocationListener {
        private final Handler ColorUtils;
        private final LocationManager ColorUtilsCompanion;
        Runnable FlutterError;
        private Consumer<Location> IsEnabledMessage;
        private final Executor IsEnabledMessageCompanion;
        private boolean ToggleMessage;

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i, Bundle bundle) {
        }

        public final void IsEnabledMessageCompanion() {
            synchronized (this) {
                if (this.ToggleMessage) {
                    return;
                }
                this.ToggleMessage = true;
                ColorUtilsCompanion();
            }
        }

        final /* synthetic */ void ColorUtils() {
            this.FlutterError = null;
            onLocationChanged((Location) null);
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
            onLocationChanged((Location) null);
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(final Location location) {
            synchronized (this) {
                if (this.ToggleMessage) {
                    return;
                }
                this.ToggleMessage = true;
                final Consumer<Location> consumer = this.IsEnabledMessage;
                this.IsEnabledMessageCompanion.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat$CancellableLocationListener$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        consumer.accept(location);
                    }
                });
                ColorUtilsCompanion();
            }
        }

        private void ColorUtilsCompanion() {
            this.IsEnabledMessage = null;
            this.ColorUtilsCompanion.removeUpdates(this);
            Runnable runnable = this.FlutterError;
            if (runnable != null) {
                this.ColorUtils.removeCallbacks(runnable);
                this.FlutterError = null;
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class InlineHandlerExecutor implements Executor {
        private final Handler IsEnabledMessageCompanion;

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            if (Looper.myLooper() == this.IsEnabledMessageCompanion.getLooper()) {
                runnable.run();
            } else {
                if (this.IsEnabledMessageCompanion.post((Runnable) Preconditions.IsEnabledMessage(runnable))) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(this.IsEnabledMessageCompanion);
                sb.append(" is shutting down");
                throw new RejectedExecutionException(sb.toString());
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api31Impl {
        private Api31Impl() {
        }

        static void iy_(LocationManager locationManager, String str, LocationRequest locationRequest, Executor executor, LocationListener locationListener) {
            locationManager.requestLocationUpdates(str, locationRequest, executor, locationListener);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api30Impl {
        private Api30Impl() {
        }
    }

    static class Api28Impl {
        private Api28Impl() {
        }

        static boolean ColorUtilsCompanion(LocationManager locationManager) {
            return locationManager.isLocationEnabled();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api19Impl {
        private static Class<?> ColorUtils;
        private static Method IsEnabledMessageCompanion;

        private Api19Impl() {
        }

        static boolean ColorUtils(LocationManager locationManager, String str, LocationRequestCompat locationRequestCompat, LocationListenerCompat locationListenerCompat, Looper looper) {
            try {
                if (ColorUtils == null) {
                    ColorUtils = Class.forName("android.location.LocationRequest");
                }
                if (IsEnabledMessageCompanion == null) {
                    Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", ColorUtils, LocationListener.class, Looper.class);
                    IsEnabledMessageCompanion = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                LocationRequest locationRequestIC_ = locationRequestCompat.iC_(str);
                if (locationRequestIC_ != null) {
                    IsEnabledMessageCompanion.invoke(locationManager, locationRequestIC_, locationListenerCompat, looper);
                    return true;
                }
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
            }
            return false;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api24Impl {
        private Api24Impl() {
        }
    }
}
