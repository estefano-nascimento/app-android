package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzmy extends zzhf implements zziq {
    private static final zzmy zzb;
    private int zzd = 0;
    private Object zze;

    static {
        zzmy zzmyVar = new zzmy();
        zzb = zzmyVar;
        zzhf.zzC(zzmy.class, zzmyVar);
    }

    private zzmy() {
    }

    static /* synthetic */ void zzG(zzmy zzmyVar, zzlo zzloVar) {
        zzmyVar.zze = zzloVar;
        zzmyVar.zzd = 1;
    }

    public static zzmx zzi() {
        return (zzmx) zzb.zzp();
    }

    public static zzmy zzk(byte[] bArr) throws zzhp {
        return (zzmy) zzhf.zzu(zzb, bArr);
    }

    public final zzlo zzf() {
        return this.zzd == 1 ? (zzlo) this.zze : zzlo.zzG();
    }

    public final zzmd zzg() {
        return this.zzd == 2 ? (zzmd) this.zze : zzmd.zzg();
    }

    @Override // com.google.android.recaptcha.internal.zzhf
    protected final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzz(zzb, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"zze", "zzd", zzlo.class, zzmd.class});
        }
        if (i2 == 3) {
            return new zzmy();
        }
        zzmm zzmmVar = null;
        if (i2 == 4) {
            return new zzmx(zzmmVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int zzH() {
        int i = this.zzd;
        if (i == 0) {
            return 3;
        }
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                return 0;
            }
        }
        return i2;
    }
}
