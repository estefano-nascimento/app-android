package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
final class zzal extends zzah {
    private final zzan zza;

    zzal(zzan zzanVar, int i) {
        super(zzanVar.size(), i);
        this.zza = zzanVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzah
    protected final Object zza(int i) {
        return this.zza.get(i);
    }
}
