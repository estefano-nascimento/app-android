package com.google.firebase.auth;

import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.internal.zzbn;

/* JADX INFO: loaded from: classes10.dex */
final class zzp extends zzbn {
    final /* synthetic */ String zza;
    final /* synthetic */ ActionCodeSettings zzb;
    final /* synthetic */ FirebaseAuth zzc;

    @Override // com.google.firebase.auth.internal.zzbn
    public final Task zza(String str) {
        TextUtils.isEmpty(str);
        FirebaseAuth firebaseAuth = this.zzc;
        return firebaseAuth.zzf.zzy(firebaseAuth.zzb, this.zza, this.zzb, firebaseAuth.zzl, str);
    }

    zzp(FirebaseAuth firebaseAuth, String str, ActionCodeSettings actionCodeSettings) {
        this.zzc = firebaseAuth;
        this.zza = str;
        this.zzb = actionCodeSettings;
    }
}
