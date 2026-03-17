package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzce implements zzca {
    public static final zzce zza = new zzce();

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        if (zznlVarArr.length != 2) {
            throw new zzs(4, 3, null);
        }
        Class<?> clsZza = zzbhVar.zze().zza(zznlVarArr[0]);
        if (true != (clsZza instanceof Object)) {
            clsZza = null;
        }
        if (clsZza == null) {
            throw new zzs(4, 5, null);
        }
        Class<?> cls = clsZza instanceof Class ? clsZza : clsZza.getClass();
        Object objZza = zzbhVar.zze().zza(zznlVarArr[1]);
        if (true != (objZza instanceof String)) {
            objZza = null;
        }
        String str = (String) objZza;
        if (str == null) {
            throw new zzs(4, 5, null);
        }
        try {
            zzbhVar.zze().zzf(i, cls.getField(zzbz.zza(this, str, zzbhVar.zza())));
        } catch (Exception e) {
            throw new zzs(6, 10, e);
        }
    }

    private zzce() {
    }
}
