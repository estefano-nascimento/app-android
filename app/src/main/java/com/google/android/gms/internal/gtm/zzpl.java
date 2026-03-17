package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class zzpl {
    final Map<String, zzpk<zzqg>> zza;
    private final Context zzb;
    private final zzpx zzc;
    private final Clock zzd;
    private final Map<String, zzqd> zze;

    public zzpl(Context context) {
        HashMap map = new HashMap();
        zzpx zzpxVar = new zzpx(context);
        Clock defaultClock = DefaultClock.getInstance();
        this.zza = new HashMap();
        this.zzb = context.getApplicationContext();
        this.zzd = defaultClock;
        this.zzc = zzpxVar;
        this.zze = map;
    }

    final void zzb(zzpq zzpqVar, List<Integer> list, int i, zzpi zzpiVar, zzgs zzgsVar) {
        int i2;
        if (i == 0) {
            zzhl.zzd("Starting to fetch a new resource");
            i2 = 0;
        } else {
            i2 = i;
        }
        if (i2 >= list.size()) {
            String strValueOf = String.valueOf(zzpqVar.zza().zzb());
            String strConcat = strValueOf.length() != 0 ? "There is no valid resource for the container: ".concat(strValueOf) : new String("There is no valid resource for the container: ");
            zzhl.zzd(strConcat);
            zzpiVar.zza(new zzps(new Status(16, strConcat), list.get(i2 - 1).intValue(), null, null));
            return;
        }
        int iIntValue = list.get(i2).intValue();
        if (iIntValue == 0) {
            zzpe zzpeVarZza = zzpqVar.zza();
            zzpk<zzqg> zzpkVar = this.zza.get(zzpeVarZza.zzb());
            if (!zzpqVar.zza().zzg()) {
                if ((zzpkVar != null ? zzpkVar.zza() : this.zzc.zza(zzpeVarZza.zzb())) + 900000 >= this.zzd.currentTimeMillis()) {
                    zzb(zzpqVar, list, i2 + 1, zzpiVar, zzgsVar);
                    return;
                }
            }
            zzqd zzqdVar = this.zze.get(zzpqVar.zzc());
            if (zzqdVar == null) {
                zzqdVar = new zzqd();
                this.zze.put(zzpqVar.zzc(), zzqdVar);
            }
            zzqd zzqdVar2 = zzqdVar;
            String strZzb = zzpeVarZza.zzb();
            StringBuilder sb = new StringBuilder(String.valueOf(strZzb).length() + 43);
            sb.append("Attempting to fetch container ");
            sb.append(strZzb);
            sb.append(" from network");
            zzhl.zzd(sb.toString());
            zzqdVar2.zza(this.zzb, zzpqVar, 0L, new zzpj(this, 0, zzpqVar, zzpp.zza, list, i2, zzpiVar, zzgsVar));
            return;
        }
        if (iIntValue == 1) {
            zzpe zzpeVarZza2 = zzpqVar.zza();
            String strZzb2 = zzpeVarZza2.zzb();
            StringBuilder sb2 = new StringBuilder(String.valueOf(strZzb2).length() + 52);
            sb2.append("Attempting to fetch container ");
            sb2.append(strZzb2);
            sb2.append(" from a saved resource");
            zzhl.zzd(sb2.toString());
            this.zzc.zze(zzpeVarZza2.zzd(), new zzpj(this, 1, zzpqVar, zzpp.zza, list, i2, zzpiVar, null));
            return;
        }
        if (iIntValue != 2) {
            StringBuilder sb3 = new StringBuilder(36);
            sb3.append("Unknown fetching source: ");
            sb3.append(i2);
            throw new UnsupportedOperationException(sb3.toString());
        }
        zzpe zzpeVarZza3 = zzpqVar.zza();
        String strZzb3 = zzpeVarZza3.zzb();
        StringBuilder sb4 = new StringBuilder(String.valueOf(strZzb3).length() + 56);
        sb4.append("Attempting to fetch container ");
        sb4.append(strZzb3);
        sb4.append(" from the default resource");
        zzhl.zzd(sb4.toString());
        this.zzc.zzc(zzpeVarZza3.zzd(), zzpeVarZza3.zzc(), new zzpj(this, 2, zzpqVar, zzpp.zza, list, i2, zzpiVar, null));
    }

    public final void zzc(String str, String str2, String str3, List<Integer> list, zzpi zzpiVar, zzgs zzgsVar) {
        Preconditions.checkArgument(!list.isEmpty());
        zzpq zzpqVar = new zzpq();
        zzhs zzhsVarZza = zzhs.zza();
        zzpqVar.zzb(new zzpe(str, str2, str3, zzhsVarZza.zzd() && str.equals(zzhsVarZza.zzc()), zzhs.zza().zzb(), ""));
        zzb(zzpqVar, Collections.unmodifiableList(list), 0, zzpiVar, zzgsVar);
    }

    final void zzd(Status status, zzpr zzprVar) {
        String strZzb = zzprVar.zzb().zzb();
        zzqg zzqgVarZzc = zzprVar.zzc();
        if (!this.zza.containsKey(strZzb)) {
            this.zza.put(strZzb, new zzpk<>(status, zzqgVarZzc, this.zzd.currentTimeMillis()));
            return;
        }
        zzpk<zzqg> zzpkVar = this.zza.get(strZzb);
        zzpkVar.zzc(this.zzd.currentTimeMillis());
        if (status == Status.RESULT_SUCCESS) {
            zzpkVar.zzd(status);
            zzpkVar.zzb(zzqgVarZzc);
        }
    }
}
