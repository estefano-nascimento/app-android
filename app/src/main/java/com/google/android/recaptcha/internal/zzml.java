package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzml extends zzhf implements zziq {
    private static final zzml zzb;
    private int zzd = 0;
    private Object zze;

    static {
        zzml zzmlVar = new zzml();
        zzb = zzmlVar;
        zzhf.zzC(zzml.class, zzmlVar);
    }

    private zzml() {
    }

    @Override // com.google.android.recaptcha.internal.zzhf
    protected final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzz(zzb, "\u0000\u0018\u0001\u0000\u0001\u0018\u0018\u0000\u0000\u0000\u0001?\u0000\u0002?\u0000\u0003?\u0000\u0004?\u0000\u0005?\u0000\u0006?\u0000\u0007?\u0000\b?\u0000\t?\u0000\n?\u0000\u000b?\u0000\f?\u0000\r?\u0000\u000e?\u0000\u000f?\u0000\u0010?\u0000\u0011?\u0000\u0012?\u0000\u0013?\u0000\u0014?\u0000\u0015?\u0000\u0016?\u0000\u0017?\u0000\u0018?\u0000", new Object[]{"zze", "zzd"});
        }
        if (i2 == 3) {
            return new zzml();
        }
        zzmj zzmjVar = null;
        if (i2 == 4) {
            return new zzmk(zzmjVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
