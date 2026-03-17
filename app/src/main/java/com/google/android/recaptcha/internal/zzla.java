package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzla extends zzhf implements zziq {
    private static final zzla zzb;
    private int zzf;
    private int zzi;
    private String zzd = "";
    private String zze = "";
    private String zzg = "";
    private String zzh = "";

    static {
        zzla zzlaVar = new zzla();
        zzb = zzlaVar;
        zzhf.zzC(zzla.class, zzlaVar);
    }

    private zzla() {
    }

    public static zzkz zzg() {
        return (zzkz) zzb.zzp();
    }

    @Override // com.google.android.recaptcha.internal.zzhf
    protected final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzz(zzb, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003Ȉ\u0004\u0004\u0005Ȉ\u0006Ȉ", new Object[]{"zzd", "zzf", "zzh", "zzi", "zze", "zzg"});
        }
        if (i2 == 3) {
            return new zzla();
        }
        zzky zzkyVar = null;
        if (i2 == 4) {
            return new zzkz(zzkyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String zzk() {
        return this.zzd;
    }

    public final int zzf() {
        return this.zzf;
    }

    public static zzla zzj() {
        return zzb;
    }
}
