package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zztl extends zzagk implements zzahq {
    private static final zztl zzb;
    private String zzd = "";

    static {
        zztl zztlVar = new zztl();
        zzb = zztlVar;
        zzagk.zzH(zztl.class, zztlVar);
    }

    private zztl() {
    }

    public static zztl zzc(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zztl) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zzd"});
        }
        if (i2 == 3) {
            return new zztl();
        }
        zztj zztjVar = null;
        if (i2 == 4) {
            return new zztk(zztjVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String zzd() {
        return this.zzd;
    }

    public static zztl zzb() {
        return zzb;
    }
}
