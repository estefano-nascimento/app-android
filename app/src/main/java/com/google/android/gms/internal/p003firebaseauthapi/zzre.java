package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzre extends zzagk implements zzahq {
    private static final zzre zzb;
    private int zzd;
    private int zze;
    private zzaff zzf = zzaff.zzb;

    static {
        zzre zzreVar = new zzre();
        zzb = zzreVar;
        zzagk.zzH(zzre.class, zzreVar);
    }

    private zzre() {
    }

    public static zzrd zza() {
        return (zzrd) zzb.zzt();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0003\u0000\u0000\u0001\u000b\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u000b\n", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzre();
        }
        zzrc zzrcVar = null;
        if (i2 == 4) {
            return new zzrd(zzrcVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int zzg() {
        int iZzb = zzrl.zzb(this.zze);
        if (iZzb == 0) {
            return 1;
        }
        return iZzb;
    }

    public final int zzf() {
        int i = this.zzd;
        int i2 = i != 0 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? 0 : 7 : 6 : 5 : 4 : 2;
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    public final zzaff zzd() {
        return this.zzf;
    }

    public static zzre zzc() {
        return zzb;
    }
}
