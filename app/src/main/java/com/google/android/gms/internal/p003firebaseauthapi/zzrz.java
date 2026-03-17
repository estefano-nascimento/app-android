package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzrz extends zzagk implements zzahq {
    private static final zzrz zzb;
    private zzsc zzd;

    static {
        zzrz zzrzVar = new zzrz();
        zzb = zzrzVar;
        zzagk.zzH(zzrz.class, zzrzVar);
    }

    private zzrz() {
    }

    public static zzry zza() {
        return (zzry) zzb.zzt();
    }

    public static zzrz zzc(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzrz) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    static /* synthetic */ void zze(zzrz zzrzVar, zzsc zzscVar) {
        zzscVar.getClass();
        zzrzVar.zzd = zzscVar;
    }

    public final zzsc zzd() {
        zzsc zzscVar = this.zzd;
        return zzscVar == null ? zzsc.zzc() : zzscVar;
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
            return new zzrz();
        }
        zzrx zzrxVar = null;
        if (i2 == 4) {
            return new zzry(zzrxVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
