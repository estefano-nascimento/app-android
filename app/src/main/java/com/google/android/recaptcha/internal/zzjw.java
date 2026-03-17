package com.google.android.recaptcha.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
abstract class zzjw {
    abstract int zza(Object obj);

    abstract int zzb(Object obj);

    abstract Object zzc(Object obj);

    abstract Object zzd(Object obj);

    abstract Object zze(Object obj, Object obj2);

    abstract Object zzf();

    abstract Object zzg(Object obj);

    abstract void zzh(Object obj, int i, int i2);

    abstract void zzi(Object obj, int i, long j);

    abstract void zzj(Object obj, int i, Object obj2);

    abstract void zzk(Object obj, int i, zzfi zzfiVar);

    abstract void zzl(Object obj, int i, long j);

    abstract void zzm(Object obj);

    abstract void zzn(Object obj, Object obj2);

    abstract void zzo(Object obj, Object obj2);

    abstract void zzp(Object obj, zzko zzkoVar) throws IOException;

    abstract void zzq(Object obj, zzko zzkoVar) throws IOException;

    abstract boolean zzs(zzjb zzjbVar);

    final boolean zzr(Object obj, zzjb zzjbVar) throws IOException {
        int iZzd = zzjbVar.zzd();
        int i = iZzd >>> 3;
        int i2 = iZzd & 7;
        if (i2 == 0) {
            zzl(obj, i, zzjbVar.zzl());
            return true;
        }
        if (i2 == 1) {
            zzi(obj, i, zzjbVar.zzk());
            return true;
        }
        if (i2 == 2) {
            zzk(obj, i, zzjbVar.zzp());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw zzhp.zza();
            }
            zzh(obj, i, zzjbVar.zzf());
            return true;
        }
        Object objZzf = zzf();
        while (zzjbVar.zzc() != Integer.MAX_VALUE && zzr(objZzf, zzjbVar)) {
        }
        if ((4 | (i << 3)) != zzjbVar.zzd()) {
            throw zzhp.zzb();
        }
        zzg(objZzf);
        zzj(obj, i, objZzf);
        return true;
    }

    zzjw() {
    }
}
