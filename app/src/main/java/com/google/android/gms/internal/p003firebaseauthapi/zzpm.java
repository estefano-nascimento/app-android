package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzpm extends zzagk implements zzahq {
    private static final zzpm zzb;
    private int zzd;

    static {
        zzpm zzpmVar = new zzpm();
        zzb = zzpmVar;
        zzagk.zzH(zzpm.class, zzpmVar);
    }

    private zzpm() {
    }

    public static zzpl zzb() {
        return (zzpl) zzb.zzt();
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
            return new zzpm();
        }
        zzpk zzpkVar = null;
        if (i2 == 4) {
            return new zzpl(zzpkVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int zza() {
        return this.zzd;
    }

    public static zzpm zzd() {
        return zzb;
    }
}
