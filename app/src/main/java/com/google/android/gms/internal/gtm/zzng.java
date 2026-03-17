package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzng extends zzjv {
    private final int zza;
    private final zzib zzb;

    @Override // com.google.android.gms.internal.gtm.zzjv
    public final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length == 1);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrh);
        try {
            zzjs zzjsVarZza = zzpg.zza(new JSONArray(((zzrh) zzqwVarArr[0]).zzk()).getJSONArray(0));
            zzjsVarZza.zzc(this.zzb);
            return this.zza == 0 ? zzra.zze : zzjsVarZza.zzd(zzibVar, new zzqw[0]);
        } catch (JSONException e) {
            zzhl.zzb("Unable to convert Custom Pixie to instruction", e);
            return zzra.zze;
        }
    }

    public zzng(int i, zzib zzibVar) {
        this.zza = i;
        this.zzb = zzibVar;
    }
}
