package com.google.firebase.auth;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.internal.zzbn;

/* JADX INFO: loaded from: classes10.dex */
final class zzaa extends zzbn {
    final /* synthetic */ boolean zza;
    final /* synthetic */ FirebaseUser zzb;
    final /* synthetic */ EmailAuthCredential zzc;
    final /* synthetic */ FirebaseAuth zzd;

    @Override // com.google.firebase.auth.internal.zzbn
    public final Task zza(String str) {
        if (this.zza) {
            TextUtils.isEmpty(str);
            FirebaseAuth firebaseAuth = this.zzd;
            return firebaseAuth.zzf.zzp(firebaseAuth.zzb, this.zzb, this.zzc, str, new zzac(firebaseAuth));
        }
        EmailAuthCredential emailAuthCredential = this.zzc;
        String strZzd = emailAuthCredential.zzd();
        String strZze = emailAuthCredential.zze();
        TextUtils.isEmpty(str);
        FirebaseAuth firebaseAuth2 = this.zzd;
        return firebaseAuth2.zzf.zzr(firebaseAuth2.zzb, this.zzb, strZzd, Preconditions.checkNotEmpty(strZze), this.zzb.getTenantId(), str, new zzac(this.zzd));
    }

    zzaa(FirebaseAuth firebaseAuth, boolean z, FirebaseUser firebaseUser, EmailAuthCredential emailAuthCredential) {
        this.zzd = firebaseAuth;
        this.zza = z;
        this.zzb = firebaseUser;
        this.zzc = emailAuthCredential;
    }
}
