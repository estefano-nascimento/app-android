package com.google.firebase.auth;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes10.dex */
final class zzr implements com.google.firebase.auth.internal.zzap {
    final /* synthetic */ FirebaseUser zza;
    final /* synthetic */ FirebaseAuth zzb;

    @Override // com.google.firebase.auth.internal.zzap
    public final void zza() {
        FirebaseAuth firebaseAuth = this.zzb;
        if (firebaseAuth.zzg == null || !firebaseAuth.zzg.getUid().equalsIgnoreCase(this.zza.getUid())) {
            return;
        }
        this.zzb.zzK();
    }

    @Override // com.google.firebase.auth.internal.zzaq
    public final void zzb(Status status) {
        if (status.getStatusCode() == 17011 || status.getStatusCode() == 17021 || status.getStatusCode() == 17005) {
            this.zzb.signOut();
        }
    }

    zzr(FirebaseAuth firebaseAuth, FirebaseUser firebaseUser) {
        this.zzb = firebaseAuth;
        this.zza = firebaseUser;
    }
}
