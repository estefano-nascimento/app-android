package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzsf extends zzagk implements zzahq {
    private static final zzsf zzb;
    private int zzd;
    private zzsi zze;
    private zzaff zzf = zzaff.zzb;

    static {
        zzsf zzsfVar = new zzsf();
        zzb = zzsfVar;
        zzagk.zzH(zzsf.class, zzsfVar);
    }

    private zzsf() {
    }

    public static zzse zzb() {
        return (zzse) zzb.zzt();
    }

    public static zzsf zzd(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzsf) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    static /* synthetic */ void zzh(zzsf zzsfVar, zzsi zzsiVar) {
        zzsiVar.getClass();
        zzsfVar.zze = zzsiVar;
    }

    public final zzsi zze() {
        zzsi zzsiVar = this.zze;
        return zzsiVar == null ? zzsi.zze() : zzsiVar;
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
            return new zzsf();
        }
        zzsd zzsdVar = null;
        if (i2 == 4) {
            return new zzse(zzsdVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final boolean zzk() {
        return this.zze != null;
    }

    public final zzaff zzf() {
        return this.zzf;
    }

    public final int zza() {
        return this.zzd;
    }
}
