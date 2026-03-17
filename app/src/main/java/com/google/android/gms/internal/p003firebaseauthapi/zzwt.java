package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.auth.EmailAuthCredential;
import com.google.firebase.auth.internal.zzak;

/* JADX INFO: loaded from: classes9.dex */
final class zzwt implements zzabo {
    final /* synthetic */ EmailAuthCredential zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzaah zzc;
    final /* synthetic */ zzyk zzd;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabn
    public final void zza(String str) {
        this.zzc.zzh(zzak.zza(str));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabo
    public final /* synthetic */ void zzb(Object obj) {
        this.zzd.zzP(new zzacn(this.zza, ((zzadg) obj).zze(), this.zzb), this.zzc);
    }

    zzwt(zzyk zzykVar, EmailAuthCredential emailAuthCredential, String str, zzaah zzaahVar) {
        this.zzd = zzykVar;
        this.zza = emailAuthCredential;
        this.zzb = str;
        this.zzc = zzaahVar;
    }
}
