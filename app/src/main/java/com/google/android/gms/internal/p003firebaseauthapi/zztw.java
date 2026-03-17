package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class zztw extends zzagk implements zzahq {
    private static final zztw zzb;
    private String zzd = "";
    private zzagp zze = zzA();

    static {
        zztw zztwVar = new zztw();
        zzb = zztwVar;
        zzagk.zzH(zztw.class, zztwVar);
    }

    private zztw() {
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zzd", "zze", zzsv.class});
        }
        if (i2 == 3) {
            return new zztw();
        }
        zztu zztuVar = null;
        if (i2 == 4) {
            return new zztv(zztuVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public static zztw zzb() {
        return zzb;
    }
}
