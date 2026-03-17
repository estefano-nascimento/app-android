package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzcv implements zzca {
    public static final zzcv zza = new zzcv();

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        int length = zznlVarArr.length;
        if (length != 2) {
            if (length != 0) {
                throw new zzs(4, 3, null);
            }
            zzbhVar.zze().zzf(i, new zzm());
            return;
        }
        Object objZza = zzbhVar.zze().zza(zznlVarArr[0]);
        if (true != (objZza instanceof String)) {
            objZza = null;
        }
        String str = (String) objZza;
        if (str == null) {
            throw new zzs(4, 5, null);
        }
        Object objZza2 = zzbhVar.zze().zza(zznlVarArr[1]);
        if (true != (objZza2 instanceof zzm)) {
            objZza2 = null;
        }
        zzm zzmVar = (zzm) objZza2;
        if (zzmVar == null) {
            throw new zzs(4, 5, null);
        }
        byte[] bArrZzd = zzar.zza(zzbhVar.zzc(), zzmVar).zzd();
        zzbhVar.zzd().zzb(str, zzek.zzh().zzi(bArrZzd, 0, bArrZzd.length));
    }

    private zzcv() {
    }
}
