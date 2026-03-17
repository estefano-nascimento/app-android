package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbo implements zzca {
    public static final zzbo zza = new zzbo();

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        if (zznlVarArr.length == 0) {
            throw new zzs(4, 3, null);
        }
        zznd zzndVarZzf = zzng.zzf();
        for (zznl zznlVar : zznlVarArr) {
            Object objZza = zzbhVar.zze().zza(zznlVar);
            if (objZza == null) {
                throw new zzs(4, 4, null);
            }
            zzne zzneVarZzf = zznf.zzf();
            if (objZza instanceof Integer) {
                zzneVarZzf.zzt(((Number) objZza).intValue());
            } else if (objZza instanceof Short) {
                zzneVarZzf.zzs(((Number) objZza).shortValue());
            } else if (objZza instanceof Byte) {
                zzneVarZzf.zze(zzfi.zzm(new byte[]{((Number) objZza).byteValue()}, 0, 1));
            } else if (objZza instanceof Long) {
                zzneVarZzf.zzu(((Number) objZza).longValue());
            } else if (objZza instanceof Double) {
                zzneVarZzf.zzq(((Number) objZza).doubleValue());
            } else if (objZza instanceof Float) {
                zzneVarZzf.zzr(((Number) objZza).floatValue());
            } else if (objZza instanceof Boolean) {
                zzneVarZzf.zzd(((Boolean) objZza).booleanValue());
            } else if (objZza instanceof Character) {
                zzneVarZzf.zzp(objZza.toString());
            } else if (objZza instanceof String) {
                zzneVarZzf.zzv((String) objZza);
            } else {
                zzneVarZzf.zzv(objZza.toString());
            }
            zzndVarZzf.zze((zznf) zzneVarZzf.zzj());
        }
        zzbi zzbiVarZze = zzbhVar.zze();
        byte[] bArrZzd = ((zzng) zzndVarZzf.zzj()).zzd();
        zzbiVarZze.zzf(i, zzek.zzh().zzi(bArrZzd, 0, bArrZzd.length));
    }

    private zzbo() {
    }
}
