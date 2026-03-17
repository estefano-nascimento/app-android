package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzox extends zzagk implements zzahq {
    private static final zzox zzb;
    private int zzd;
    private zzpd zze;
    private zzaff zzf = zzaff.zzb;

    static {
        zzox zzoxVar = new zzox();
        zzb = zzoxVar;
        zzagk.zzH(zzox.class, zzoxVar);
    }

    private zzox() {
    }

    public static zzow zzb() {
        return (zzow) zzb.zzt();
    }

    public static zzox zze(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzox) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    static /* synthetic */ void zzi(zzox zzoxVar, zzpd zzpdVar) {
        zzpdVar.getClass();
        zzoxVar.zze = zzpdVar;
    }

    public final zzpd zzf() {
        zzpd zzpdVar = this.zze;
        return zzpdVar == null ? zzpd.zzd() : zzpdVar;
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
            return new zzox();
        }
        zzov zzovVar = null;
        if (i2 == 4) {
            return new zzow(zzovVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzaff zzg() {
        return this.zzf;
    }

    public final int zza() {
        return this.zzd;
    }

    public static zzox zzd() {
        return zzb;
    }
}
