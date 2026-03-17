package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes9.dex */
public final class zzod implements zzjt {
    private final Context zza;

    public zzod(Context context) {
        this.zza = (Context) Preconditions.checkNotNull(context);
    }

    @Override // com.google.android.gms.internal.gtm.zzjt
    public final zzqw<?> zzd(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(zzqwVarArr != null);
        String strZzb = zzhk.zzb(this.zza, (zzqwVarArr.length <= 0 || zzqwVarArr[0] == zzra.zze) ? null : zzju.zzd(zzri.zzc(zzibVar, zzqwVarArr[0])));
        return strZzb != null ? new zzrh(strZzb) : zzra.zze;
    }
}
