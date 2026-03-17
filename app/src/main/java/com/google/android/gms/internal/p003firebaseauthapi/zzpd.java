package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzpd extends zzagk implements zzahq {
    private static final zzpd zzb;
    private int zzd;

    static {
        zzpd zzpdVar = new zzpd();
        zzb = zzpdVar;
        zzagk.zzH(zzpd.class, zzpdVar);
    }

    private zzpd() {
    }

    public static zzpc zzb() {
        return (zzpc) zzb.zzt();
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
            return new zzpd();
        }
        zzpb zzpbVar = null;
        if (i2 == 4) {
            return new zzpc(zzpbVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int zza() {
        return this.zzd;
    }

    public static zzpd zzd() {
        return zzb;
    }
}
