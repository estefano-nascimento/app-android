package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzqb extends zzagk implements zzahq {
    private static final zzqb zzb;
    private int zzd;
    private zzaff zze = zzaff.zzb;

    static {
        zzqb zzqbVar = new zzqb();
        zzb = zzqbVar;
        zzagk.zzH(zzqb.class, zzqbVar);
    }

    private zzqb() {
    }

    public static zzqa zzb() {
        return (zzqa) zzb.zzt();
    }

    public static zzqb zzd(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzqb) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzqb();
        }
        zzpz zzpzVar = null;
        if (i2 == 4) {
            return new zzqa(zzpzVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzaff zze() {
        return this.zze;
    }

    public final int zza() {
        return this.zzd;
    }
}
