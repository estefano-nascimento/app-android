package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.auth.internal.zzak;

/* JADX INFO: loaded from: classes9.dex */
final class zzyf implements zzabo {
    final /* synthetic */ UserProfileChangeRequest zza;
    final /* synthetic */ zzaah zzb;
    final /* synthetic */ zzyk zzc;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabn
    public final void zza(String str) {
        this.zzb.zzh(zzak.zza(str));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabo
    public final /* synthetic */ void zzb(Object obj) {
        zzadg zzadgVar = (zzadg) obj;
        zzadr zzadrVar = new zzadr();
        zzadrVar.zze(zzadgVar.zze());
        if (this.zza.zzb() || this.zza.getDisplayName() != null) {
            zzadrVar.zzc(this.zza.getDisplayName());
        }
        if (this.zza.zzc() || this.zza.getPhotoUri() != null) {
            zzadrVar.zzh(this.zza.zza());
        }
        zzyk.zze(this.zzc, this.zzb, zzadgVar, zzadrVar, this);
    }

    zzyf(zzyk zzykVar, UserProfileChangeRequest userProfileChangeRequest, zzaah zzaahVar) {
        this.zzc = zzykVar;
        this.zza = userProfileChangeRequest;
        this.zzb = zzaahVar;
    }
}
