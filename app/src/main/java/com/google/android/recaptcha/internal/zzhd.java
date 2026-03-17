package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzhd extends zzgo {
    final zzip zza;
    final zzhc zzb;

    zzhd(zzip zzipVar, Object obj, zzip zzipVar2, zzhc zzhcVar, Class cls) {
        if (zzipVar == null) {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
        if (zzhcVar.zzb == zzkm.MESSAGE) {
            throw new IllegalArgumentException("Null messageDefaultInstance");
        }
        this.zza = zzipVar;
        this.zzb = zzhcVar;
    }
}
