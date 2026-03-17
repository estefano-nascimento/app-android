package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzcc implements zzca {
    public static final zzcc zza = new zzcc();

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        if (zznlVarArr.length != 1) {
            throw new zzs(4, 3, null);
        }
        Object objZza = zzbhVar.zze().zza(zznlVarArr[0]);
        if (true != (objZza instanceof Object)) {
            objZza = null;
        }
        if (objZza == null) {
            throw new zzs(4, 5, null);
        }
        if (objZza instanceof String) {
            try {
                objZza = zzbz.zza(this, (String) objZza, zzbhVar.zza());
            } catch (Exception e) {
                throw new zzs(6, 8, e);
            }
        }
        zzbhVar.zze().zzf(i, zzbg.zza(objZza));
    }

    private zzcc() {
    }
}
