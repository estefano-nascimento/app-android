package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zztr extends zzagk implements zzahq {
    private static final zztr zzb;
    private String zzd = "";
    private zzss zze;

    static {
        zztr zztrVar = new zztr();
        zzb = zztrVar;
        zzagk.zzH(zztr.class, zztrVar);
    }

    private zztr() {
    }

    public static zztr zzd(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zztr) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    public final zzss zza() {
        zzss zzssVar = this.zze;
        return zzssVar == null ? zzss.zzc() : zzssVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zztr();
        }
        zztp zztpVar = null;
        if (i2 == 4) {
            return new zztq(zztpVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final boolean zzf() {
        return this.zze != null;
    }

    public final String zze() {
        return this.zzd;
    }

    public static zztr zzc() {
        return zzb;
    }
}
