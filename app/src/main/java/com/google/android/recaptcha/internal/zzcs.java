package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzcs implements zzca {
    public static final zzcs zza = new zzcs();

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        if (zznlVarArr.length != 1) {
            throw new zzs(4, 3, null);
        }
        Object objZza = zzbhVar.zze().zza(zznlVarArr[0]);
        if (true != (objZza instanceof Byte)) {
            objZza = null;
        }
        Byte b = (Byte) objZza;
        if (b == null) {
            throw new zzs(4, 5, null);
        }
        zzbhVar.zzj(b.byteValue());
    }

    private zzcs() {
    }
}
