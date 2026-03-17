package com.google.android.recaptcha.internal;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class zzgs extends zzgr {
    @Override // com.google.android.recaptcha.internal.zzgr
    final int zza(Map.Entry entry) {
        return ((zzhc) entry.getKey()).zza;
    }

    @Override // com.google.android.recaptcha.internal.zzgr
    final zzgv zzb(Object obj) {
        return ((zzhb) obj).zzb;
    }

    @Override // com.google.android.recaptcha.internal.zzgr
    final zzgv zzc(Object obj) {
        return ((zzhb) obj).zzi();
    }

    @Override // com.google.android.recaptcha.internal.zzgr
    final Object zzd(zzgq zzgqVar, zzip zzipVar, int i) {
        return zzgqVar.zza(zzipVar, i);
    }

    @Override // com.google.android.recaptcha.internal.zzgr
    final Object zze(Object obj, zzjb zzjbVar, Object obj2, zzgq zzgqVar, zzgv zzgvVar, Object obj3, zzjw zzjwVar) throws IOException {
        Object objZze;
        zzhd zzhdVar = (zzhd) obj2;
        Object objZzk = null;
        if (zzhdVar.zzb.zzb == zzkm.ENUM) {
            zzjbVar.zzg();
            throw null;
        }
        switch (zzhdVar.zzb.zzb) {
            case DOUBLE:
                objZzk = Double.valueOf(zzjbVar.zza());
                break;
            case FLOAT:
                objZzk = Float.valueOf(zzjbVar.zzb());
                break;
            case INT64:
                objZzk = Long.valueOf(zzjbVar.zzl());
                break;
            case UINT64:
                objZzk = Long.valueOf(zzjbVar.zzo());
                break;
            case INT32:
                objZzk = Integer.valueOf(zzjbVar.zzg());
                break;
            case FIXED64:
                objZzk = Long.valueOf(zzjbVar.zzk());
                break;
            case FIXED32:
                objZzk = Integer.valueOf(zzjbVar.zzf());
                break;
            case BOOL:
                objZzk = Boolean.valueOf(zzjbVar.zzN());
                break;
            case STRING:
                objZzk = zzjbVar.zzr();
                break;
            case GROUP:
                Object objZze2 = zzgvVar.zze(zzhdVar.zzb);
                if (!(objZze2 instanceof zzhf)) {
                    throw null;
                }
                zzjc zzjcVarZzb = zziy.zza().zzb(objZze2.getClass());
                if (!((zzhf) objZze2).zzF()) {
                    Object objZze3 = zzjcVarZzb.zze();
                    zzjcVarZzb.zzg(objZze3, objZze2);
                    zzgvVar.zzi(zzhdVar.zzb, objZze3);
                    objZze2 = objZze3;
                }
                zzjbVar.zzt(objZze2, zzjcVarZzb, zzgqVar);
                return obj3;
            case MESSAGE:
                Object objZze4 = zzgvVar.zze(zzhdVar.zzb);
                if (!(objZze4 instanceof zzhf)) {
                    throw null;
                }
                zzjc zzjcVarZzb2 = zziy.zza().zzb(objZze4.getClass());
                if (!((zzhf) objZze4).zzF()) {
                    Object objZze5 = zzjcVarZzb2.zze();
                    zzjcVarZzb2.zzg(objZze5, objZze4);
                    zzgvVar.zzi(zzhdVar.zzb, objZze5);
                    objZze4 = objZze5;
                }
                zzjbVar.zzu(objZze4, zzjcVarZzb2, zzgqVar);
                return obj3;
            case BYTES:
                objZzk = zzjbVar.zzp();
                break;
            case UINT32:
                objZzk = Integer.valueOf(zzjbVar.zzj());
                break;
            case ENUM:
                throw new IllegalStateException("Shouldn't reach here.");
            case SFIXED32:
                objZzk = Integer.valueOf(zzjbVar.zzh());
                break;
            case SFIXED64:
                objZzk = Long.valueOf(zzjbVar.zzm());
                break;
            case SINT32:
                objZzk = Integer.valueOf(zzjbVar.zzi());
                break;
            case SINT64:
                objZzk = Long.valueOf(zzjbVar.zzn());
                break;
        }
        int iOrdinal = zzhdVar.zzb.zzb.ordinal();
        if ((iOrdinal == 9 || iOrdinal == 10) && (objZze = zzgvVar.zze(zzhdVar.zzb)) != null) {
            objZzk = ((zzip) objZze).zzW().zzc((zzip) objZzk).zzk();
        }
        zzgvVar.zzi(zzhdVar.zzb, objZzk);
        return obj3;
    }

    @Override // com.google.android.recaptcha.internal.zzgr
    final void zzf(Object obj) {
        ((zzhb) obj).zzb.zzg();
    }

    @Override // com.google.android.recaptcha.internal.zzgr
    final void zzg(zzjb zzjbVar, Object obj, zzgq zzgqVar, zzgv zzgvVar) throws IOException {
        throw null;
    }

    @Override // com.google.android.recaptcha.internal.zzgr
    final void zzh(zzfi zzfiVar, Object obj, zzgq zzgqVar, zzgv zzgvVar) throws IOException {
        throw null;
    }

    @Override // com.google.android.recaptcha.internal.zzgr
    final void zzi(zzko zzkoVar, Map.Entry entry) throws IOException {
        zzhc zzhcVar = (zzhc) entry.getKey();
        switch (zzhcVar.zzb) {
            case DOUBLE:
                zzkoVar.zzf(zzhcVar.zza, ((Double) entry.getValue()).doubleValue());
                break;
            case FLOAT:
                zzkoVar.zzo(zzhcVar.zza, ((Float) entry.getValue()).floatValue());
                break;
            case INT64:
                zzkoVar.zzt(zzhcVar.zza, ((Long) entry.getValue()).longValue());
                break;
            case UINT64:
                zzkoVar.zzK(zzhcVar.zza, ((Long) entry.getValue()).longValue());
                break;
            case INT32:
                zzkoVar.zzr(zzhcVar.zza, ((Integer) entry.getValue()).intValue());
                break;
            case FIXED64:
                zzkoVar.zzm(zzhcVar.zza, ((Long) entry.getValue()).longValue());
                break;
            case FIXED32:
                zzkoVar.zzk(zzhcVar.zza, ((Integer) entry.getValue()).intValue());
                break;
            case BOOL:
                zzkoVar.zzb(zzhcVar.zza, ((Boolean) entry.getValue()).booleanValue());
                break;
            case STRING:
                zzkoVar.zzG(zzhcVar.zza, (String) entry.getValue());
                break;
            case GROUP:
                zzkoVar.zzq(zzhcVar.zza, entry.getValue(), zziy.zza().zzb(entry.getValue().getClass()));
                break;
            case MESSAGE:
                zzkoVar.zzv(zzhcVar.zza, entry.getValue(), zziy.zza().zzb(entry.getValue().getClass()));
                break;
            case BYTES:
                zzkoVar.zzd(zzhcVar.zza, (zzfi) entry.getValue());
                break;
            case UINT32:
                zzkoVar.zzI(zzhcVar.zza, ((Integer) entry.getValue()).intValue());
                break;
            case ENUM:
                zzkoVar.zzr(zzhcVar.zza, ((Integer) entry.getValue()).intValue());
                break;
            case SFIXED32:
                zzkoVar.zzx(zzhcVar.zza, ((Integer) entry.getValue()).intValue());
                break;
            case SFIXED64:
                zzkoVar.zzz(zzhcVar.zza, ((Long) entry.getValue()).longValue());
                break;
            case SINT32:
                zzkoVar.zzB(zzhcVar.zza, ((Integer) entry.getValue()).intValue());
                break;
            case SINT64:
                zzkoVar.zzD(zzhcVar.zza, ((Long) entry.getValue()).longValue());
                break;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzgr
    final boolean zzj(zzip zzipVar) {
        return zzipVar instanceof zzhb;
    }

    zzgs() {
    }
}
