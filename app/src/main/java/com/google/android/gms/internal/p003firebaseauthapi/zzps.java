package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzps extends zzagk implements zzahq {
    private static final zzps zzb;
    private int zzd;
    private int zze;

    static {
        zzps zzpsVar = new zzps();
        zzb = zzpsVar;
        zzagk.zzH(zzps.class, zzpsVar);
    }

    private zzps() {
    }

    public static zzpr zzb() {
        return (zzpr) zzb.zzt();
    }

    public static zzps zzd(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzps) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\u000b\u0003\u000b", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzps();
        }
        zzpq zzpqVar = null;
        if (i2 == 4) {
            return new zzpr(zzpqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int zza() {
        return this.zzd;
    }
}
