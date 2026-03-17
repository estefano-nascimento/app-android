package com.google.android.recaptcha.internal;

import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbv implements zzca {
    public static final zzbv zza = new zzbv();

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        int iIntValue;
        int length = zznlVarArr.length;
        if (length != 4 && length != 5) {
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
        Object objZza2 = zzbhVar.zze().zza(zznlVarArr[1]);
        if (true != (objZza2 instanceof Object)) {
            objZza2 = null;
        }
        if (objZza2 == null) {
            throw new zzs(4, 5, null);
        }
        Object objZza3 = zzbhVar.zze().zza(zznlVarArr[2]);
        if (true != (objZza3 instanceof String)) {
            objZza3 = null;
        }
        String str2 = (String) objZza3;
        if (str2 == null) {
            throw new zzs(4, 5, null);
        }
        String strZza = zzbz.zza(this, str2, zzbhVar.zza());
        Object objZza4 = zzbhVar.zze().zza(zznlVarArr[3]);
        if (length == 5) {
            Object objZza5 = zzbhVar.zze().zza(zznlVarArr[4]);
            if (true != (objZza5 instanceof Integer)) {
                objZza5 = null;
            }
            Integer num = (Integer) objZza5;
            if (num == null) {
                throw new zzs(4, 5, null);
            }
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        try {
            byte bZza = zzbhVar.zza();
            if (objZza2 instanceof String) {
                objZza2 = zzbz.zza(this, (String) objZza2, bZza);
            }
            Class clsZza = zzbg.zza(objZza2);
            zzbhVar.zze().zzf(i, Proxy.newProxyInstance(clsZza.getClassLoader(), new Class[]{clsZza}, new zzbd(new zzbu(zzbhVar, str, iIntValue), strZza, objZza4)));
        } catch (Exception e) {
            throw new zzs(6, 20, e);
        }
    }

    private zzbv() {
    }
}
