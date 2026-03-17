package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzto extends zzagk implements zzahq {
    private static final zzto zzb;
    private int zzd;
    private zztr zze;

    static {
        zzto zztoVar = new zzto();
        zzb = zztoVar;
        zzagk.zzH(zzto.class, zztoVar);
    }

    private zzto() {
    }

    public static zztn zzb() {
        return (zztn) zzb.zzt();
    }

    public static zzto zzd(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzto) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    static /* synthetic */ void zzg(zzto zztoVar, zztr zztrVar) {
        zztrVar.getClass();
        zztoVar.zze = zztrVar;
    }

    public final zztr zze() {
        zztr zztrVar = this.zze;
        return zztrVar == null ? zztr.zzc() : zztrVar;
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
            return new zzto();
        }
        zztm zztmVar = null;
        if (i2 == 4) {
            return new zztn(zztmVar);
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
