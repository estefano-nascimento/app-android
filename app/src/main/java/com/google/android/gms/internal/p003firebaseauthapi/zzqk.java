package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzqk extends zzagk implements zzahq {
    private static final zzqk zzb;

    static {
        zzqk zzqkVar = new zzqk();
        zzb = zzqkVar;
        zzagk.zzH(zzqk.class, zzqkVar);
    }

    private zzqk() {
    }

    public static zzqk zzc(zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        return (zzqk) zzagk.zzx(zzb, zzaffVar, zzafxVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        zzqi zzqiVar = null;
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0000", null);
        }
        if (i2 == 3) {
            return new zzqk();
        }
        if (i2 == 4) {
            return new zzqj(zzqiVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public static zzqk zzb() {
        return zzb;
    }
}
