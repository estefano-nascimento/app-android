package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes9.dex */
final class zzlb implements zzln {
    final /* synthetic */ zzlg zza;

    @Override // com.google.android.gms.measurement.internal.zzln
    public final void zza(String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            this.zza.zzaB().zzp(new zzla(this, str, "_err", bundle));
            return;
        }
        zzlg zzlgVar = this.zza;
        if (zzlgVar.zzn != null) {
            zzlgVar.zzn.zzaA().zzd().zzb("AppId not known when logging event", "_err");
        }
    }

    zzlb(zzlg zzlgVar) {
        this.zza = zzlgVar;
    }
}
