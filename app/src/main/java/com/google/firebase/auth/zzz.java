package com.google.firebase.auth;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.internal.zzbn;

/* JADX INFO: loaded from: classes10.dex */
final class zzz extends zzbn {
    final /* synthetic */ boolean zza;
    final /* synthetic */ FirebaseUser zzb;
    final /* synthetic */ EmailAuthCredential zzc;
    final /* synthetic */ FirebaseAuth zzd;

    @Override // com.google.firebase.auth.internal.zzbn
    public final Task zza(String str) {
        TextUtils.isEmpty(str);
        if (this.zza) {
            FirebaseAuth firebaseAuth = this.zzd;
            return firebaseAuth.zzf.zzq(firebaseAuth.zzb, (FirebaseUser) Preconditions.checkNotNull(this.zzb), this.zzc, str, new zzac(this.zzd));
        }
        FirebaseAuth firebaseAuth2 = this.zzd;
        return firebaseAuth2.zzf.zzE(firebaseAuth2.zzb, this.zzc, str, new zzab(firebaseAuth2));
    }

    zzz(FirebaseAuth firebaseAuth, boolean z, FirebaseUser firebaseUser, EmailAuthCredential emailAuthCredential) {
        this.zzd = firebaseAuth;
        this.zza = z;
        this.zzb = firebaseUser;
        this.zzc = emailAuthCredential;
    }
}
