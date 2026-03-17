package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzcu implements zzca {
    public static final zzcu zza = new zzcu();

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        if (zznlVarArr.length != 2) {
            throw new zzs(4, 3, null);
        }
        Object objZza = zzbhVar.zze().zza(zznlVarArr[0]);
        if (true != (objZza instanceof int[])) {
            objZza = null;
        }
        int[] iArr = (int[]) objZza;
        if (iArr == null) {
            throw new zzs(4, 5, null);
        }
        Object objZza2 = zzbhVar.zze().zza(zznlVarArr[1]);
        if (true != (objZza2 instanceof String)) {
            objZza2 = null;
        }
        String str = (String) objZza2;
        if (str == null) {
            throw new zzs(4, 5, null);
        }
        zzbi zzbiVarZze = zzbhVar.zze();
        StringBuilder sb = new StringBuilder();
        try {
            for (int i2 : iArr) {
                sb.append(str.charAt(i2));
            }
            zzbiVarZze.zzf(i, sb.toString());
        } catch (Exception e) {
            throw new zzs(4, 22, e);
        }
    }

    private zzcu() {
    }
}
