package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzss extends zzagk implements zzahq {
    private static final zzss zzb;
    private String zzd = "";
    private zzaff zze = zzaff.zzb;
    private int zzf;

    static {
        zzss zzssVar = new zzss();
        zzb = zzssVar;
        zzagk.zzH(zzss.class, zzssVar);
    }

    private zzss() {
    }

    public static zzsr zza() {
        return (zzsr) zzb.zzt();
    }

    static /* synthetic */ void zzg(zzss zzssVar, String str) {
        str.getClass();
        zzssVar.zzd = str;
    }

    public final zztt zzd() {
        zztt zzttVarZzb = zztt.zzb(this.zzf);
        return zzttVarZzb == null ? zztt.UNRECOGNIZED : zzttVarZzb;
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
            return new zzss();
        }
        if (i2 == 4) {
            return new zzsr(null);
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

    public static zzss zzc() {
        return zzb;
    }
}
