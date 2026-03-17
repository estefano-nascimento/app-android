package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.util.DefaultClock;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class zzpj extends zzph {
    final /* synthetic */ zzpl zze;
    private final zzpi zzf;
    private final List<Integer> zzg;
    private final int zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzpj(zzpl zzplVar, int i, zzpq zzpqVar, zzpm zzpmVar, List<Integer> list, int i2, zzpi zzpiVar, zzgs zzgsVar) {
        super(i, zzpqVar, zzpmVar, zzgsVar, DefaultClock.getInstance());
        this.zze = zzplVar;
        this.zzf = zzpiVar;
        this.zzg = list;
        this.zzh = i2;
    }

    @Override // com.google.android.gms.internal.gtm.zzph
    protected final void zza(zzps zzpsVar) {
        if (zzpsVar.getStatus() == Status.RESULT_SUCCESS) {
            String strZzd = zzpsVar.zzd();
            zzhl.zzd(strZzd.length() != 0 ? "Container resource successfully loaded from ".concat(strZzd) : new String("Container resource successfully loaded from "));
            if (zzpsVar.zza() == 0) {
                zzpr zzprVarZzb = zzpsVar.zzb();
                if (!zzprVarZzb.zzb().zzg()) {
                    this.zze.zzd(zzpsVar.getStatus(), zzprVarZzb);
                    if (zzprVarZzb.zzd() != null && zzprVarZzb.zzd().length > 0) {
                        this.zze.zzc.zzg(zzprVarZzb.zzb().zzd(), zzprVarZzb.zzd());
                    }
                }
            }
            this.zzf.zza(zzpsVar);
            return;
        }
        String strZzd2 = zzpsVar.zzd();
        String str = true != zzpsVar.getStatus().isSuccess() ? "FAILURE" : "SUCCESS";
        StringBuilder sb = new StringBuilder(strZzd2.length() + 54 + str.length());
        sb.append("Cannot fetch a valid resource from ");
        sb.append(strZzd2);
        sb.append(". Response status: ");
        sb.append(str);
        zzhl.zzd(sb.toString());
        if (zzpsVar.getStatus().isSuccess()) {
            String strZzd3 = zzpsVar.zzd();
            zzhl.zzd(strZzd3.length() != 0 ? "Response source: ".concat(strZzd3) : new String("Response source: "));
            int length = zzpsVar.zzb().zzd().length;
            StringBuilder sb2 = new StringBuilder(26);
            sb2.append("Response size: ");
            sb2.append(length);
            zzhl.zzd(sb2.toString());
        }
        this.zze.zzb(this.zza, this.zzg, this.zzh + 1, this.zzf, this.zzd);
    }
}
