package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzoo extends zzagk implements zzahq {
    private static final zzoo zzb;
    private int zzd;

    static {
        zzoo zzooVar = new zzoo();
        zzb = zzooVar;
        zzagk.zzH(zzoo.class, zzooVar);
    }

    private zzoo() {
    }

    public static zzon zzb() {
        return (zzon) zzb.zzt();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zzd"});
        }
        if (i2 == 3) {
            return new zzoo();
        }
        zzom zzomVar = null;
        if (i2 == 4) {
            return new zzon(zzomVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int zza() {
        return this.zzd;
    }

    public static zzoo zzd() {
        return zzb;
    }
}
