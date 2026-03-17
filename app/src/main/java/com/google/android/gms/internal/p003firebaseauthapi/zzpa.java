package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzpa extends zzagk implements zzahq {
    private static final zzpa zzb;
    private zzpd zzd;
    private int zze;

    static {
        zzpa zzpaVar = new zzpa();
        zzb = zzpaVar;
        zzagk.zzH(zzpa.class, zzpaVar);
    }

    private zzpa() {
    }

    public static zzoz zzb() {
        return (zzoz) zzb.zzt();
    }

    public static zzpa zze(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzpa) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    static /* synthetic */ void zzg(zzpa zzpaVar, zzpd zzpdVar) {
        zzpdVar.getClass();
        zzpaVar.zzd = zzpdVar;
    }

    public final zzpd zzf() {
        zzpd zzpdVar = this.zzd;
        return zzpdVar == null ? zzpd.zzd() : zzpdVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u000b", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzpa();
        }
        zzoy zzoyVar = null;
        if (i2 == 4) {
            return new zzoz(zzoyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int zza() {
        return this.zze;
    }

    public static zzpa zzd() {
        return zzb;
    }
}
