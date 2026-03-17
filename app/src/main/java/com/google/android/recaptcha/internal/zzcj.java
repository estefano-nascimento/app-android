package com.google.android.recaptcha.internal;

import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.collections.ArraysKt;

/* JADX INFO: loaded from: classes9.dex */
public final class zzcj implements zzca {
    public static final zzcj zza = new zzcj();

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        int length = zznlVarArr.length;
        if (length == 0) {
            throw new zzs(4, 3, null);
        }
        Object objZza = zzbhVar.zze().zza(zznlVarArr[0]);
        if (true != (objZza instanceof Method)) {
            objZza = null;
        }
        Method method = (Method) objZza;
        if (method == null) {
            throw new zzs(4, 5, null);
        }
        Object[] objArrZzh = zzbhVar.zze().zzh(ArraysKt.toList(zznlVarArr).subList(1, length));
        try {
            zzbhVar.zze().zzf(i, method.invoke(null, Arrays.copyOf(objArrZzh, objArrZzh.length)));
        } catch (Exception e) {
            throw new zzs(6, 15, e);
        }
    }

    private zzcj() {
    }
}
