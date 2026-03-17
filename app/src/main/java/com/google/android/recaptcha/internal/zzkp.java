package com.google.android.recaptcha.internal;

import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes9.dex */
public final class zzkp {
    public static final zzgn zza;
    public static final zzgn zzb;
    public static final zzgn zzc;

    static {
        zzgm zzgmVarZzi = zzgn.zzi();
        zzgmVarZzi.zze(-315576000000L);
        zzgmVarZzi.zzd(-999999999);
        zza = (zzgn) zzgmVarZzi.zzj();
        zzgm zzgmVarZzi2 = zzgn.zzi();
        zzgmVarZzi2.zze(315576000000L);
        zzgmVarZzi2.zzd(999999999);
        zzb = (zzgn) zzgmVarZzi2.zzj();
        zzgm zzgmVarZzi3 = zzgn.zzi();
        zzgmVarZzi3.zze(0L);
        zzgmVarZzi3.zzd(0);
        zzc = (zzgn) zzgmVarZzi3.zzj();
    }

    public static zzgn zza(long j) {
        return zzc(j / 1000, (int) ((j % 1000) * 1000000));
    }

    public static zzgn zzb(long j) {
        return zzc(j / C.NANOS_PER_SECOND, (int) (j % C.NANOS_PER_SECOND));
    }

    static zzgn zzc(long j, int i) {
        if (i <= -1000000000 || i >= 1000000000) {
            j = zzen.zza(j, i / 1000000000);
            i %= 1000000000;
        }
        if (j > 0 && i < 0) {
            i += 1000000000;
            j--;
        }
        if (j < 0 && i > 0) {
            i -= 1000000000;
            j++;
        }
        zzgm zzgmVarZzi = zzgn.zzi();
        zzgmVarZzi.zze(j);
        zzgmVarZzi.zzd(i);
        zzgn zzgnVar = (zzgn) zzgmVarZzi.zzj();
        long jZzg = zzgnVar.zzg();
        int iZzf = zzgnVar.zzf();
        if (jZzg < -315576000000L || jZzg > 315576000000L || iZzf < -999999999 || iZzf >= 1000000000 || ((jZzg < 0 || iZzf < 0) && (jZzg > 0 || iZzf > 0))) {
            throw new IllegalArgumentException(String.format("Duration is not valid. See proto definition for valid values. Seconds (%s) must be in range [-315,576,000,000, +315,576,000,000]. Nanos (%s) must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds", Long.valueOf(jZzg), Integer.valueOf(iZzf)));
        }
        return zzgnVar;
    }
}
