package com.google.android.gms.internal.location;

import android.os.SystemClock;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;

/* JADX INFO: loaded from: classes2.dex */
public final class zzct implements ListenerHolder.Notifier {
    public static int FlutterError;
    public static int IsEnabledMessage;
    final /* synthetic */ LocationResult zza;

    @Override // com.google.android.gms.common.api.internal.ListenerHolder.Notifier
    public final /* synthetic */ void notifyListener(Object obj) {
        ((LocationCallback) obj).onLocationResult(this.zza);
    }

    @Override // com.google.android.gms.common.api.internal.ListenerHolder.Notifier
    public final void onNotifyListenerFailed() {
    }

    public static int ColorUtils() {
        int i = IsEnabledMessage;
        int i2 = i % 7541338;
        IsEnabledMessage = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        FlutterError = iElapsedRealtime;
        return iElapsedRealtime;
    }

    zzct(zzcw zzcwVar, LocationResult locationResult) {
        this.zza = locationResult;
    }
}
