package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzkx extends zzhf implements zziq {
    private static final zzhl zzb = new zzkv();
    private static final zzkx zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private zzhk zzk = zzv();

    static {
        zzkx zzkxVar = new zzkx();
        zzd = zzkxVar;
        zzhf.zzC(zzkx.class, zzkxVar);
    }

    private zzkx() {
    }

    public static zzkw zzf() {
        return (zzkw) zzd.zzp();
    }

    @Override // com.google.android.recaptcha.internal.zzhf
    protected final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzz(zzd, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007,", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new zzkx();
        }
        zzkv zzkvVar = null;
        if (i2 == 4) {
            return new zzkw(zzkvVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
