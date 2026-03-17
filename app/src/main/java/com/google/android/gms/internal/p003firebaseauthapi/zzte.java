package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzte extends zzagk implements zzahq {
    private static final zzte zzb;
    private String zzd = "";
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzte zzteVar = new zzte();
        zzb = zzteVar;
        zzagk.zzH(zzte.class, zzteVar);
    }

    private zzte() {
    }

    public static zztd zzb() {
        return (zztd) zzb.zzt();
    }

    static /* synthetic */ void zzd(zzte zzteVar, String str) {
        str.getClass();
        zzteVar.zzd = str;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzte();
        }
        zztb zztbVar = null;
        if (i2 == 4) {
            return new zztd(zztbVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int zza() {
        return this.zzf;
    }
}
