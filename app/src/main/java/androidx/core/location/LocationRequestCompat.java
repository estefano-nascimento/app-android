package androidx.core.location;

import android.location.LocationRequest;
import android.os.Build;
import androidx.core.util.HalfKt$$ExternalSyntheticApiModelOutline0;
import androidx.core.util.Preconditions;
import androidx.core.util.TimeUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public final class LocationRequestCompat {
    final float ColorUtils;
    final long ColorUtilsCompanion;
    final int FlutterError;
    final long IsEnabledMessage;
    final long IsEnabledMessageCompanion;
    final long ToggleMessageCompanion;
    final int WakelockPlusApi;

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Quality {
    }

    LocationRequestCompat(long j, int i, long j2, int i2, long j3, float f, long j4) {
        this.IsEnabledMessage = j;
        this.WakelockPlusApi = i;
        this.ToggleMessageCompanion = j3;
        this.IsEnabledMessageCompanion = j2;
        this.FlutterError = i2;
        this.ColorUtils = f;
        this.ColorUtilsCompanion = j4;
    }

    public final LocationRequest iB_() {
        return Api31Impl.iD_(this);
    }

    public final LocationRequest iC_(String str) {
        if (Build.VERSION.SDK_INT >= 31) {
            return iB_();
        }
        return HalfKt$$ExternalSyntheticApiModelOutline0.iX_(Api19Impl.IsEnabledMessageCompanion(this, str));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationRequestCompat)) {
            return false;
        }
        LocationRequestCompat locationRequestCompat = (LocationRequestCompat) obj;
        return this.WakelockPlusApi == locationRequestCompat.WakelockPlusApi && this.IsEnabledMessage == locationRequestCompat.IsEnabledMessage && this.ToggleMessageCompanion == locationRequestCompat.ToggleMessageCompanion && this.IsEnabledMessageCompanion == locationRequestCompat.IsEnabledMessageCompanion && this.FlutterError == locationRequestCompat.FlutterError && Float.compare(locationRequestCompat.ColorUtils, this.ColorUtils) == 0 && this.ColorUtilsCompanion == locationRequestCompat.ColorUtilsCompanion;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        if (this.IsEnabledMessage != Long.MAX_VALUE) {
            sb.append("@");
            TimeUtils.FlutterError(this.IsEnabledMessage, sb);
            int i = this.WakelockPlusApi;
            if (i == 100) {
                sb.append(" HIGH_ACCURACY");
            } else if (i == 102) {
                sb.append(" BALANCED");
            } else if (i == 104) {
                sb.append(" LOW_POWER");
            }
        } else {
            sb.append("PASSIVE");
        }
        if (this.IsEnabledMessageCompanion != Long.MAX_VALUE) {
            sb.append(", duration=");
            TimeUtils.FlutterError(this.IsEnabledMessageCompanion, sb);
        }
        if (this.FlutterError != Integer.MAX_VALUE) {
            sb.append(", maxUpdates=");
            sb.append(this.FlutterError);
        }
        long j = this.ToggleMessageCompanion;
        if (j != -1 && j < this.IsEnabledMessage) {
            sb.append(", minUpdateInterval=");
            TimeUtils.FlutterError(this.ToggleMessageCompanion, sb);
        }
        if (this.ColorUtils > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            sb.append(", minUpdateDistance=");
            sb.append(this.ColorUtils);
        }
        if (this.ColorUtilsCompanion / 2 > this.IsEnabledMessage) {
            sb.append(", maxUpdateDelay=");
            TimeUtils.FlutterError(this.ColorUtilsCompanion, sb);
        }
        sb.append(']');
        return sb.toString();
    }

    public static final class Builder {
        private float ColorUtils;
        private long ColorUtilsCompanion;
        private long FlutterError;
        private int IsEnabledMessage;
        private long IsEnabledMessageCompanion;
        private long ToggleMessageCompanion;
        private int WakelockPlusApiCompanion;

        public Builder(long j) {
            ColorUtils(j);
            this.WakelockPlusApiCompanion = 102;
            this.FlutterError = Long.MAX_VALUE;
            this.IsEnabledMessage = Integer.MAX_VALUE;
            this.ToggleMessageCompanion = -1L;
            this.ColorUtils = 0.0f;
            this.ColorUtilsCompanion = 0L;
        }

        public final Builder ColorUtils(long j) {
            this.IsEnabledMessageCompanion = Preconditions.IsEnabledMessage(j, "intervalMillis");
            return this;
        }

        public final Builder ColorUtilsCompanion(int i) {
            Preconditions.ColorUtilsCompanion(i == 104 || i == 102 || i == 100, "quality must be a defined QUALITY constant, not %d", Integer.valueOf(i));
            this.WakelockPlusApiCompanion = i;
            return this;
        }

        public final Builder ColorUtils(float f) {
            this.ColorUtils = f;
            this.ColorUtils = Preconditions.ColorUtils(f, "minUpdateDistanceMeters");
            return this;
        }

        public final LocationRequestCompat IsEnabledMessageCompanion() {
            Preconditions.IsEnabledMessage((this.IsEnabledMessageCompanion == Long.MAX_VALUE && this.ToggleMessageCompanion == -1) ? false : true, "passive location requests must have an explicit minimum update interval");
            long j = this.IsEnabledMessageCompanion;
            return new LocationRequestCompat(j, this.WakelockPlusApiCompanion, this.FlutterError, this.IsEnabledMessage, Math.min(this.ToggleMessageCompanion, j), this.ColorUtils, this.ColorUtilsCompanion);
        }
    }

    static class Api31Impl {
        private Api31Impl() {
        }

        public static LocationRequest iD_(LocationRequestCompat locationRequestCompat) {
            return new LocationRequest.Builder(locationRequestCompat.ColorUtils()).setQuality(locationRequestCompat.ToggleMessageCompanion()).setMinUpdateIntervalMillis(locationRequestCompat.WakelockPlusApi()).setDurationMillis(locationRequestCompat.IsEnabledMessage()).setMaxUpdates(locationRequestCompat.FlutterError()).setMinUpdateDistanceMeters(locationRequestCompat.IsEnabledMessageCompanion()).setMaxUpdateDelayMillis(locationRequestCompat.ColorUtilsCompanion()).build();
        }
    }

    static class Api19Impl {
        private static Method ColorUtils;
        private static Method ColorUtilsCompanion;
        private static Method FlutterError;
        private static Method IsEnabledMessage;
        private static Class<?> IsEnabledMessageCompanion;
        private static Method WakelockPlusApiCompanion;

        private Api19Impl() {
        }

        public static Object IsEnabledMessageCompanion(LocationRequestCompat locationRequestCompat, String str) {
            try {
                if (IsEnabledMessageCompanion == null) {
                    IsEnabledMessageCompanion = Class.forName("android.location.LocationRequest");
                }
                if (ColorUtils == null) {
                    Method declaredMethod = IsEnabledMessageCompanion.getDeclaredMethod("createFromDeprecatedProvider", String.class, Long.TYPE, Float.TYPE, Boolean.TYPE);
                    ColorUtils = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                Object objInvoke = ColorUtils.invoke(null, str, Long.valueOf(locationRequestCompat.ColorUtils()), Float.valueOf(locationRequestCompat.IsEnabledMessageCompanion()), Boolean.FALSE);
                if (objInvoke == null) {
                    return null;
                }
                if (WakelockPlusApiCompanion == null) {
                    Method declaredMethod2 = IsEnabledMessageCompanion.getDeclaredMethod("setQuality", Integer.TYPE);
                    WakelockPlusApiCompanion = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                WakelockPlusApiCompanion.invoke(objInvoke, Integer.valueOf(locationRequestCompat.ToggleMessageCompanion()));
                if (FlutterError == null) {
                    Method declaredMethod3 = IsEnabledMessageCompanion.getDeclaredMethod("setFastestInterval", Long.TYPE);
                    FlutterError = declaredMethod3;
                    declaredMethod3.setAccessible(true);
                }
                FlutterError.invoke(objInvoke, Long.valueOf(locationRequestCompat.WakelockPlusApi()));
                if (locationRequestCompat.FlutterError() < Integer.MAX_VALUE) {
                    if (ColorUtilsCompanion == null) {
                        Method declaredMethod4 = IsEnabledMessageCompanion.getDeclaredMethod("setNumUpdates", Integer.TYPE);
                        ColorUtilsCompanion = declaredMethod4;
                        declaredMethod4.setAccessible(true);
                    }
                    ColorUtilsCompanion.invoke(objInvoke, Integer.valueOf(locationRequestCompat.FlutterError()));
                }
                if (locationRequestCompat.IsEnabledMessage() < Long.MAX_VALUE) {
                    if (IsEnabledMessage == null) {
                        Method declaredMethod5 = IsEnabledMessageCompanion.getDeclaredMethod("setExpireIn", Long.TYPE);
                        IsEnabledMessage = declaredMethod5;
                        declaredMethod5.setAccessible(true);
                    }
                    IsEnabledMessage.invoke(objInvoke, Long.valueOf(locationRequestCompat.IsEnabledMessage()));
                }
                return objInvoke;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }
    }

    public final int hashCode() {
        int i = this.WakelockPlusApi;
        long j = this.IsEnabledMessage;
        int i2 = (int) (j ^ (j >>> 32));
        long j2 = this.ToggleMessageCompanion;
        return (((i * 31) + i2) * 31) + ((int) ((j2 >>> 32) ^ j2));
    }

    public final int ToggleMessageCompanion() {
        return this.WakelockPlusApi;
    }

    public final long WakelockPlusApi() {
        long j = this.ToggleMessageCompanion;
        return j == -1 ? this.IsEnabledMessage : j;
    }

    public final float IsEnabledMessageCompanion() {
        return this.ColorUtils;
    }

    public final int FlutterError() {
        return this.FlutterError;
    }

    public final long ColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public final long ColorUtils() {
        return this.IsEnabledMessage;
    }

    public final long IsEnabledMessage() {
        return this.IsEnabledMessageCompanion;
    }
}
