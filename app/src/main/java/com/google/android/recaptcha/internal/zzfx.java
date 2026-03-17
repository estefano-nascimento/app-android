package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzfx extends zzhb implements zziq {
    private static final zzfx zzd;
    private int zze;
    private boolean zzf;
    private zzgf zzg;
    private byte zzi = 2;
    private zzhm zzh = zziz.zze();

    static {
        zzfx zzfxVar = new zzfx();
        zzd = zzfxVar;
        zzhf.zzC(zzfx.class, zzfxVar);
    }

    private zzfx() {
    }

    @Override // com.google.android.recaptcha.internal.zzhf
    protected final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i2 == 2) {
            return new zzja(zzd, "\u0001\u0003\u0000\u0001\u0001ϧ\u0003\u0000\u0001\u0002\u0001ဇ\u0000\u0002ᐉ\u0001ϧЛ", new Object[]{"zze", "zzf", "zzg", "zzh", zzgj.class});
        }
        if (i2 == 3) {
            return new zzfx();
        }
        if (i2 == 4) {
            return new zzfw(null);
        }
        if (i2 == 5) {
            return zzd;
        }
        this.zzi = obj != null ? (byte) 1 : (byte) 0;
        return null;
    }

    public static zzfx zzg() {
        return zzd;
    }
}
