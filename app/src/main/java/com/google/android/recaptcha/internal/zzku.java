package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzku extends zzhf implements zziq {
    private static final zzku zzb;
    private int zzd;
    private zzgn zze;
    private int zzf;

    static {
        zzku zzkuVar = new zzku();
        zzb = zzkuVar;
        zzhf.zzC(zzku.class, zzkuVar);
    }

    private zzku() {
    }

    public static zzkt zzf() {
        return (zzkt) zzb.zzp();
    }

    static /* synthetic */ void zzi(zzku zzkuVar, zzgn zzgnVar) {
        zzkuVar.zze = zzgnVar;
        zzkuVar.zzd |= 1;
    }

    @Override // com.google.android.recaptcha.internal.zzhf
    protected final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzz(zzb, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0004", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzku();
        }
        zzks zzksVar = null;
        if (i2 == 4) {
            return new zzkt(zzksVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
