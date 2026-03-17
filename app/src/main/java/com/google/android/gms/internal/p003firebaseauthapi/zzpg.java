package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzpg extends zzagk implements zzahq {
    private static final zzpg zzb;
    private int zzd;
    private zzpm zze;
    private zzaff zzf = zzaff.zzb;

    static {
        zzpg zzpgVar = new zzpg();
        zzb = zzpgVar;
        zzagk.zzH(zzpg.class, zzpgVar);
    }

    private zzpg() {
    }

    public static zzpf zzb() {
        return (zzpf) zzb.zzt();
    }

    public static zzpg zzd(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzpg) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    static /* synthetic */ void zzh(zzpg zzpgVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzpgVar.zze = zzpmVar;
    }

    public final zzpm zze() {
        zzpm zzpmVar = this.zze;
        return zzpmVar == null ? zzpm.zzd() : zzpmVar;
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
            return new zzpg();
        }
        zzpe zzpeVar = null;
        if (i2 == 4) {
            return new zzpf(zzpeVar);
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
