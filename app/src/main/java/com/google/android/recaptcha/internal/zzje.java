package com.google.android.recaptcha.internal;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
final class zzje {
    public static final /* synthetic */ int zza = 0;
    private static final Class zzb;
    private static final zzjw zzc;
    private static final zzjw zzd;

    static {
        Class<?> cls;
        Class<?> cls2;
        zzjw zzjwVar = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        zzb = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                zzjwVar = (zzjw) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused3) {
            }
        }
        zzc = zzjwVar;
        zzd = new zzjy();
    }

    static Object zzA(Object obj, int i, List list, zzhj zzhjVar, Object obj2, zzjw zzjwVar) {
        if (zzhjVar == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = ((Integer) list.get(i3)).intValue();
                if (zzhjVar.zza(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    obj2 = zzB(obj, i, iIntValue, obj2, zzjwVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
                return obj2;
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Integer) it.next()).intValue();
                if (!zzhjVar.zza(iIntValue2)) {
                    obj2 = zzB(obj, i, iIntValue2, obj2, zzjwVar);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    static Object zzB(Object obj, int i, int i2, Object obj2, zzjw zzjwVar) {
        if (obj2 == null) {
            obj2 = zzjwVar.zzc(obj);
        }
        zzjwVar.zzl(obj2, i, i2);
        return obj2;
    }

    static void zzC(zzgr zzgrVar, Object obj, Object obj2) {
        zzgv zzgvVarZzb = zzgrVar.zzb(obj2);
        if (zzgvVarZzb.zza.isEmpty()) {
            return;
        }
        zzgrVar.zzc(obj).zzh(zzgvVarZzb);
    }

    static void zzD(zzjw zzjwVar, Object obj, Object obj2) {
        zzjwVar.zzo(obj, zzjwVar.zze(zzjwVar.zzd(obj), zzjwVar.zzd(obj2)));
    }

    public static void zzE(Class cls) {
        Class cls2;
        if (!zzhf.class.isAssignableFrom(cls) && (cls2 = zzb) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zzF(int i, List list, zzko zzkoVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkoVar.zzc(i, list, z);
    }

    public static void zzG(int i, List list, zzko zzkoVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkoVar.zze(i, list);
    }

    public static void zzH(int i, List list, zzko zzkoVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkoVar.zzg(i, list, z);
    }

    public static void zzI(int i, List list, zzko zzkoVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkoVar.zzj(i, list, z);
    }

    public static void zzJ(int i, List list, zzko zzkoVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkoVar.zzl(i, list, z);
    }

    public static void zzK(int i, List list, zzko zzkoVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkoVar.zzn(i, list, z);
    }

    public static void zzL(int i, List list, zzko zzkoVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkoVar.zzp(i, list, z);
    }

    public static void zzM(int i, List list, zzko zzkoVar, zzjc zzjcVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((zzfu) zzkoVar).zzq(i, list.get(i2), zzjcVar);
        }
    }

    public static void zzN(int i, List list, zzko zzkoVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkoVar.zzs(i, list, z);
    }

    public static void zzO(int i, List list, zzko zzkoVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkoVar.zzu(i, list, z);
    }

    public static void zzP(int i, List list, zzko zzkoVar, zzjc zzjcVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((zzfu) zzkoVar).zzv(i, list.get(i2), zzjcVar);
        }
    }

    public static void zzQ(int i, List list, zzko zzkoVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkoVar.zzy(i, list, z);
    }

    public static void zzR(int i, List list, zzko zzkoVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkoVar.zzA(i, list, z);
    }

    public static void zzS(int i, List list, zzko zzkoVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkoVar.zzC(i, list, z);
    }

    public static void zzT(int i, List list, zzko zzkoVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkoVar.zzE(i, list, z);
    }

    public static void zzU(int i, List list, zzko zzkoVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkoVar.zzH(i, list);
    }

    public static void zzV(int i, List list, zzko zzkoVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkoVar.zzJ(i, list, z);
    }

    public static void zzW(int i, List list, zzko zzkoVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkoVar.zzL(i, list, z);
    }

    static boolean zzX(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static int zza(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzft.zzy(i << 3) + 1);
    }

    static int zzb(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzy = size * zzft.zzy(i << 3);
        for (int i2 = 0; i2 < list.size(); i2++) {
            int iZzd = ((zzfi) list.get(i2)).zzd();
            iZzy += zzft.zzy(iZzd) + iZzd;
        }
        return iZzy;
    }

    static int zzc(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzd(list) + (size * zzft.zzy(i << 3));
    }

    static int zzd(List list) {
        int size = list.size();
        int iZzu = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhg) {
            zzhg zzhgVar = (zzhg) list;
            for (int i = 0; i < size; i++) {
                iZzu += zzft.zzu(zzhgVar.zze(i));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                iZzu += zzft.zzu(((Integer) list.get(i2)).intValue());
            }
        }
        return iZzu;
    }

    static int zze(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzft.zzy(i << 3) + 4);
    }

    static int zzf(List list) {
        return list.size() * 4;
    }

    static int zzg(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzft.zzy(i << 3) + 8);
    }

    static int zzh(List list) {
        return list.size() * 8;
    }

    static int zzi(int i, List list, zzjc zzjcVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzt = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzt += zzft.zzt(i, (zzip) list.get(i2), zzjcVar);
        }
        return iZzt;
    }

    static int zzj(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzk(list) + (size * zzft.zzy(i << 3));
    }

    static int zzk(List list) {
        int size = list.size();
        int iZzu = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhg) {
            zzhg zzhgVar = (zzhg) list;
            for (int i = 0; i < size; i++) {
                iZzu += zzft.zzu(zzhgVar.zze(i));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                iZzu += zzft.zzu(((Integer) list.get(i2)).intValue());
            }
        }
        return iZzu;
    }

    static int zzl(int i, List list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zzm(list) + (list.size() * zzft.zzy(i << 3));
    }

    static int zzm(List list) {
        int size = list.size();
        int iZzz = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzie) {
            zzie zzieVar = (zzie) list;
            for (int i = 0; i < size; i++) {
                iZzz += zzft.zzz(zzieVar.zze(i));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                iZzz += zzft.zzz(((Long) list.get(i2)).longValue());
            }
        }
        return iZzz;
    }

    static int zzn(int i, Object obj, zzjc zzjcVar) {
        if (!(obj instanceof zzhv)) {
            return zzft.zzy(i << 3) + zzft.zzw((zzip) obj, zzjcVar);
        }
        int iZza = ((zzhv) obj).zza();
        return zzft.zzy(i << 3) + zzft.zzy(iZza) + iZza;
    }

    static int zzo(int i, List list, zzjc zzjcVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzy = zzft.zzy(i << 3) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof zzhv) {
                int iZza = ((zzhv) obj).zza();
                iZzy += zzft.zzy(iZza) + iZza;
            } else {
                iZzy += zzft.zzw((zzip) obj, zzjcVar);
            }
        }
        return iZzy;
    }

    static int zzp(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzq(list) + (size * zzft.zzy(i << 3));
    }

    static int zzq(List list) {
        int size = list.size();
        int iZzy = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhg) {
            zzhg zzhgVar = (zzhg) list;
            for (int i = 0; i < size; i++) {
                int iZze = zzhgVar.zze(i);
                iZzy += zzft.zzy((iZze + iZze) ^ (iZze >> 31));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                iZzy += zzft.zzy((iIntValue + iIntValue) ^ (iIntValue >> 31));
            }
        }
        return iZzy;
    }

    static int zzr(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzs(list) + (size * zzft.zzy(i << 3));
    }

    static int zzs(List list) {
        int size = list.size();
        int iZzz = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzie) {
            zzie zzieVar = (zzie) list;
            for (int i = 0; i < size; i++) {
                long jZze = zzieVar.zze(i);
                iZzz += zzft.zzz((jZze + jZze) ^ (jZze >> 63));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                iZzz += zzft.zzz((jLongValue + jLongValue) ^ (jLongValue >> 63));
            }
        }
        return iZzz;
    }

    static int zzt(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        boolean z = list instanceof zzhx;
        int iZzy = zzft.zzy(i << 3) * size;
        if (z) {
            zzhx zzhxVar = (zzhx) list;
            while (i2 < size) {
                Object objZzf = zzhxVar.zzf(i2);
                if (objZzf instanceof zzfi) {
                    int iZzd = ((zzfi) objZzf).zzd();
                    iZzy += zzft.zzy(iZzd) + iZzd;
                } else {
                    iZzy += zzft.zzx((String) objZzf);
                }
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof zzfi) {
                    int iZzd2 = ((zzfi) obj).zzd();
                    iZzy += zzft.zzy(iZzd2) + iZzd2;
                } else {
                    iZzy += zzft.zzx((String) obj);
                }
                i2++;
            }
        }
        return iZzy;
    }

    static int zzu(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzv(list) + (size * zzft.zzy(i << 3));
    }

    static int zzv(List list) {
        int size = list.size();
        int iZzy = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhg) {
            zzhg zzhgVar = (zzhg) list;
            for (int i = 0; i < size; i++) {
                iZzy += zzft.zzy(zzhgVar.zze(i));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                iZzy += zzft.zzy(((Integer) list.get(i2)).intValue());
            }
        }
        return iZzy;
    }

    static int zzw(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzx(list) + (size * zzft.zzy(i << 3));
    }

    static int zzx(List list) {
        int size = list.size();
        int iZzz = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzie) {
            zzie zzieVar = (zzie) list;
            for (int i = 0; i < size; i++) {
                iZzz += zzft.zzz(zzieVar.zze(i));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                iZzz += zzft.zzz(((Long) list.get(i2)).longValue());
            }
        }
        return iZzz;
    }

    public static zzjw zzz() {
        return zzd;
    }

    public static zzjw zzy() {
        return zzc;
    }
}
