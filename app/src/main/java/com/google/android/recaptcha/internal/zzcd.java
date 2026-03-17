package com.google.android.recaptcha.internal;

import java.util.Arrays;
import kotlin.collections.ArraysKt;

/* JADX INFO: loaded from: classes9.dex */
public final class zzcd implements zzca {
    public static final zzcd zza = new zzcd();

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        int length = zznlVarArr.length;
        if (length == 0) {
            throw new zzs(4, 3, null);
        }
        Object objZza = zzbhVar.zze().zza(zznlVarArr[0]);
        if (true != (objZza instanceof Class)) {
            objZza = null;
        }
        Class cls = (Class) objZza;
        if (cls == null) {
            throw new zzs(4, 5, null);
        }
        Class[] clsArrZzg = zzbhVar.zze().zzg(ArraysKt.toList(zznlVarArr).subList(1, length));
        try {
            zzbhVar.zze().zzf(i, cls.getConstructor((Class[]) Arrays.copyOf(clsArrZzg, clsArrZzg.length)));
        } catch (Exception e) {
            throw new zzs(6, 9, e);
        }
    }

    private zzcd() {
    }
}
