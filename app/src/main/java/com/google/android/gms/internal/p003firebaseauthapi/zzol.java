package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzol extends zzagk implements zzahq {
    private static final zzol zzb;
    private int zzd;
    private zzoo zze;

    static {
        zzol zzolVar = new zzol();
        zzb = zzolVar;
        zzagk.zzH(zzol.class, zzolVar);
    }

    private zzol() {
    }

    public static zzok zzb() {
        return (zzok) zzb.zzt();
    }

    public static zzol zzd(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzol) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    static /* synthetic */ void zzg(zzol zzolVar, zzoo zzooVar) {
        zzooVar.getClass();
        zzolVar.zze = zzooVar;
    }

    public final zzoo zze() {
        zzoo zzooVar = this.zze;
        return zzooVar == null ? zzoo.zzd() : zzooVar;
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
            return new zzol();
        }
        zzoj zzojVar = null;
        if (i2 == 4) {
            return new zzok(zzojVar);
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
