package com.google.firebase.auth;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p003firebaseauthapi.zzadg;

/* JADX INFO: loaded from: classes10.dex */
class zzab implements com.google.firebase.auth.internal.zzi {
    final /* synthetic */ FirebaseAuth zza;

    @Override // com.google.firebase.auth.internal.zzi
    public final void zza(zzadg zzadgVar, FirebaseUser firebaseUser) {
        Preconditions.checkNotNull(zzadgVar);
        Preconditions.checkNotNull(firebaseUser);
        firebaseUser.zzh(zzadgVar);
        this.zza.zzM(firebaseUser, zzadgVar, true);
    }

    zzab(FirebaseAuth firebaseAuth) {
        this.zza = firebaseAuth;
    }
}
