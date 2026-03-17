package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzsc extends zzagk implements zzahq {
    private static final zzsc zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zzsc zzscVar = new zzsc();
        zzb = zzscVar;
        zzagk.zzH(zzsc.class, zzscVar);
    }

    private zzsc() {
    }

    public static zzsb zza() {
        return (zzsb) zzb.zzt();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\f", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzsc();
        }
        zzsa zzsaVar = null;
        if (i2 == 4) {
            return new zzsb(zzsaVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int zzf() {
        int i = this.zzd;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? 0 : 6 : 5 : 4 : 3 : 2;
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    public final int zze() {
        int i = this.zze;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? 0 : 5 : 4 : 3 : 2;
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    public final int zzd() {
        int i = this.zzf;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? 0 : 5 : 4 : 3 : 2;
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    public static zzsc zzc() {
        return zzb;
    }
}
