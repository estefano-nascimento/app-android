package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzqy extends zzagk implements zzahq {
    private static final zzqy zzb;
    private int zzd;
    private zzrb zze;
    private zzaff zzf = zzaff.zzb;

    static {
        zzqy zzqyVar = new zzqy();
        zzb = zzqyVar;
        zzagk.zzH(zzqy.class, zzqyVar);
    }

    private zzqy() {
    }

    public static zzqx zzb() {
        return (zzqx) zzb.zzt();
    }

    public static zzqy zzd(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzqy) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    static /* synthetic */ void zzh(zzqy zzqyVar, zzrb zzrbVar) {
        zzrbVar.getClass();
        zzqyVar.zze = zzrbVar;
    }

    public final zzrb zze() {
        zzrb zzrbVar = this.zze;
        return zzrbVar == null ? zzrb.zze() : zzrbVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzqy();
        }
        zzqw zzqwVar = null;
        if (i2 == 4) {
            return new zzqx(zzqwVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzaff zzf() {
        return this.zzf;
    }

    public final int zza() {
        return this.zzd;
    }
}
