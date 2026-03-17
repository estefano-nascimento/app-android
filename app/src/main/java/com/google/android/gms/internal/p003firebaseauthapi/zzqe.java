package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzqe extends zzagk implements zzahq {
    private static final zzqe zzb;
    private int zzd;
    private int zze;

    static {
        zzqe zzqeVar = new zzqe();
        zzb = zzqeVar;
        zzagk.zzH(zzqe.class, zzqeVar);
    }

    private zzqe() {
    }

    public static zzqd zzb() {
        return (zzqd) zzb.zzt();
    }

    public static zzqe zzd(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzqe) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzqe();
        }
        zzqc zzqcVar = null;
        if (i2 == 4) {
            return new zzqd(zzqcVar);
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
