package com.google.firebase.auth;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.internal.zzbn;

/* JADX INFO: loaded from: classes10.dex */
final class zzy extends zzbn {
    final /* synthetic */ String zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ FirebaseUser zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ String zze;
    final /* synthetic */ FirebaseAuth zzf;

    @Override // com.google.firebase.auth.internal.zzbn
    public final Task zza(String str) {
        TextUtils.isEmpty(str);
        if (this.zzb) {
            FirebaseAuth firebaseAuth = this.zzf;
            return firebaseAuth.zzf.zzs(firebaseAuth.zzb, (FirebaseUser) Preconditions.checkNotNull(this.zzc), this.zza, this.zzd, this.zze, str, new zzac(this.zzf));
        }
        FirebaseAuth firebaseAuth2 = this.zzf;
        return firebaseAuth2.zzf.zzD(firebaseAuth2.zzb, this.zza, this.zzd, this.zze, str, new zzab(firebaseAuth2));
    }

    zzy(FirebaseAuth firebaseAuth, String str, boolean z, FirebaseUser firebaseUser, String str2, String str3) {
        this.zzf = firebaseAuth;
        this.zza = str;
        this.zzb = z;
        this.zzc = firebaseUser;
        this.zzd = str2;
        this.zze = str3;
    }
}
