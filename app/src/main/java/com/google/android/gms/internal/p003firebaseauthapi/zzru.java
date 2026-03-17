package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzru extends zzagk implements zzahq {
    private static final zzru zzb;
    private int zzd;
    private int zze;

    static {
        zzru zzruVar = new zzru();
        zzb = zzruVar;
        zzagk.zzH(zzru.class, zzruVar);
    }

    private zzru() {
    }

    public static zzrt zzb() {
        return (zzrt) zzb.zzt();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzru();
        }
        zzrs zzrsVar = null;
        if (i2 == 4) {
            return new zzrt(zzrsVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int zzf() {
        int iZzb = zzrl.zzb(this.zzd);
        if (iZzb == 0) {
            return 1;
        }
        return iZzb;
    }

    public final int zza() {
        return this.zze;
    }

    public static zzru zzd() {
        return zzb;
    }
}
