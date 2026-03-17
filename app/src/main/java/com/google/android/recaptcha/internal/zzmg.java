package com.google.android.recaptcha.internal;

import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzmg extends zzhf implements zziq {
    private static final zzmg zzb;
    private zzhm zzd = zzhf.zzw();

    static {
        zzmg zzmgVar = new zzmg();
        zzb = zzmgVar;
        zzhf.zzC(zzmg.class, zzmgVar);
    }

    private zzmg() {
    }

    @Override // com.google.android.recaptcha.internal.zzhf
    protected final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzz(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"zzd"});
        }
        if (i2 == 3) {
            return new zzmg();
        }
        zzme zzmeVar = null;
        if (i2 == 4) {
            return new zzmf(zzmeVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final List zzi() {
        return this.zzd;
    }

    public static zzmg zzg() {
        return zzb;
    }
}
