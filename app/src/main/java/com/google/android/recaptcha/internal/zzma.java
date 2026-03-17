package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzma extends zzhf implements zziq {
    private static final zzma zzb;
    private zzld zze;
    private zzkx zzf;
    private zzlg zzg;
    private String zzd = "";
    private String zzh = "";
    private String zzi = "";

    static {
        zzma zzmaVar = new zzma();
        zzb = zzmaVar;
        zzhf.zzC(zzma.class, zzmaVar);
    }

    private zzma() {
    }

    public static zzlz zzf() {
        return (zzlz) zzb.zzp();
    }

    @Override // com.google.android.recaptcha.internal.zzhf
    protected final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzz(zzb, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002\t\u0003\t\u0004\t\u0005Ȉ\u0006Ȉ", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzma();
        }
        zzly zzlyVar = null;
        if (i2 == 4) {
            return new zzlz(zzlyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
