package com.google.android.gms.internal.gtm;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class zzgz {
    private final long zza;
    private final long zzb;
    private String zzc;
    private String zzd;
    private Map<String, String> zze;
    private String zzf;

    final void zzj(String str) {
        if (str == null || TextUtils.isEmpty(str.trim())) {
            return;
        }
        this.zzc = str;
    }

    final void zzi(String str) {
        this.zzd = str;
    }

    final void zzh(Map<String, String> map) {
        this.zze = map;
    }

    final void zzg(String str) {
        this.zzf = str;
    }

    final Map<String, String> zzf() {
        return this.zze;
    }

    final String zze() {
        return this.zzc;
    }

    final String zzd() {
        return this.zzd;
    }

    final String zzc() {
        return this.zzf;
    }

    final long zzb() {
        return this.zza;
    }

    final long zza() {
        return this.zzb;
    }

    zzgz(long j, long j2, long j3) {
        this.zza = j;
        this.zzb = j3;
    }
}
