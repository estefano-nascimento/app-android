package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzrr extends zzagk implements zzahq {
    private static final zzrr zzb;
    private zzru zzd;
    private int zze;
    private int zzf;

    static {
        zzrr zzrrVar = new zzrr();
        zzb = zzrrVar;
        zzagk.zzH(zzrr.class, zzrrVar);
    }

    private zzrr() {
    }

    public static zzrq zzb() {
        return (zzrq) zzb.zzt();
    }

    public static zzrr zze(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzrr) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    static /* synthetic */ void zzg(zzrr zzrrVar, zzru zzruVar) {
        zzruVar.getClass();
        zzrrVar.zzd = zzruVar;
    }

    public final zzru zzf() {
        zzru zzruVar = this.zzd;
        return zzruVar == null ? zzru.zzd() : zzruVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\u000b\u0003\u000b", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzrr();
        }
        zzrp zzrpVar = null;
        if (i2 == 4) {
            return new zzrq(zzrpVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int zza() {
        return this.zze;
    }

    public static zzrr zzd() {
        return zzb;
    }
}
