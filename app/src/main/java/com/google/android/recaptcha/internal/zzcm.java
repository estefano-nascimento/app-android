package com.google.android.recaptcha.internal;

import java.lang.reflect.Constructor;
import java.util.Arrays;
import kotlin.collections.ArraysKt;

/* JADX INFO: loaded from: classes9.dex */
public final class zzcm implements zzca {
    public static final zzcm zza = new zzcm();

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        int length = zznlVarArr.length;
        if (length == 0) {
            throw new zzs(4, 3, null);
        }
        Constructor<?> constructorZza = zzbhVar.zze().zza(zznlVarArr[0]);
        if (true != (constructorZza instanceof Object)) {
            constructorZza = null;
        }
        if (constructorZza == null) {
            throw new zzs(4, 5, null);
        }
        Constructor<?> constructor = constructorZza instanceof Constructor ? constructorZza : constructorZza.getClass().getConstructor(new Class[0]);
        Object[] objArrZzh = zzbhVar.zze().zzh(ArraysKt.toList(zznlVarArr).subList(1, length));
        try {
            zzbhVar.zze().zzf(i, constructor.newInstance(Arrays.copyOf(objArrZzh, objArrZzh.length)));
        } catch (Exception e) {
            throw new zzs(6, 14, e);
        }
    }

    private zzcm() {
    }
}
