package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zztf extends zzagk implements zzahq {
    private static final zztf zzb;
    private int zzd;
    private zzagp zze = zzA();

    static {
        zztf zztfVar = new zztf();
        zzb = zztfVar;
        zzagk.zzH(zztf.class, zztfVar);
    }

    private zztf() {
    }

    public static zztc zza() {
        return (zztc) zzb.zzt();
    }

    static /* synthetic */ void zze(zztf zztfVar, zzte zzteVar) {
        zzteVar.getClass();
        zzagp zzagpVar = zztfVar.zze;
        if (!zzagpVar.zzc()) {
            zztfVar.zze = zzagk.zzB(zzagpVar);
        }
        zztfVar.zze.add(zzteVar);
    }

    public final zzte zzb(int i) {
        return (zzte) this.zze.get(0);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzd", "zze", zzte.class});
        }
        if (i2 == 3) {
            return new zztf();
        }
        zztb zztbVar = null;
        if (i2 == 4) {
            return new zztc(zztbVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
