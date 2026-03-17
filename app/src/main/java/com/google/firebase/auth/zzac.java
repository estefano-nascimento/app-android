package com.google.firebase.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p003firebaseauthapi.zzadg;
import com.google.firebase.auth.internal.zzcb;

/* JADX INFO: loaded from: classes10.dex */
final class zzac implements zzcb {
    final /* synthetic */ FirebaseAuth zza;

    @Override // com.google.firebase.auth.internal.zzi
    public final void zza(zzadg zzadgVar, FirebaseUser firebaseUser) {
        Preconditions.checkNotNull(zzadgVar);
        Preconditions.checkNotNull(firebaseUser);
        firebaseUser.zzh(zzadgVar);
        FirebaseAuth.zzP(this.zza, firebaseUser, zzadgVar, true, true);
    }

    @Override // com.google.firebase.auth.internal.zzaq
    public final void zzb(Status status) {
        if (status.getStatusCode() == 17011 || status.getStatusCode() == 17021 || status.getStatusCode() == 17005 || status.getStatusCode() == 17091) {
            this.zza.signOut();
        }
    }

    zzac(FirebaseAuth firebaseAuth) {
        this.zza = firebaseAuth;
    }
}
