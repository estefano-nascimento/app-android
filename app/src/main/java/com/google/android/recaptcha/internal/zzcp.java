package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzcp implements zzca {
    public static final zzcp zza = new zzcp();

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        if (zznlVarArr.length != 1) {
            throw new zzs(4, 3, null);
        }
        Object objZza = zzbhVar.zze().zza(zznlVarArr[0]);
        if (true != (objZza instanceof String)) {
            objZza = null;
        }
        String str = (String) objZza;
        if (str == null) {
            throw new zzs(4, 5, null);
        }
        zzbhVar.zzh(str);
    }

    private zzcp() {
    }
}
