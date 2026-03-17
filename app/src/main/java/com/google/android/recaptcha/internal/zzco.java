package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzco implements zzca {
    public static final zzco zza = new zzco();

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        if (zznlVarArr.length != 1) {
            throw new zzs(4, 3, null);
        }
        zzbhVar.zze().zzf(i, zzbhVar.zze().zza(zznlVarArr[0]));
    }

    private zzco() {
    }
}
