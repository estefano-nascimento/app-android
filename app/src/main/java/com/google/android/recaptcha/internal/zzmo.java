package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzmo extends zzhf implements zziq {
    private static final zzmo zzb;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";

    static {
        zzmo zzmoVar = new zzmo();
        zzb = zzmoVar;
        zzhf.zzC(zzmo.class, zzmoVar);
    }

    private zzmo() {
    }

    @Override // com.google.android.recaptcha.internal.zzhf
    protected final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzz(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzmo();
        }
        zzmm zzmmVar = null;
        if (i2 == 4) {
            return new zzmn(zzmmVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
