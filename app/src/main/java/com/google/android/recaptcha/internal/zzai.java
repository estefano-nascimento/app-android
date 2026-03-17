package com.google.android.recaptcha.internal;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzai {
    public static final zzai zza = new zzai();
    private static final HashMap zzb = new HashMap();

    public static final void zza(zzaf zzafVar, Long l, int i) {
        zzah zzahVar;
        if (l == null || (zzahVar = (zzah) zzb.get(zzafVar)) == null) {
            return;
        }
        zzll zzllVarZzb = zzahVar.zzb();
        zzkt zzktVarZzf = zzku.zzf();
        zzktVarZzf.zze(i);
        zzktVarZzf.zzd(zzkp.zza(l.longValue() - zzahVar.zza()));
        zzllVarZzb.zzd((zzku) zzktVarZzf.zzj());
    }

    public static final void zzb(zzaf zzafVar, String str, zzr zzrVar) {
        zzb.put(zzafVar, new zzah(zzafVar, str, zzrVar));
    }

    public static final void zzc(zzaf zzafVar, Context context, zzq zzqVar) {
        zze(zzafVar, 3, null, context, zzqVar);
    }

    public static final void zzd(zzaf zzafVar, String str, int i, Context context, zzq zzqVar, String str2) {
        zzkz zzkzVarZzg = zzla.zzg();
        zzkzVarZzg.zzp(str);
        zzkzVarZzg.zzd(i);
        if (str2 != null) {
            zzkzVarZzg.zze(str2);
        }
        zze(zzafVar, 4, (zzla) zzkzVarZzg.zzj(), context, zzqVar);
    }

    private static final void zze(zzaf zzafVar, int i, zzla zzlaVar, Context context, zzq zzqVar) {
        zzl zzlVar;
        HashMap map = zzb;
        zzah zzahVar = (zzah) map.get(zzafVar);
        if (zzahVar != null) {
            zzlo zzloVarZzc = zzahVar.zzc(i, zzlaVar, context);
            zzmx zzmxVarZzi = zzmy.zzi();
            zzmxVarZzi.zzd(zzloVarZzc);
            zzmy zzmyVar = (zzmy) zzmxVarZzi.zzj();
            zzln zzlnVarZza = zzafVar.zza();
            long jZzf = zzloVarZzc.zzf();
            int iOrdinal = zzlnVarZza.ordinal();
            if (iOrdinal != 14) {
                switch (iOrdinal) {
                    case 1:
                        zzlVar = zzl.zzd;
                        break;
                    case 2:
                        zzlVar = zzl.zze;
                        break;
                    case 3:
                        zzlVar = zzl.zzf;
                        break;
                    case 4:
                        zzlVar = zzl.zzg;
                        break;
                    case 5:
                        zzlVar = zzl.zzh;
                        break;
                    case 6:
                        zzlVar = zzl.zzi;
                        break;
                    case 7:
                        zzlVar = zzl.zzj;
                        break;
                    default:
                        zzlVar = zzl.zzb;
                        break;
                }
            } else {
                zzlVar = zzl.zzk;
            }
            zzj.zza(zzlVar.zza(), jZzf * 1000);
            new zzao(context, new zzaq(zzqVar.zzc()), null, 4, null).zzf(zzmyVar);
        }
    }

    private zzai() {
    }
}
