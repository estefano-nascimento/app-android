package com.google.firebase.auth;

import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.internal.zzbn;

/* JADX INFO: loaded from: classes10.dex */
final class zzn extends zzbn {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ FirebaseAuth zzc;

    @Override // com.google.firebase.auth.internal.zzbn
    public final Task zza(String str) {
        TextUtils.isEmpty(str);
        FirebaseAuth firebaseAuth = this.zzc;
        return firebaseAuth.zzf.zzd(firebaseAuth.zzb, this.zza, this.zzb, firebaseAuth.zzl, str, new zzab(firebaseAuth));
    }

    zzn(FirebaseAuth firebaseAuth, String str, String str2) {
        this.zzc = firebaseAuth;
        this.zza = str;
        this.zzb = str2;
    }
}
