package com.google.android.recaptcha.internal;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes9.dex */
public final class zzch implements zzca {
    public static final zzch zza = new zzch();

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        if (zznlVarArr.length != 1) {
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
            zzbhVar.zze().zzf(i, field.get(null));
        } catch (Exception e) {
            throw new zzs(6, 16, e);
        }
    }

    private zzch() {
    }
}
