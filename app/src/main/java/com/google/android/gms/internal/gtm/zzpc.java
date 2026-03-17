package com.google.android.gms.internal.gtm;

import android.net.Uri;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class zzpc extends zzjv {
    private final zzha zza;

    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        boolean z = true;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        Preconditions.checkArgument(length > 0);
        zzqw<?> zzqwVar = zzqwVarArr[0];
        Preconditions.checkArgument(!(zzqwVar instanceof zzra));
        zzqw<?> zzqwVar2 = length > 1 ? zzqwVarArr[1] : zzra.zze;
        Preconditions.checkArgument(zzqwVar2 == zzra.zze || (zzqwVar2 instanceof zzrd));
        zzqw<?> zzqwVar3 = length > 2 ? zzqwVarArr[2] : zzra.zze;
        if (zzqwVar3 != zzra.zze && (zzqwVar3 instanceof zzra)) {
            z = false;
        }
        Preconditions.checkArgument(z);
        Uri.Builder builderBuildUpon = Uri.parse(zzju.zzd(zzqwVar)).buildUpon();
        if (zzqwVar2 != zzra.zze) {
            for (zzqw<?> zzqwVar4 : ((zzrd) zzqwVar2).zzk()) {
                Preconditions.checkArgument(zzqwVar4 instanceof zzre);
                for (Map.Entry<String, zzqw<?>> entry : ((zzre) zzqwVar4).zzi().entrySet()) {
                    builderBuildUpon.appendQueryParameter(entry.getKey().toString(), zzju.zzd(zzri.zzc(zzibVar, entry.getValue())));
                }
            }
        }
        String string = builderBuildUpon.build().toString();
        if (zzqwVar3 == zzra.zze) {
            ((zzgv) this.zza).zzb(string, null, null, null, null);
            String strValueOf = String.valueOf(string);
            zzhl.zzd(strValueOf.length() != 0 ? "SendPixel: url = ".concat(strValueOf) : new String("SendPixel: url = "));
        } else {
            String strZzd = zzju.zzd(zzqwVar3);
            ((zzgv) this.zza).zzb(string, null, strZzd, null, null);
            StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 30 + String.valueOf(strZzd).length());
            sb.append("SendPixel: url = ");
            sb.append(string);
            sb.append(", uniqueId = ");
            sb.append(strZzd);
            zzhl.zzd(sb.toString());
        }
        return zzra.zze;
    }

    public zzpc(zzha zzhaVar) {
        this.zza = zzhaVar;
    }
}
