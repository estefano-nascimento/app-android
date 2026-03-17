package com.google.android.gms.tagmanager;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes9.dex */
final class zzca {
    private final long zza;
    private final long zzb;
    private String zzc;

    final void zzd(String str) {
        if (str == null || TextUtils.isEmpty(str.trim())) {
            return;
        }
        this.zzc = str;
    }

    final String zzc() {
        return this.zzc;
    }

    final long zzb() {
        return this.zza;
    }

    final long zza() {
        return this.zzb;
    }

    zzca(long j, long j2, long j3) {
        this.zza = j;
        this.zzb = j3;
    }
}
