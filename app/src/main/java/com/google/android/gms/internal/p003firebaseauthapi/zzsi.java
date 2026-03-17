package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzsi extends zzagk implements zzahq {
    private static final zzsi zzb;
    private int zzd;
    private zzsc zze;
    private zzaff zzf = zzaff.zzb;

    static {
        zzsi zzsiVar = new zzsi();
        zzb = zzsiVar;
        zzagk.zzH(zzsi.class, zzsiVar);
    }

    private zzsi() {
    }

    public static zzsh zzc() {
        return (zzsh) zzb.zzt();
    }

    public static zzsi zzf(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzsi) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    static /* synthetic */ void zzi(zzsi zzsiVar, zzsc zzscVar) {
        zzscVar.getClass();
        zzsiVar.zze = zzscVar;
    }

    public final zzsc zzb() {
        zzsc zzscVar = this.zze;
        return zzscVar == null ? zzsc.zzc() : zzscVar;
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
            return new zzsi();
        }
        zzsg zzsgVar = null;
        if (i2 == 4) {
            return new zzsh(zzsgVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final boolean zzl() {
        return this.zze != null;
    }

    public final zzaff zzg() {
        return this.zzf;
    }

    public final int zza() {
        return this.zzd;
    }

    public static zzsi zze() {
        return zzb;
    }
}
