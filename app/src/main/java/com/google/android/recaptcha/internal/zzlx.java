package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzlx extends zzhf implements zziq {
    private static final zzlx zzb;
    private zzgn zzd;
    private zzju zze;
    private zzgn zzf;
    private zzju zzg;

    static {
        zzlx zzlxVar = new zzlx();
        zzb = zzlxVar;
        zzhf.zzC(zzlx.class, zzlxVar);
    }

    private zzlx() {
    }

    public static zzlw zzf() {
        return (zzlw) zzb.zzp();
    }

    @Override // com.google.android.recaptcha.internal.zzhf
    protected final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzz(zzb, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\t\u0003\t\u0004\t", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzlx();
        }
        zzlv zzlvVar = null;
        if (i2 == 4) {
            return new zzlw(zzlvVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
