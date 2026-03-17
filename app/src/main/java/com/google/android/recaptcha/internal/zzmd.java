package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzmd extends zzhf implements zziq {
    private static final zzmd zzb;
    private int zzd;
    private int zze;
    private zzgn zzh;
    private zzju zzi;
    private int zzj;
    private zzlj zzk;
    private String zzf = "";
    private String zzg = "";
    private zzhm zzl = zzw();

    static {
        zzmd zzmdVar = new zzmd();
        zzb = zzmdVar;
        zzhf.zzC(zzmd.class, zzmdVar);
    }

    private zzmd() {
    }

    @Override // com.google.android.recaptcha.internal.zzhf
    protected final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzz(zzb, "\u0000\t\u0000\u0000\u0001\u000b\t\u0000\u0001\u0000\u0001\u0004\u0003\t\u0004\t\u0005\f\u0007\u001b\b\f\tȈ\nȈ\u000b\t", new Object[]{"zzd", "zzh", "zzi", "zzj", "zzl", zzlu.class, "zze", "zzf", "zzg", "zzk"});
        }
        if (i2 == 3) {
            return new zzmd();
        }
        zzmb zzmbVar = null;
        if (i2 == 4) {
            return new zzmc(zzmbVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public static zzmd zzg() {
        return zzb;
    }
}
