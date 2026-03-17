package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzmu extends zzhf implements zziq {
    private static final zzmu zzb;
    private int zzd;

    static {
        zzmu zzmuVar = new zzmu();
        zzb = zzmuVar;
        zzhf.zzC(zzmu.class, zzmuVar);
    }

    private zzmu() {
    }

    public static zzmu zzg(byte[] bArr) throws zzhp {
        return (zzmu) zzhf.zzu(zzb, bArr);
    }

    public final zzmw zzi() {
        zzmw zzmwVarZzb = zzmw.zzb(this.zzd);
        return zzmwVarZzb == null ? zzmw.UNRECOGNIZED : zzmwVarZzb;
    }

    @Override // com.google.android.recaptcha.internal.zzhf
    protected final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzz(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"zzd"});
        }
        if (i2 == 3) {
            return new zzmu();
        }
        zzmm zzmmVar = null;
        if (i2 == 4) {
            return new zzmt(zzmmVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
