package com.google.android.recaptcha.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbn implements zzca {
    public static final zzbn zza = new zzbn();

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        if (zznlVarArr.length != 3) {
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
        if (iIntValue == 0) {
            throw new zzs(4, 6, null);
        }
        Object objZza2 = zzbhVar.zze().zza(zznlVarArr[1]);
        if (true != (objZza2 instanceof Object)) {
            objZza2 = null;
        }
        if (objZza2 == null) {
            throw new zzs(4, 5, null);
        }
        Object objZza3 = zzbhVar.zze().zza(zznlVarArr[2]);
        if (true != (objZza3 instanceof Object)) {
            objZza3 = null;
        }
        if (objZza3 == null) {
            throw new zzs(4, 5, null);
        }
        if (Intrinsics.areEqual(objZza2, objZza3)) {
            zzbhVar.zzi(zzbhVar.zzb() + iIntValue);
        }
    }

    private zzbn() {
    }
}
