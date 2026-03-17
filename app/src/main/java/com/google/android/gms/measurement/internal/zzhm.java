package com.google.android.gms.measurement.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public final class zzhm implements Runnable {
    public static int ColorUtils;
    public static int IsEnabledMessage;
    final /* synthetic */ zzij zza;

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzb.zzb();
    }

    public static int ColorUtilsCompanion() {
        int i = ColorUtils;
        int i2 = i % 6160430;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return IsEnabledMessage;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().navigationHidden;
        IsEnabledMessage = i3;
        return i3;
    }

    zzhm(zzij zzijVar) {
        this.zza = zzijVar;
    }
}
