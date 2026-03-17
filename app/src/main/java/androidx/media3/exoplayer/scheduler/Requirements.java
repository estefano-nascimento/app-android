package androidx.media3.exoplayer.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public final class Requirements implements Parcelable {
    public static final Parcelable.Creator<Requirements> CREATOR = new Parcelable.Creator<Requirements>() { // from class: androidx.media3.exoplayer.scheduler.Requirements.1
        @Override // android.os.Parcelable.Creator
        public /* synthetic */ Requirements createFromParcel(Parcel parcel) {
            return new Requirements(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Requirements[] newArray(int i) {
            return new Requirements[i];
        }
    };
    public static final int DEVICE_CHARGING = 8;
    public static final int DEVICE_IDLE = 4;
    public static final int DEVICE_STORAGE_NOT_LOW = 16;
    public static final int NETWORK = 1;
    public static final int NETWORK_UNMETERED = 2;
    final int requirements;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface RequirementFlags {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public Requirements(int i) {
        this.requirements = (i & 2) != 0 ? i | 1 : i;
    }

    public final int FlutterError(Context context) {
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(context);
        if ((this.requirements & 8) != 0 && !IsEnabledMessage(context)) {
            iIsEnabledMessageCompanion |= 8;
        }
        if ((this.requirements & 4) != 0 && !ColorUtilsCompanion(context)) {
            iIsEnabledMessageCompanion |= 4;
        }
        return ((this.requirements & 16) == 0 || context.registerReceiver(null, new IntentFilter("android.intent.action.DEVICE_STORAGE_LOW")) == null) ? iIsEnabledMessageCompanion : iIsEnabledMessageCompanion | 16;
    }

    private static boolean IsEnabledMessage(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return false;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    private static boolean ColorUtilsCompanion(Context context) {
        PowerManager powerManager = (PowerManager) Assertions.FlutterError(context.getSystemService("power"));
        if (Util.ToggleMessage >= 23) {
            return powerManager.isDeviceIdleMode();
        }
        return Util.ToggleMessage < 20 ? !powerManager.isScreenOn() : !powerManager.isInteractive();
    }

    private static boolean ColorUtils(ConnectivityManager connectivityManager) {
        if (Util.ToggleMessage < 24) {
            return true;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return false;
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities != null) {
                if (networkCapabilities.hasCapability(16)) {
                    return true;
                }
            }
            return false;
        } catch (SecurityException unused) {
            return true;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.requirements == ((Requirements) obj).requirements;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.requirements);
    }

    private int IsEnabledMessageCompanion(Context context) {
        if ((this.requirements & 1) == 0) {
            return 0;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) Assertions.FlutterError(context.getSystemService("connectivity"));
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return (activeNetworkInfo != null && activeNetworkInfo.isConnected() && ColorUtils(connectivityManager)) ? ((this.requirements & 2) == 0 || !connectivityManager.isActiveNetworkMetered()) ? 0 : 2 : this.requirements & 3;
    }

    public final int hashCode() {
        return this.requirements;
    }
}
