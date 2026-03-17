package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzgi extends zzhf implements zziq {
    private static final zzgi zzb;
    private int zzd;
    private boolean zzf;
    private byte zzg = 2;
    private String zze = "";

    static {
        zzgi zzgiVar = new zzgi();
        zzb = zzgiVar;
        zzhf.zzC(zzgi.class, zzgiVar);
    }

    private zzgi() {
    }

    @Override // com.google.android.recaptcha.internal.zzhf
    protected final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return new zzja(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔈ\u0000\u0002ᔇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzgi();
        }
        zzfv zzfvVar = null;
        if (i2 == 4) {
            return new zzgh(zzfvVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzg = obj != null ? (byte) 1 : (byte) 0;
        return null;
    }
}
