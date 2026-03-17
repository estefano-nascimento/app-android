package com.google.android.recaptcha.internal;

import java.lang.reflect.Array;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbl implements zzca {
    public static final zzbl zza = new zzbl();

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
        try {
            zzbhVar.zze().zzf(i, objZza instanceof String ? String.valueOf(((String) objZza).charAt(iIntValue)) : objZza instanceof List ? ((List) objZza).get(iIntValue) : Array.get(objZza, iIntValue));
        } catch (Exception e) {
            if (!(e instanceof ArrayIndexOutOfBoundsException)) {
                throw new zzs(4, 23, e);
            }
            throw new zzs(4, 22, e);
        }
    }

    private zzbl() {
    }
}
