package com.google.android.recaptcha.internal;

import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbw implements zzca {
    public static final zzbw zza = new zzbw();

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        int length = zznlVarArr.length;
        if (length != 4 && length != 5) {
            throw new zzs(4, 3, null);
        }
        Object objZza = zzbhVar.zze().zza(zznlVarArr[0]);
        if (true != (objZza instanceof Integer)) {
            objZza = null;
        }
        Integer num = (Integer) objZza;
        if (num == null) {
            throw new zzs(4, 5, null);
        }
        int iIntValue = num.intValue();
        Object objZza2 = zzbhVar.zze().zza(zznlVarArr[1]);
        if (true != (objZza2 instanceof Integer)) {
            objZza2 = null;
        }
        Integer num2 = (Integer) objZza2;
        if (num2 == null) {
            throw new zzs(4, 5, null);
        }
        int iIntValue2 = num2.intValue();
        Object objZza3 = zzbhVar.zze().zza(zznlVarArr[2]);
        if (true != (objZza3 instanceof String)) {
            objZza3 = null;
        }
        String str = (String) objZza3;
        if (str == null) {
            throw new zzs(4, 5, null);
        }
        String strZza = zzbz.zza(this, str, zzbhVar.zza());
        Object objZza4 = zzbhVar.zze().zza(zznlVarArr[3]);
        if (true != (objZza4 instanceof String)) {
            objZza4 = null;
        }
        String str2 = (String) objZza4;
        if (str2 == null) {
            throw new zzs(4, 5, null);
        }
        String strZza2 = zzbz.zza(this, str2, zzbhVar.zza());
        Object objZza5 = length == 5 ? zzbhVar.zze().zza(zznlVarArr[4]) : null;
        zzbe zzbeVar = new zzbe(iIntValue2);
        try {
            Class clsZza = zzbg.zza(strZza);
            zzbhVar.zze().zzf(iIntValue, Proxy.newProxyInstance(clsZza.getClassLoader(), new Class[]{clsZza}, new zzbf(zzbeVar, strZza2, objZza5)));
            zzbhVar.zze().zzf(i, zzbeVar);
        } catch (Exception e) {
            throw new zzs(6, 20, e);
        }
    }

    private zzbw() {
    }
}
