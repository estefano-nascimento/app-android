package com.google.android.recaptcha.internal;

import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzni extends zzhf implements zziq {
    private static final zzni zzb;
    private String zzd = "";
    private zzhk zze = zzv();

    static {
        zzni zzniVar = new zzni();
        zzb = zzniVar;
        zzhf.zzC(zzni.class, zzniVar);
    }

    private zzni() {
    }

    public static zzni zzg(byte[] bArr) throws zzhp {
        return (zzni) zzhf.zzu(zzb, bArr);
    }

    @Override // com.google.android.recaptcha.internal.zzhf
    protected final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzz(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002'", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzni();
        }
        zzmm zzmmVar = null;
        if (i2 == 4) {
            return new zznh(zzmmVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final List zzj() {
        return this.zze;
    }

    public final String zzi() {
        return this.zzd;
    }
}
