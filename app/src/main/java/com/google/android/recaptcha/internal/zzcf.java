package com.google.android.recaptcha.internal;

import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class zzcf implements zzca {
    public static final zzcf zza = new zzcf();

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        int length = zznlVarArr.length;
        if (length < 2) {
            throw new zzs(4, 3, null);
        }
        Class<?> clsZza = zzbhVar.zze().zza(zznlVarArr[0]);
        if (true != (clsZza instanceof Object)) {
            clsZza = null;
        }
        if (clsZza == null) {
            throw new zzs(4, 5, null);
        }
        Class<?> cls = clsZza instanceof Class ? clsZza : clsZza.getClass();
        Object objZza = zzbhVar.zze().zza(zznlVarArr[1]);
        if (true != (objZza instanceof String)) {
            objZza = null;
        }
        String str = (String) objZza;
        if (str == null) {
            throw new zzs(4, 5, null);
        }
        String strZza = zzbz.zza(this, str, zzbhVar.zza());
        if (Intrinsics.areEqual(strZza, "forName")) {
            throw new zzs(6, 48, null);
        }
        Class[] clsArrZzg = zzbhVar.zze().zzg(ArraysKt.toList(zznlVarArr).subList(2, length));
        try {
            zzbhVar.zze().zzf(i, cls.getMethod(strZza, (Class[]) Arrays.copyOf(clsArrZzg, clsArrZzg.length)));
        } catch (Exception e) {
            throw new zzs(6, 13, e);
        }
    }

    private zzcf() {
    }
}
