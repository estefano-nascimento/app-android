package com.google.android.gms.internal.gtm;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.recaptcha.RecaptchaDefinitions;
import java.util.Random;

/* JADX INFO: loaded from: classes9.dex */
public final class zzgs {
    private final Context zza;
    private final Random zzb;
    private final String zzc;

    public zzgs(Context context, String str) {
        Random random = new Random();
        this.zza = (Context) Preconditions.checkNotNull(context);
        this.zzc = (String) Preconditions.checkNotNull(str);
        this.zzb = random;
    }

    private final long zzg(long j, long j2) {
        long jMax = Math.max(0L, zzh().getLong("FORBIDDEN_COUNT", 0L));
        return (long) (this.zzb.nextFloat() * (j + ((long) ((jMax / ((jMax + Math.max(0L, r0.getLong("SUCCESSFUL_COUNT", 0L))) + 1)) * (j2 - j)))));
    }

    private final SharedPreferences zzh() {
        Context context = this.zza;
        String strValueOf = String.valueOf(this.zzc);
        return context.getSharedPreferences(strValueOf.length() != 0 ? "v5_gtmContainerRefreshPolicy_".concat(strValueOf) : new String("v5_gtmContainerRefreshPolicy_"), 0);
    }

    public final long zza() {
        if (Math.max(0L, zzh().getLong("FORBIDDEN_COUNT", 0L)) == 0) {
            return 0L;
        }
        return zzg(RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT, 600000L) + RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT;
    }

    public final long zzb() {
        return zzg(7200000L, 259200000L) + 43200000;
    }

    public final long zzc() {
        return zzg(600000L, 86400000L) + 3600000;
    }

    public final void zzd() {
        SharedPreferences sharedPreferencesZzh = zzh();
        long j = sharedPreferencesZzh.getLong("FORBIDDEN_COUNT", 0L);
        long j2 = sharedPreferencesZzh.getLong("SUCCESSFUL_COUNT", 0L);
        SharedPreferences.Editor editorEdit = sharedPreferencesZzh.edit();
        long jMin = j == 0 ? 3L : Math.min(10L, j + 1);
        long jMax = Math.max(0L, Math.min(j2, 10 - jMin));
        editorEdit.putLong("FORBIDDEN_COUNT", jMin);
        editorEdit.putLong("SUCCESSFUL_COUNT", jMax);
        editorEdit.apply();
    }

    public final void zze() {
        SharedPreferences sharedPreferencesZzh = zzh();
        long j = sharedPreferencesZzh.getLong("SUCCESSFUL_COUNT", 0L);
        long j2 = sharedPreferencesZzh.getLong("FORBIDDEN_COUNT", 0L);
        long jMin = Math.min(10L, j + 1);
        long jMax = Math.max(0L, Math.min(j2, 10 - jMin));
        SharedPreferences.Editor editorEdit = sharedPreferencesZzh.edit();
        editorEdit.putLong("SUCCESSFUL_COUNT", jMin);
        editorEdit.putLong("FORBIDDEN_COUNT", jMax);
        editorEdit.apply();
    }

    public final boolean zzf() {
        return Math.max(0L, zzh().getLong("FORBIDDEN_COUNT", 0L)) > 0;
    }
}
