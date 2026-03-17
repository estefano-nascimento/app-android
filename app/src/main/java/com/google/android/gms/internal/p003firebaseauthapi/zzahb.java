package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class zzahb extends zzahd {
    private zzahb() {
        super(null);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahd
    final List zza(Object obj, long j) {
        zzagp zzagpVar = (zzagp) zzajc.zzf(obj, j);
        if (zzagpVar.zzc()) {
            return zzagpVar;
        }
        int size = zzagpVar.size();
        zzagp zzagpVarZzd = zzagpVar.zzd(size == 0 ? 10 : size + size);
        zzajc.zzs(obj, j, zzagpVarZzd);
        return zzagpVarZzd;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahd
    final void zzb(Object obj, long j) {
        ((zzagp) zzajc.zzf(obj, j)).zzb();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahd
    final void zzc(Object obj, Object obj2, long j) {
        zzagp zzagpVarZzd = (zzagp) zzajc.zzf(obj, j);
        zzagp zzagpVar = (zzagp) zzajc.zzf(obj2, j);
        int size = zzagpVarZzd.size();
        int size2 = zzagpVar.size();
        if (size > 0 && size2 > 0) {
            if (!zzagpVarZzd.zzc()) {
                zzagpVarZzd = zzagpVarZzd.zzd(size2 + size);
            }
            zzagpVarZzd.addAll(zzagpVar);
        }
        if (size > 0) {
            zzagpVar = zzagpVarZzd;
        }
        zzajc.zzs(obj, j, zzagpVar);
    }

    /* synthetic */ zzahb(zzaha zzahaVar) {
        super(null);
    }
}
