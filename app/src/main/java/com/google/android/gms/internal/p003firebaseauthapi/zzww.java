package com.google.android.gms.internal.p003firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import com.samsung.android.sdk.samsungpay.v2.card.IdvVerifyInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class zzww implements zzabo {
    final /* synthetic */ zzadr zza;
    final /* synthetic */ zzacx zzb;
    final /* synthetic */ zzaah zzc;
    final /* synthetic */ zzadg zzd;
    final /* synthetic */ zzabn zze;
    final /* synthetic */ zzyk zzf;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabn
    public final void zza(String str) {
        this.zze.zza(str);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabo
    public final /* synthetic */ void zzb(Object obj) {
        zzads zzadsVar = (zzads) obj;
        if (this.zza.zzn(IdvVerifyInfo.IDV_TYPE_EMAIL)) {
            this.zzb.zzg(null);
        } else {
            zzadr zzadrVar = this.zza;
            if (zzadrVar.zzk() != null) {
                this.zzb.zzg(zzadrVar.zzk());
            }
        }
        if (this.zza.zzn("DISPLAY_NAME")) {
            this.zzb.zzf(null);
        } else {
            zzadr zzadrVar2 = this.zza;
            if (zzadrVar2.zzj() != null) {
                this.zzb.zzf(zzadrVar2.zzj());
            }
        }
        if (this.zza.zzn("PHOTO_URL")) {
            this.zzb.zzj(null);
        } else {
            zzadr zzadrVar3 = this.zza;
            if (zzadrVar3.zzm() != null) {
                this.zzb.zzj(zzadrVar3.zzm());
            }
        }
        if (!TextUtils.isEmpty(this.zza.zzl())) {
            this.zzb.zzi(Base64Utils.encode("redacted".getBytes()));
        }
        List listZzf = zzadsVar.zzf();
        if (listZzf == null) {
            listZzf = new ArrayList();
        }
        this.zzb.zzk(listZzf);
        zzaah zzaahVar = this.zzc;
        zzadg zzadgVar = this.zzd;
        Preconditions.checkNotNull(zzadgVar);
        Preconditions.checkNotNull(zzadsVar);
        String strZzd = zzadsVar.zzd();
        String strZze = zzadsVar.zze();
        if (!TextUtils.isEmpty(strZzd) && !TextUtils.isEmpty(strZze)) {
            zzadgVar = new zzadg(strZze, strZzd, Long.valueOf(zzadsVar.zzb()), zzadgVar.zzg());
        }
        zzaahVar.zzk(zzadgVar, this.zzb);
    }

    zzww(zzyk zzykVar, zzadr zzadrVar, zzacx zzacxVar, zzaah zzaahVar, zzadg zzadgVar, zzabn zzabnVar) {
        this.zzf = zzykVar;
        this.zza = zzadrVar;
        this.zzb = zzacxVar;
        this.zzc = zzaahVar;
        this.zzd = zzadgVar;
        this.zze = zzabnVar;
    }
}
