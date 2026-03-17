package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzqs extends zzagk implements zzahq {
    private static final zzqs zzb;
    private zzqv zzd;

    static {
        zzqs zzqsVar = new zzqs();
        zzb = zzqsVar;
        zzagk.zzH(zzqs.class, zzqsVar);
    }

    private zzqs() {
    }

    public static zzqr zza() {
        return (zzqr) zzb.zzt();
    }

    public static zzqs zzc(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzqs) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    static /* synthetic */ void zze(zzqs zzqsVar, zzqv zzqvVar) {
        zzqvVar.getClass();
        zzqsVar.zzd = zzqvVar;
    }

    public final zzqv zzd() {
        zzqv zzqvVar = this.zzd;
        return zzqvVar == null ? zzqv.zzd() : zzqvVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"zzd"});
        }
        if (i2 == 3) {
            return new zzqs();
        }
        zzqq zzqqVar = null;
        if (i2 == 4) {
            return new zzqr(zzqqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
