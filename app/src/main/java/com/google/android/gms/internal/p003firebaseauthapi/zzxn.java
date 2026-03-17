package com.google.android.gms.internal.p003firebaseauthapi;

import android.text.TextUtils;
import com.google.firebase.auth.internal.zzak;

/* JADX INFO: loaded from: classes9.dex */
final class zzxn implements zzabo {
    final /* synthetic */ zzxo zza;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabn
    public final void zza(String str) {
        this.zza.zzb.zzh(zzak.zza(str));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabo
    public final /* synthetic */ void zzb(Object obj) {
        zzaem zzaemVar = (zzaem) obj;
        if (TextUtils.isEmpty(zzaemVar.zzb()) || TextUtils.isEmpty(zzaemVar.zzc())) {
            this.zza.zzb.zzh(zzak.zza("INTERNAL_SUCCESS_SIGN_OUT"));
            return;
        }
        this.zza.zzc.zzQ(new zzadg(zzaemVar.zzc(), zzaemVar.zzb(), Long.valueOf(zzadi.zza(zzaemVar.zzb())), "Bearer"), null, null, false, null, this.zza.zzb, this);
    }

    zzxn(zzxo zzxoVar) {
        this.zza = zzxoVar;
    }
}
