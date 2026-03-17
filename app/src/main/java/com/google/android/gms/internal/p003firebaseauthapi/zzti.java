package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzti extends zzagk implements zzahq {
    private static final zzti zzb;
    private int zzd;
    private zztl zze;

    static {
        zzti zztiVar = new zzti();
        zzb = zztiVar;
        zzagk.zzH(zzti.class, zztiVar);
    }

    private zzti() {
    }

    public static zzth zzb() {
        return (zzth) zzb.zzt();
    }

    public static zzti zzd(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzti) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    static /* synthetic */ void zzg(zzti zztiVar, zztl zztlVar) {
        zztlVar.getClass();
        zztiVar.zze = zztlVar;
    }

    public final zztl zze() {
        zztl zztlVar = this.zze;
        return zztlVar == null ? zztl.zzb() : zztlVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzti();
        }
        zztg zztgVar = null;
        if (i2 == 4) {
            return new zzth(zztgVar);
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
