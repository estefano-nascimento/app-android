package com.google.android.gms.internal.p003firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import com.google.firebase.FirebaseError;
import com.google.firebase.auth.PhoneAuthCredential;

/* JADX INFO: loaded from: classes9.dex */
final class zzxg implements zzabo {
    final /* synthetic */ zzabo zza;
    final /* synthetic */ zzxh zzb;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabn
    public final void zza(String str) {
        this.zza.zza(str);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabo
    public final /* synthetic */ void zzb(Object obj) {
        zzaek zzaekVar = (zzaek) obj;
        if (!TextUtils.isEmpty(zzaekVar.zzf())) {
            this.zzb.zzb.zzg(new Status(FirebaseError.ERROR_CREDENTIAL_ALREADY_IN_USE), PhoneAuthCredential.zzd(zzaekVar.zzd(), zzaekVar.zzf()));
            return;
        }
        zzadg zzadgVar = new zzadg(zzaekVar.zze(), zzaekVar.zzc(), Long.valueOf(zzaekVar.zzb()), "Bearer");
        zzyk zzykVar = this.zzb.zzc;
        boolean zZzg = zzaekVar.zzg();
        zzykVar.zzQ(zzadgVar, null, "phone", Boolean.valueOf(zZzg), null, this.zzb.zzb, this.zza);
    }

    zzxg(zzxh zzxhVar, zzabo zzaboVar) {
        this.zzb = zzxhVar;
        this.zza = zzaboVar;
    }
}
