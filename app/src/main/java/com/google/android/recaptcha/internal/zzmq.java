package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzmq extends zzhf implements zziq {
    private static final zzmq zzb;
    private String zzd = "";
    private String zze = "";
    private int zzf;
    private int zzg;

    static {
        zzmq zzmqVar = new zzmq();
        zzb = zzmqVar;
        zzhf.zzC(zzmq.class, zzmqVar);
    }

    private zzmq() {
    }

    public static zzmq zzg(byte[] bArr) throws zzhp {
        return (zzmq) zzhf.zzu(zzb, bArr);
    }

    public final zzmw zzi() {
        zzmw zzmwVarZzb = zzmw.zzb(this.zzf);
        return zzmwVarZzb == null ? zzmw.UNRECOGNIZED : zzmwVarZzb;
    }

    @Override // com.google.android.recaptcha.internal.zzhf
    protected final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzz(zzb, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\f\u0004\f", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzmq();
        }
        if (i2 == 4) {
            return new zzmp(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String zzk() {
        return this.zze;
    }

    public final String zzj() {
        return this.zzd;
    }
}
