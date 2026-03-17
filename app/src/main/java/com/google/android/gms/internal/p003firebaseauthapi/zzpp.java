package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzpp extends zzagk implements zzahq {
    private static final zzpp zzb;
    private int zzd;
    private zzaff zze = zzaff.zzb;

    static {
        zzpp zzppVar = new zzpp();
        zzb = zzppVar;
        zzagk.zzH(zzpp.class, zzppVar);
    }

    private zzpp() {
    }

    public static zzpo zzb() {
        return (zzpo) zzb.zzt();
    }

    public static zzpp zzd(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzpp) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzpp();
        }
        zzpn zzpnVar = null;
        if (i2 == 4) {
            return new zzpo(zzpnVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzaff zze() {
        return this.zze;
    }

    public final int zza() {
        return this.zzd;
    }
}
