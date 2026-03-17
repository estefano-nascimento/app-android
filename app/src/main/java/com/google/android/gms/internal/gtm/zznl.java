package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes9.dex */
public final class zznl extends zzjv {
    private final Context zza;
    private final zzhy zzb;

    public zznl(Context context, zzhy zzhyVar) {
        this.zza = (Context) Preconditions.checkNotNull(context);
        this.zzb = zzhyVar;
    }

    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        if (length == 0 || zzqwVarArr[0] == zzra.zze) {
            return new zzrh("");
        }
        Object obj = this.zzb.zza().zzd().get("_ldl");
        if (obj == null) {
            return new zzrh("");
        }
        zzqw<?> zzqwVarZzb = zzri.zzb(obj);
        if (!(zzqwVarZzb instanceof zzrh)) {
            return new zzrh("");
        }
        String strZzk = ((zzrh) zzqwVarZzb).zzk();
        if (!zzhk.zza(strZzk, "conv").equals(zzju.zzd(zzqwVarArr[0]))) {
            return new zzrh("");
        }
        String strZza = zzhk.zza(strZzk, (length <= 1 || zzqwVarArr[1] == zzra.zze) ? null : zzju.zzd(zzqwVarArr[1]));
        return strZza != null ? new zzrh(strZza) : new zzrh("");
    }
}
