package com.google.android.gms.internal.gtm;

import com.dynatrace.android.agent.Global;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzjs extends zzjv {
    private zzib zza = null;
    private final String zzb;
    private final List<String> zzc;
    private final List<zzrf> zzd;

    public final String toString() {
        String str = this.zzb;
        String string = this.zzc.toString();
        String string2 = this.zzd.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 26 + String.valueOf(string).length() + String.valueOf(string2).length());
        sb.append(str);
        sb.append("\n\tparams: ");
        sb.append(string);
        sb.append("\n\t: statements: ");
        sb.append(string2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.gtm.zzjv
    public final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        zzib zzibVarZza;
        Iterator<zzrf> it;
        try {
            zzibVarZza = this.zza.zza();
            for (int i = 0; i < this.zzc.size(); i++) {
                if (zzqwVarArr.length > i) {
                    zzibVarZza.zzc(this.zzc.get(i), zzqwVarArr[i]);
                } else {
                    zzibVarZza.zzc(this.zzc.get(i), zzra.zze);
                }
            }
            zzibVarZza.zzc("arguments", new zzrd(Arrays.asList(zzqwVarArr)));
            it = this.zzd.iterator();
        } catch (RuntimeException e) {
            String str = this.zzb;
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 33 + String.valueOf(message).length());
            sb.append("Internal error - Function call: ");
            sb.append(str);
            sb.append(Global.NEWLINE);
            sb.append(message);
            zzhl.zza(sb.toString());
        }
        while (it.hasNext()) {
            zzqw zzqwVarZzd = zzri.zzd(zzibVarZza, it.next());
            if (zzqwVarZzd instanceof zzra) {
                zzra zzraVar = (zzra) zzqwVarZzd;
                if (zzraVar.zzj()) {
                    return zzraVar.zzi();
                }
                return zzra.zze;
            }
        }
        return zzra.zze;
    }

    public final void zzc(zzib zzibVar) {
        this.zza = zzibVar;
    }

    public final String zzb() {
        return this.zzb;
    }

    public zzjs(zzib zzibVar, String str, List<String> list, List<zzrf> list2) {
        this.zzb = str;
        this.zzc = list;
        this.zzd = list2;
    }
}
