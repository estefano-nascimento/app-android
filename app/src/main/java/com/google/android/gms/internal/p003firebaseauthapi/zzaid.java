package com.google.android.gms.internal.p003firebaseauthapi;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes9.dex */
final class zzaid {
    public static final /* synthetic */ int zza = 0;
    private static final Class zzb;
    private static final zzais zzc;
    private static final zzais zzd;
    private static final zzais zze;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        zzb = cls;
        zzc = zzY(false);
        zzd = zzY(true);
        zze = new zzaiu();
    }

    static Object zzB(Object obj, int i, List list, zzago zzagoVar, Object obj2, zzais zzaisVar) {
        if (zzagoVar == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = ((Integer) list.get(i3)).intValue();
                if (zzagoVar.zza()) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    obj2 = zzC(obj, i, iIntValue, obj2, zzaisVar);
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
                if (!zzagoVar.zza()) {
                    obj2 = zzC(obj, i, iIntValue2, obj2, zzaisVar);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    static Object zzC(Object obj, int i, int i2, Object obj2, zzais zzaisVar) {
        if (obj2 == null) {
            obj2 = zzaisVar.zzc(obj);
        }
        zzaisVar.zzl(obj2, i, i2);
        return obj2;
    }

    static void zzD(zzais zzaisVar, Object obj, Object obj2) {
        zzaisVar.zzo(obj, zzaisVar.zze(zzaisVar.zzd(obj), zzaisVar.zzd(obj2)));
    }

    public static void zzE(Class cls) {
        Class cls2;
        if (!zzagk.class.isAssignableFrom(cls) && (cls2 = zzb) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean zzF(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static void zzG(int i, List list, zzaft zzaftVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaftVar.zzc(i, list, z);
    }

    public static void zzH(int i, List list, zzaft zzaftVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaftVar.zze(i, list);
    }

    public static void zzI(int i, List list, zzaft zzaftVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaftVar.zzg(i, list, z);
    }

    public static void zzJ(int i, List list, zzaft zzaftVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaftVar.zzj(i, list, z);
    }

    public static void zzK(int i, List list, zzaft zzaftVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaftVar.zzl(i, list, z);
    }

    public static void zzL(int i, List list, zzaft zzaftVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaftVar.zzn(i, list, z);
    }

    public static void zzM(int i, List list, zzaft zzaftVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaftVar.zzp(i, list, z);
    }

    public static void zzN(int i, List list, zzaft zzaftVar, zzaib zzaibVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzaftVar.zzq(i, list.get(i2), zzaibVar);
        }
    }

    public static void zzO(int i, List list, zzaft zzaftVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaftVar.zzs(i, list, z);
    }

    public static void zzP(int i, List list, zzaft zzaftVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaftVar.zzu(i, list, z);
    }

    public static void zzQ(int i, List list, zzaft zzaftVar, zzaib zzaibVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzaftVar.zzv(i, list.get(i2), zzaibVar);
        }
    }

    public static void zzR(int i, List list, zzaft zzaftVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaftVar.zzx(i, list, z);
    }

    public static void zzS(int i, List list, zzaft zzaftVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaftVar.zzz(i, list, z);
    }

    public static void zzT(int i, List list, zzaft zzaftVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaftVar.zzB(i, list, z);
    }

    public static void zzU(int i, List list, zzaft zzaftVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaftVar.zzD(i, list, z);
    }

    public static void zzV(int i, List list, zzaft zzaftVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaftVar.zzG(i, list);
    }

    public static void zzW(int i, List list, zzaft zzaftVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaftVar.zzI(i, list, z);
    }

    public static void zzX(int i, List list, zzaft zzaftVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaftVar.zzK(i, list, z);
    }

    private static zzais zzY(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (zzais) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    static int zza(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzafs.zzA(i << 3) + 1);
    }

    static int zzb(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzA = size * zzafs.zzA(i << 3);
        for (int i2 = 0; i2 < list.size(); i2++) {
            int iZzd = ((zzaff) list.get(i2)).zzd();
            iZzA += zzafs.zzA(iZzd) + iZzd;
        }
        return iZzA;
    }

    static int zzc(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzd(list) + (size * zzafs.zzA(i << 3));
    }

    static int zzd(List list) {
        int size = list.size();
        int iZzx = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzagl) {
            zzagl zzaglVar = (zzagl) list;
            for (int i = 0; i < size; i++) {
                iZzx += zzafs.zzx(zzaglVar.zze(i));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                iZzx += zzafs.zzx(((Integer) list.get(i2)).intValue());
            }
        }
        return iZzx;
    }

    static int zze(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzafs.zzA(i << 3) + 4);
    }

    static int zzf(List list) {
        return list.size() * 4;
    }

    static int zzg(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzafs.zzA(i << 3) + 8);
    }

    static int zzh(List list) {
        return list.size() * 8;
    }

    static int zzi(int i, List list, zzaib zzaibVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzw = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzw += zzafs.zzw(i, (zzahp) list.get(i2), zzaibVar);
        }
        return iZzw;
    }

    static int zzj(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzk(list) + (size * zzafs.zzA(i << 3));
    }

    static int zzk(List list) {
        int size = list.size();
        int iZzx = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzagl) {
            zzagl zzaglVar = (zzagl) list;
            for (int i = 0; i < size; i++) {
                iZzx += zzafs.zzx(zzaglVar.zze(i));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                iZzx += zzafs.zzx(((Integer) list.get(i2)).intValue());
            }
        }
        return iZzx;
    }

    static int zzl(int i, List list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zzm(list) + (list.size() * zzafs.zzA(i << 3));
    }

    static int zzm(List list) {
        int size = list.size();
        int iZzB = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzahe) {
            zzahe zzaheVar = (zzahe) list;
            for (int i = 0; i < size; i++) {
                iZzB += zzafs.zzB(zzaheVar.zze(i));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                iZzB += zzafs.zzB(((Long) list.get(i2)).longValue());
            }
        }
        return iZzB;
    }

    static int zzn(int i, Object obj, zzaib zzaibVar) {
        if (!(obj instanceof zzagv)) {
            return zzafs.zzA(i << 3) + zzafs.zzy((zzahp) obj, zzaibVar);
        }
        int i2 = zzafs.zzf;
        int iZza = ((zzagv) obj).zza();
        return zzafs.zzA(i << 3) + zzafs.zzA(iZza) + iZza;
    }

    static int zzo(int i, List list, zzaib zzaibVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzA = zzafs.zzA(i << 3) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof zzagv) {
                int iZza = ((zzagv) obj).zza();
                iZzA += zzafs.zzA(iZza) + iZza;
            } else {
                iZzA += zzafs.zzy((zzahp) obj, zzaibVar);
            }
        }
        return iZzA;
    }

    static int zzp(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzq(list) + (size * zzafs.zzA(i << 3));
    }

    static int zzq(List list) {
        int size = list.size();
        int iZzA = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzagl) {
            zzagl zzaglVar = (zzagl) list;
            for (int i = 0; i < size; i++) {
                int iZze = zzaglVar.zze(i);
                iZzA += zzafs.zzA((iZze + iZze) ^ (iZze >> 31));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                iZzA += zzafs.zzA((iIntValue + iIntValue) ^ (iIntValue >> 31));
            }
        }
        return iZzA;
    }

    static int zzr(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzs(list) + (size * zzafs.zzA(i << 3));
    }

    static int zzs(List list) {
        int size = list.size();
        int iZzB = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzahe) {
            zzahe zzaheVar = (zzahe) list;
            for (int i = 0; i < size; i++) {
                long jZze = zzaheVar.zze(i);
                iZzB += zzafs.zzB((jZze + jZze) ^ (jZze >> 63));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                iZzB += zzafs.zzB((jLongValue + jLongValue) ^ (jLongValue >> 63));
            }
        }
        return iZzB;
    }

    static int zzt(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int i3 = zzafs.zzf;
        boolean z = list instanceof zzagx;
        int iZzA = zzafs.zzA(i << 3) * size;
        if (z) {
            zzagx zzagxVar = (zzagx) list;
            while (i2 < size) {
                Object objZzf = zzagxVar.zzf(i2);
                if (objZzf instanceof zzaff) {
                    int iZzd = ((zzaff) objZzf).zzd();
                    iZzA += zzafs.zzA(iZzd) + iZzd;
                } else {
                    iZzA += zzafs.zzz((String) objZzf);
                }
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof zzaff) {
                    int iZzd2 = ((zzaff) obj).zzd();
                    iZzA += zzafs.zzA(iZzd2) + iZzd2;
                } else {
                    iZzA += zzafs.zzz((String) obj);
                }
                i2++;
            }
        }
        return iZzA;
    }

    static int zzu(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzv(list) + (size * zzafs.zzA(i << 3));
    }

    static int zzv(List list) {
        int size = list.size();
        int iZzA = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzagl) {
            zzagl zzaglVar = (zzagl) list;
            for (int i = 0; i < size; i++) {
                iZzA += zzafs.zzA(zzaglVar.zze(i));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                iZzA += zzafs.zzA(((Integer) list.get(i2)).intValue());
            }
        }
        return iZzA;
    }

    static int zzw(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzx(list) + (size * zzafs.zzA(i << 3));
    }

    static int zzx(List list) {
        int size = list.size();
        int iZzB = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzahe) {
            zzahe zzaheVar = (zzahe) list;
            for (int i = 0; i < size; i++) {
                iZzB += zzafs.zzB(zzaheVar.zze(i));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                iZzB += zzafs.zzB(((Long) list.get(i2)).longValue());
            }
        }
        return iZzB;
    }

    public static zzais zzz() {
        return zzd;
    }

    public static zzais zzy() {
        return zzc;
    }

    public static zzais zzA() {
        return zze;
    }
}
