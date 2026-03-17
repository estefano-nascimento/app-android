package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzju extends zzhf implements zziq {
    private static final zzju zzb;
    private long zzd;
    private int zze;

    static {
        zzju zzjuVar = new zzju();
        zzb = zzjuVar;
        zzhf.zzC(zzju.class, zzjuVar);
    }

    private zzju() {
    }

    public static zzjt zzi() {
        return (zzjt) zzb.zzp();
    }

    @Override // com.google.android.recaptcha.internal.zzhf
    protected final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zzja(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzju();
        }
        zzjs zzjsVar = null;
        if (i2 == 4) {
            return new zzjt(zzjsVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final long zzg() {
        return this.zzd;
    }

    public final int zzf() {
        return this.zze;
    }
}
