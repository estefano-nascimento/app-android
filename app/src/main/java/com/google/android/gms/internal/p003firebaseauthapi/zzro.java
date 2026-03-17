package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzro extends zzagk implements zzahq {
    private static final zzro zzb;
    private int zzd;
    private zzru zze;
    private zzaff zzf = zzaff.zzb;

    static {
        zzro zzroVar = new zzro();
        zzb = zzroVar;
        zzagk.zzH(zzro.class, zzroVar);
    }

    private zzro() {
    }

    public static zzrn zzb() {
        return (zzrn) zzb.zzt();
    }

    public static zzro zze(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzro) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    static /* synthetic */ void zzi(zzro zzroVar, zzru zzruVar) {
        zzruVar.getClass();
        zzroVar.zze = zzruVar;
    }

    public final zzru zzf() {
        zzru zzruVar = this.zze;
        return zzruVar == null ? zzru.zzd() : zzruVar;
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
            return new zzro();
        }
        zzrm zzrmVar = null;
        if (i2 == 4) {
            return new zzrn(zzrmVar);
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

    public static zzro zzd() {
        return zzb;
    }
}
