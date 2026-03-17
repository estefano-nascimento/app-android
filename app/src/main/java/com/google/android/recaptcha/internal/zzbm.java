package com.google.android.recaptcha.internal;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbm implements zzca {
    public static final zzbm zza = new zzbm();

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        if (zznlVarArr.length != 3) {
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
        Object objZza3 = zzbhVar.zze().zza(zznlVarArr[2]);
        if (true != (objZza3 instanceof Object)) {
            objZza3 = null;
        }
        if (objZza3 == null) {
            throw new zzs(4, 5, null);
        }
        try {
            Array.set(objZza, iIntValue, objZza3);
        } catch (Exception e) {
            if (!(e instanceof ArrayIndexOutOfBoundsException)) {
                throw new zzs(4, 25, e);
            }
            throw new zzs(4, 22, e);
        }
    }

    private zzbm() {
    }
}
