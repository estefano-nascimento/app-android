package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzlg extends zzhf implements zziq {
    private static final zzlg zzb;
    private String zzd = "";
    private String zze = "";

    static {
        zzlg zzlgVar = new zzlg();
        zzb = zzlgVar;
        zzhf.zzC(zzlg.class, zzlgVar);
    }

    private zzlg() {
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
            return new zzlg();
        }
        zzle zzleVar = null;
        if (i2 == 4) {
            return new zzlf(zzleVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
