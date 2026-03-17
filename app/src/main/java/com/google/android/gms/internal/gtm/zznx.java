package com.google.android.gms.internal.gtm;

import android.os.Build;
import com.dynatrace.android.agent.Global;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class zznx implements zzjt {
    public static int FlutterError;
    public static int IsEnabledMessage;
    private final String zza = Build.MANUFACTURER;
    private final String zzb = Build.MODEL;

    @Override // com.google.android.gms.internal.gtm.zzjt
    public final zzqw<?> zzd(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(zzqwVarArr != null);
        Preconditions.checkArgument(zzqwVarArr.length == 0);
        String str = this.zza;
        String string = this.zzb;
        if (!string.startsWith(str) && !str.equals(Global.UNKNOWN)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(string).length());
            sb.append(str);
            sb.append(" ");
            sb.append(string);
            string = sb.toString();
        }
        return new zzrh(string);
    }

    public static int ColorUtils() {
        int i = FlutterError;
        int i2 = i % 5321328;
        FlutterError = i + 1;
        if (i2 != 0) {
            return IsEnabledMessage;
        }
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        IsEnabledMessage = iMaxMemory;
        return iMaxMemory;
    }
}
