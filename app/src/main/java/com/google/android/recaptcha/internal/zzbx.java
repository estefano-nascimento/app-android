package com.google.android.recaptcha.internal;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbx implements zzca {
    public static final zzbx zza = new zzbx();

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        if (zznlVarArr.length != 2) {
            throw new zzs(4, 3, null);
        }
        Object objZza = zzbhVar.zze().zza(zznlVarArr[0]);
        if (true != (objZza instanceof Object)) {
            objZza = null;
        }
        if (objZza == null) {
            throw new zzs(4, 5, null);
        }
        Object objZza2 = zzbhVar.zze().zza(zznlVarArr[1]);
        if (true != (objZza2 instanceof Integer)) {
            objZza2 = null;
        }
        Integer num = (Integer) objZza2;
        if (num == null) {
            throw new zzs(4, 5, null);
        }
        int iIntValue = num.intValue();
        if (objZza instanceof String) {
            try {
                objZza = zzbz.zza(this, (String) objZza, zzbhVar.zza());
            } catch (Exception e) {
                throw new zzs(6, 21, e);
            }
        }
        zzbhVar.zze().zzf(i, Array.newInstance((Class<?>) zzbg.zza(objZza), iIntValue));
    }

    private zzbx() {
    }
}
