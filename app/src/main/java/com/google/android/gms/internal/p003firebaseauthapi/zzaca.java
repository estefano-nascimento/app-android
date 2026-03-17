package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.api.Status;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
final class zzaca extends zzaah {
    final /* synthetic */ zzacd zza;
    private final String zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaca(zzacd zzacdVar, zzaah zzaahVar, String str) {
        super(zzaahVar);
        this.zza = zzacdVar;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaah
    public final void zzb(String str) {
        zzacd.zza.d("onCodeSent", new Object[0]);
        zzacc zzaccVar = (zzacc) this.zza.zzd.get(this.zzb);
        if (zzaccVar == null) {
            return;
        }
        Iterator it = zzaccVar.zzb.iterator();
        while (it.hasNext()) {
            ((zzaah) it.next()).zzb(str);
        }
        zzaccVar.zzg = true;
        zzaccVar.zzd = str;
        if (zzaccVar.zza <= 0) {
            this.zza.zzg(this.zzb);
        } else if (!zzaccVar.zzc) {
            this.zza.zzm(this.zzb);
        } else {
            if (zzag.zzd(zzaccVar.zze)) {
                return;
            }
            zzacd.zzd(this.zza, this.zzb);
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaah
    public final void zzh(Status status) {
        zzacd.zza.e("SMS verification code request failed: " + CommonStatusCodes.getStatusCodeString(status.getStatusCode()) + " " + status.getStatusMessage(), new Object[0]);
        zzacc zzaccVar = (zzacc) this.zza.zzd.get(this.zzb);
        if (zzaccVar == null) {
            return;
        }
        Iterator it = zzaccVar.zzb.iterator();
        while (it.hasNext()) {
            ((zzaah) it.next()).zzh(status);
        }
        this.zza.zzi(this.zzb);
    }
}
