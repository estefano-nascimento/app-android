package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzms extends zzhf implements zziq {
    private static final zzms zzb;
    private String zzd = "";
    private String zze = "";

    static {
        zzms zzmsVar = new zzms();
        zzb = zzmsVar;
        zzhf.zzC(zzms.class, zzmsVar);
    }

    private zzms() {
    }

    public static zzmr zzf() {
        return (zzmr) zzb.zzp();
    }

    @Override // com.google.android.recaptcha.internal.zzhf
    protected final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzz(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzms();
        }
        zzmm zzmmVar = null;
        if (i2 == 4) {
            return new zzmr(zzmmVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
