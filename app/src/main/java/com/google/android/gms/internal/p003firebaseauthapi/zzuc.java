package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzuc extends zzagk implements zzahq {
    private static final zzuc zzb;
    private int zzd;

    static {
        zzuc zzucVar = new zzuc();
        zzb = zzucVar;
        zzagk.zzH(zzuc.class, zzucVar);
    }

    private zzuc() {
    }

    public static zzuc zzc(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzuc) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zzd"});
        }
        if (i2 == 3) {
            return new zzuc();
        }
        zzua zzuaVar = null;
        if (i2 == 4) {
            return new zzub(zzuaVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public static zzuc zzb() {
        return zzb;
    }
}
