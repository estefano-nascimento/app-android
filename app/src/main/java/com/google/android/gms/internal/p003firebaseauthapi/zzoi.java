package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzoi extends zzagk implements zzahq {
    private static final zzoi zzb;
    private int zzd;
    private zzaff zze = zzaff.zzb;
    private zzoo zzf;

    static {
        zzoi zzoiVar = new zzoi();
        zzb = zzoiVar;
        zzagk.zzH(zzoi.class, zzoiVar);
    }

    private zzoi() {
    }

    public static zzoh zzb() {
        return (zzoh) zzb.zzt();
    }

    public static zzoi zzd(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzoi) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    static /* synthetic */ void zzi(zzoi zzoiVar, zzoo zzooVar) {
        zzooVar.getClass();
        zzoiVar.zzf = zzooVar;
    }

    public final zzoo zze() {
        zzoo zzooVar = this.zzf;
        return zzooVar == null ? zzoo.zzd() : zzooVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003\t", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzoi();
        }
        zzog zzogVar = null;
        if (i2 == 4) {
            return new zzoh(zzogVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzaff zzf() {
        return this.zze;
    }

    public final int zza() {
        return this.zzd;
    }
}
