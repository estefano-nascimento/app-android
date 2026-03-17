package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzpy extends zzagk implements zzahq {
    private static final zzpy zzb;
    private int zzd;
    private int zze;

    static {
        zzpy zzpyVar = new zzpy();
        zzb = zzpyVar;
        zzagk.zzH(zzpy.class, zzpyVar);
    }

    private zzpy() {
    }

    public static zzpx zzb() {
        return (zzpx) zzb.zzt();
    }

    public static zzpy zzd(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzpy) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zze", "zzd"});
        }
        if (i2 == 3) {
            return new zzpy();
        }
        zzpw zzpwVar = null;
        if (i2 == 4) {
            return new zzpx(zzpwVar);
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
