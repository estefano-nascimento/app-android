package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzsz extends zzagk implements zzahq {
    private static final zzsz zzb;
    private zzsn zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzsz zzszVar = new zzsz();
        zzb = zzszVar;
        zzagk.zzH(zzsz.class, zzszVar);
    }

    private zzsz() {
    }

    public static zzsy zzc() {
        return (zzsy) zzb.zzt();
    }

    static /* synthetic */ void zzf(zzsz zzszVar, zzsn zzsnVar) {
        zzsnVar.getClass();
        zzszVar.zzd = zzsnVar;
    }

    public final zzsn zzb() {
        zzsn zzsnVar = this.zzd;
        return zzsnVar == null ? zzsn.zzd() : zzsnVar;
    }

    public final zztt zze() {
        zztt zzttVarZzb = zztt.zzb(this.zzg);
        return zzttVarZzb == null ? zztt.UNRECOGNIZED : zzttVarZzb;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzsz();
        }
        zzsw zzswVar = null;
        if (i2 == 4) {
            return new zzsy(zzswVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int zzk() {
        int i = this.zze;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? 0 : 5 : 4 : 3 : 2;
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    public final boolean zzi() {
        return this.zzd != null;
    }

    public final int zza() {
        return this.zzf;
    }
}
