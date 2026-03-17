package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
final class zzahg implements zzahn {
    private final zzahn[] zza;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahn
    public final zzahm zzb(Class cls) {
        zzahn[] zzahnVarArr = this.zza;
        for (int i = 0; i < 2; i++) {
            zzahn zzahnVar = zzahnVarArr[i];
            if (zzahnVar.zzc(cls)) {
                return zzahnVar.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(String.valueOf(cls.getName())));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahn
    public final boolean zzc(Class cls) {
        zzahn[] zzahnVarArr = this.zza;
        for (int i = 0; i < 2; i++) {
            if (zzahnVarArr[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }

    zzahg(zzahn... zzahnVarArr) {
        this.zza = zzahnVarArr;
    }
}
