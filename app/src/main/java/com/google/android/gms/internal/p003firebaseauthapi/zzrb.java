package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzrb extends zzagk implements zzahq {
    private static final zzrb zzb;
    private int zzd;
    private zzqv zze;
    private zzaff zzf = zzaff.zzb;
    private zzaff zzg = zzaff.zzb;

    static {
        zzrb zzrbVar = new zzrb();
        zzb = zzrbVar;
        zzagk.zzH(zzrb.class, zzrbVar);
    }

    private zzrb() {
    }

    public static zzra zzc() {
        return (zzra) zzb.zzt();
    }

    public static zzrb zzf(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzrb) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    static /* synthetic */ void zzk(zzrb zzrbVar, zzqv zzqvVar) {
        zzqvVar.getClass();
        zzrbVar.zze = zzqvVar;
    }

    public final zzqv zzb() {
        zzqv zzqvVar = this.zze;
        return zzqvVar == null ? zzqv.zzd() : zzqvVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n\u0004\n", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzrb();
        }
        zzqz zzqzVar = null;
        if (i2 == 4) {
            return new zzra(zzqzVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzaff zzh() {
        return this.zzg;
    }

    public final zzaff zzg() {
        return this.zzf;
    }

    public final int zza() {
        return this.zzd;
    }

    public static zzrb zze() {
        return zzb;
    }
}
