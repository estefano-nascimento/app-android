package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzng extends zzhf implements zziq {
    private static final zzng zzb;
    private zzhm zzd = zzw();
    private int zze;

    static {
        zzng zzngVar = new zzng();
        zzb = zzngVar;
        zzhf.zzC(zzng.class, zzngVar);
    }

    private zzng() {
    }

    public static zznd zzf() {
        return (zznd) zzb.zzp();
    }

    static /* synthetic */ void zzj(zzng zzngVar, Iterable iterable) {
        zzngVar.zzk();
        zzer.zzc(iterable, zzngVar.zzd);
    }

    private final void zzk() {
        zzhm zzhmVar = this.zzd;
        if (zzhmVar.zzc()) {
            return;
        }
        this.zzd = zzhf.zzx(zzhmVar);
    }

    static /* synthetic */ void zzi(zzng zzngVar, zznf zznfVar) {
        zzngVar.zzk();
        zzngVar.zzd.add(zznfVar);
    }

    @Override // com.google.android.recaptcha.internal.zzhf
    protected final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzz(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u000b", new Object[]{"zzd", zznf.class, "zze"});
        }
        if (i2 == 3) {
            return new zzng();
        }
        zzmm zzmmVar = null;
        if (i2 == 4) {
            return new zznd(zzmmVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
