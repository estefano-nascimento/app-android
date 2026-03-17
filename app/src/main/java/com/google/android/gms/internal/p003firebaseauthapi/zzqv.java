package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzqv extends zzagk implements zzahq {
    private static final zzqv zzb;
    private zzre zzd;
    private zzqp zze;
    private int zzf;

    static {
        zzqv zzqvVar = new zzqv();
        zzb = zzqvVar;
        zzagk.zzH(zzqv.class, zzqvVar);
    }

    private zzqv() {
    }

    public static zzqu zzb() {
        return (zzqu) zzb.zzt();
    }

    static /* synthetic */ void zzf(zzqv zzqvVar, zzre zzreVar) {
        zzreVar.getClass();
        zzqvVar.zzd = zzreVar;
    }

    static /* synthetic */ void zzg(zzqv zzqvVar, zzqp zzqpVar) {
        zzqpVar.getClass();
        zzqvVar.zze = zzqpVar;
    }

    public final zzqp zza() {
        zzqp zzqpVar = this.zze;
        return zzqpVar == null ? zzqp.zzc() : zzqpVar;
    }

    public final zzre zze() {
        zzre zzreVar = this.zzd;
        return zzreVar == null ? zzre.zzc() : zzreVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\t\u0003\f", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzqv();
        }
        zzqt zzqtVar = null;
        if (i2 == 4) {
            return new zzqu(zzqtVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int zzh() {
        int i = this.zzf;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? 0 : 5 : 4 : 3 : 2;
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    public static zzqv zzd() {
        return zzb;
    }
}
