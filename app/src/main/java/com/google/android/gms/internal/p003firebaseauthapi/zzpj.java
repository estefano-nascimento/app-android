package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzpj extends zzagk implements zzahq {
    private static final zzpj zzb;
    private zzpm zzd;
    private int zze;

    static {
        zzpj zzpjVar = new zzpj();
        zzb = zzpjVar;
        zzagk.zzH(zzpj.class, zzpjVar);
    }

    private zzpj() {
    }

    public static zzpi zzb() {
        return (zzpi) zzb.zzt();
    }

    public static zzpj zzd(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzpj) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    static /* synthetic */ void zzf(zzpj zzpjVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzpjVar.zzd = zzpmVar;
    }

    public final zzpm zze() {
        zzpm zzpmVar = this.zzd;
        return zzpmVar == null ? zzpm.zzd() : zzpmVar;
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
            return new zzpj();
        }
        zzph zzphVar = null;
        if (i2 == 4) {
            return new zzpi(zzphVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int zza() {
        return this.zze;
    }
}
