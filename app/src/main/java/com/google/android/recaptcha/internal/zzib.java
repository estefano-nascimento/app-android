package com.google.android.recaptcha.internal;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class zzib extends zzid {
    private zzib() {
        super(null);
    }

    @Override // com.google.android.recaptcha.internal.zzid
    final List zza(Object obj, long j) {
        zzhm zzhmVar = (zzhm) zzkg.zzf(obj, j);
        if (zzhmVar.zzc()) {
            return zzhmVar;
        }
        int size = zzhmVar.size();
        zzhm zzhmVarZzd = zzhmVar.zzd(size == 0 ? 10 : size + size);
        zzkg.zzs(obj, j, zzhmVarZzd);
        return zzhmVarZzd;
    }

    @Override // com.google.android.recaptcha.internal.zzid
    final void zzb(Object obj, long j) {
        ((zzhm) zzkg.zzf(obj, j)).zzb();
    }

    @Override // com.google.android.recaptcha.internal.zzid
    final void zzc(Object obj, Object obj2, long j) {
        zzhm zzhmVarZzd = (zzhm) zzkg.zzf(obj, j);
        zzhm zzhmVar = (zzhm) zzkg.zzf(obj2, j);
        int size = zzhmVarZzd.size();
        int size2 = zzhmVar.size();
        if (size > 0 && size2 > 0) {
            if (!zzhmVarZzd.zzc()) {
                zzhmVarZzd = zzhmVarZzd.zzd(size2 + size);
            }
            zzhmVarZzd.addAll(zzhmVar);
        }
        if (size > 0) {
            zzhmVar = zzhmVarZzd;
        }
        zzkg.zzs(obj, j, zzhmVar);
    }

    /* synthetic */ zzib(zzia zziaVar) {
        super(null);
    }
}
