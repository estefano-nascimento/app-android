package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zztz extends zzagk implements zzahq {
    private static final zztz zzb;
    private int zzd;
    private zzaff zze = zzaff.zzb;

    static {
        zztz zztzVar = new zztz();
        zzb = zztzVar;
        zzagk.zzH(zztz.class, zztzVar);
    }

    private zztz() {
    }

    public static zzty zzb() {
        return (zzty) zzb.zzt();
    }

    public static zztz zzd(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zztz) zzagk.zzx(zzb, zzaffVar, zzafxVar);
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
            return new zztz();
        }
        zztx zztxVar = null;
        if (i2 == 4) {
            return new zzty(zztxVar);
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
