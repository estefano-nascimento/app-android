package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class zzsv extends zzagk implements zzahq {
    private static final zzsv zzb;
    private int zzf;
    private boolean zzg;
    private String zzd = "";
    private String zze = "";
    private String zzh = "";

    static {
        zzsv zzsvVar = new zzsv();
        zzb = zzsvVar;
        zzagk.zzH(zzsv.class, zzsvVar);
    }

    private zzsv() {
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u0004\u0007\u0005Ȉ", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzsv();
        }
        zzst zzstVar = null;
        if (i2 == 4) {
            return new zzsu(zzstVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
