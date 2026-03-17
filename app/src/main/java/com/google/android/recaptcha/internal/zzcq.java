package com.google.android.recaptcha.internal;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes9.dex */
public final class zzcq implements zzca {
    public static final zzcq zza = new zzcq();

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        if (zznlVarArr.length != 3) {
            throw new zzs(4, 3, null);
        }
        Object objZza = zzbhVar.zze().zza(zznlVarArr[0]);
        if (true != (objZza instanceof Field)) {
            objZza = null;
        }
        Field field = (Field) objZza;
        if (field == null) {
            throw new zzs(4, 5, null);
        }
        try {
            field.set(zzbhVar.zze().zza(zznlVarArr[1]), zzbhVar.zze().zza(zznlVarArr[2]));
        } catch (Exception e) {
            throw new zzs(6, 11, e);
        }
    }

    private zzcq() {
    }
}
