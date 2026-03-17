package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzor extends zzagk implements zzahq {
    private static final zzor zzb;
    private int zzd;
    private zzox zze;
    private zzro zzf;

    static {
        zzor zzorVar = new zzor();
        zzb = zzorVar;
        zzagk.zzH(zzor.class, zzorVar);
    }

    private zzor() {
    }

    public static zzoq zzb() {
        return (zzoq) zzb.zzt();
    }

    public static zzor zzd(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzor) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    static /* synthetic */ void zzh(zzor zzorVar, zzox zzoxVar) {
        zzoxVar.getClass();
        zzorVar.zze = zzoxVar;
    }

    static /* synthetic */ void zzi(zzor zzorVar, zzro zzroVar) {
        zzroVar.getClass();
        zzorVar.zzf = zzroVar;
    }

    public final zzox zze() {
        zzox zzoxVar = this.zze;
        return zzoxVar == null ? zzox.zzd() : zzoxVar;
    }

    public final zzro zzf() {
        zzro zzroVar = this.zzf;
        return zzroVar == null ? zzro.zzd() : zzroVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzor();
        }
        zzop zzopVar = null;
        if (i2 == 4) {
            return new zzoq(zzopVar);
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
