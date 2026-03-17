package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzou extends zzagk implements zzahq {
    private static final zzou zzb;
    private zzpa zzd;
    private zzrr zze;

    static {
        zzou zzouVar = new zzou();
        zzb = zzouVar;
        zzagk.zzH(zzou.class, zzouVar);
    }

    private zzou() {
    }

    public static zzot zza() {
        return (zzot) zzb.zzt();
    }

    public static zzou zzc(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzou) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    static /* synthetic */ void zzf(zzou zzouVar, zzpa zzpaVar) {
        zzpaVar.getClass();
        zzouVar.zzd = zzpaVar;
    }

    static /* synthetic */ void zzg(zzou zzouVar, zzrr zzrrVar) {
        zzrrVar.getClass();
        zzouVar.zze = zzrrVar;
    }

    public final zzpa zzd() {
        zzpa zzpaVar = this.zzd;
        return zzpaVar == null ? zzpa.zzd() : zzpaVar;
    }

    public final zzrr zze() {
        zzrr zzrrVar = this.zze;
        return zzrrVar == null ? zzrr.zzd() : zzrrVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzou();
        }
        zzos zzosVar = null;
        if (i2 == 4) {
            return new zzot(zzosVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
