package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzsn extends zzagk implements zzahq {
    private static final zzsn zzb;
    private String zzd = "";
    private zzaff zze = zzaff.zzb;
    private int zzf;

    static {
        zzsn zzsnVar = new zzsn();
        zzb = zzsnVar;
        zzagk.zzH(zzsn.class, zzsnVar);
    }

    private zzsn() {
    }

    public static zzsk zza() {
        return (zzsk) zzb.zzt();
    }

    public final zzsm zzb() {
        int i = this.zzf;
        zzsm zzsmVar = zzsm.UNKNOWN_KEYMATERIAL;
        zzsm zzsmVar2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : zzsm.REMOTE : zzsm.ASYMMETRIC_PUBLIC : zzsm.ASYMMETRIC_PRIVATE : zzsm.SYMMETRIC : zzsm.UNKNOWN_KEYMATERIAL;
        return zzsmVar2 == null ? zzsm.UNRECOGNIZED : zzsmVar2;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzsn();
        }
        zzsj zzsjVar = null;
        if (i2 == 4) {
            return new zzsk(zzsjVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String zzf() {
        return this.zzd;
    }

    public final zzaff zze() {
        return this.zze;
    }

    public static zzsn zzd() {
        return zzb;
    }
}
