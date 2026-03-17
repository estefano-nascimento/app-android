package com.google.android.recaptcha.internal;

import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzkr {
    public static final zzju zza;
    public static final zzju zzb;
    public static final zzju zzc;
    private static final ThreadLocal zzd;

    @Nullable
    private static final Method zze;

    @Nullable
    private static final Method zzf;

    @Nullable
    private static final Method zzg;

    static {
        zzjt zzjtVarZzi = zzju.zzi();
        zzjtVarZzi.zze(-62135596800L);
        zzjtVarZzi.zzd(0);
        zza = (zzju) zzjtVarZzi.zzj();
        zzjt zzjtVarZzi2 = zzju.zzi();
        zzjtVarZzi2.zze(253402300799L);
        zzjtVarZzi2.zzd(999999999);
        zzb = (zzju) zzjtVarZzi2.zzj();
        zzjt zzjtVarZzi3 = zzju.zzi();
        zzjtVarZzi3.zze(0L);
        zzjtVarZzi3.zzd(0);
        zzc = (zzju) zzjtVarZzi3.zzj();
        zzd = new zzkq();
        zze = zzd("now");
        zzf = zzd("getEpochSecond");
        zzg = zzd("getNano");
    }

    public static zzju zza(zzju zzjuVar) {
        long jZzg = zzjuVar.zzg();
        int iZzf = zzjuVar.zzf();
        if (jZzg < -62135596800L || jZzg > 253402300799L || iZzf < 0 || iZzf >= 1000000000) {
            throw new IllegalArgumentException(String.format("Timestamp is not valid. See proto definition for valid values. Seconds (%s) must be in range [-62,135,596,800, +253,402,300,799]. Nanos (%s) must be in range [0, +999,999,999].", Long.valueOf(jZzg), Integer.valueOf(iZzf)));
        }
        return zzjuVar;
    }

    public static zzju zzb(long j) {
        int i = (int) ((j % 1000) * 1000000);
        long jZza = j / 1000;
        if (i <= -1000000000 || i >= 1000000000) {
            jZza = zzen.zza(jZza, i / 1000000000);
            i %= 1000000000;
        }
        if (i < 0) {
            i += 1000000000;
            jZza = zzen.zzb(jZza, 1L);
        }
        zzjt zzjtVarZzi = zzju.zzi();
        zzjtVarZzi.zze(jZza);
        zzjtVarZzi.zzd(i);
        zzju zzjuVar = (zzju) zzjtVarZzi.zzj();
        zza(zzjuVar);
        return zzjuVar;
    }

    public static String zzc(zzju zzjuVar) {
        zza(zzjuVar);
        long jZzg = zzjuVar.zzg();
        int iZzf = zzjuVar.zzf();
        StringBuilder sb = new StringBuilder();
        sb.append(((SimpleDateFormat) zzd.get()).format(new Date(jZzg * 1000)));
        if (iZzf != 0) {
            sb.append(".");
            sb.append(iZzf % 1000000 == 0 ? String.format(Locale.ENGLISH, "%1$03d", Integer.valueOf(iZzf / 1000000)) : iZzf % 1000 == 0 ? String.format(Locale.ENGLISH, "%1$06d", Integer.valueOf(iZzf / 1000)) : String.format(Locale.ENGLISH, "%1$09d", Integer.valueOf(iZzf)));
        }
        sb.append("Z");
        return sb.toString();
    }

    @Nullable
    private static Method zzd(String str) {
        try {
            return Class.forName("java.time.Instant").getMethod(str, new Class[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
