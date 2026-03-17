package com.google.android.recaptcha.internal;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes5.dex */
final class zzis<T> implements zzjc<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzkg.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzip zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzid zzm;
    private final zzjw zzn;
    private final zzgr zzo;
    private final int zzp;
    private final zziv zzq;
    private final zzik zzr;

    private static long zzA(Object obj, long j) {
        return ((Long) zzkg.zzf(obj, j)).longValue();
    }

    private final zzhj zzB(int i) {
        int i2 = i / 3;
        return (zzhj) this.zzd[i2 + i2 + 1];
    }

    private final zzjc zzC(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzjc zzjcVar = (zzjc) this.zzd[i3];
        if (zzjcVar != null) {
            return zzjcVar;
        }
        zzjc zzjcVarZzb = zziy.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzjcVarZzb;
        return zzjcVarZzb;
    }

    private final Object zzD(Object obj, int i, Object obj2, zzjw zzjwVar, Object obj3) {
        int i2 = this.zzc[i];
        Object objZzf = zzkg.zzf(obj, zzz(i) & 1048575);
        if (objZzf == null || zzB(i) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzE(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final Object zzF(Object obj, int i) {
        zzjc zzjcVarZzC = zzC(i);
        int iZzz = zzz(i);
        if (!zzT(obj, i)) {
            return zzjcVarZzC.zze();
        }
        Object object = zzb.getObject(obj, 1048575 & iZzz);
        if (zzW(object)) {
            return object;
        }
        Object objZze = zzjcVarZzC.zze();
        if (object != null) {
            zzjcVarZzC.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzG(Object obj, int i, int i2) {
        zzjc zzjcVarZzC = zzC(i2);
        if (!zzX(obj, i, i2)) {
            return zzjcVarZzC.zze();
        }
        Object object = zzb.getObject(obj, zzz(i2) & 1048575);
        if (zzW(object)) {
            return object;
        }
        Object objZze = zzjcVarZzC.zze();
        if (object != null) {
            zzjcVarZzC.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzH(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString());
        }
    }

    private static void zzI(Object obj) {
        if (!zzW(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(String.valueOf(obj))));
        }
    }

    private final void zzJ(Object obj, Object obj2, int i) {
        if (zzT(obj2, i)) {
            int iZzz = zzz(i);
            Unsafe unsafe = zzb;
            long j = iZzz & 1048575;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i2 = this.zzc[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder("Source subfield ");
                sb.append(i2);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            zzjc zzjcVarZzC = zzC(i);
            if (!zzT(obj, i)) {
                if (zzW(object)) {
                    Object objZze = zzjcVarZzC.zze();
                    zzjcVarZzC.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzM(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzW(object2)) {
                Object objZze2 = zzjcVarZzC.zze();
                zzjcVarZzC.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzjcVarZzC.zzg(object2, object);
        }
    }

    private final void zzK(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzX(obj2, i2, i)) {
            int iZzz = zzz(i);
            Unsafe unsafe = zzb;
            long j = iZzz & 1048575;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i3 = this.zzc[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder("Source subfield ");
                sb.append(i3);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            zzjc zzjcVarZzC = zzC(i);
            if (!zzX(obj, i2, i)) {
                if (zzW(object)) {
                    Object objZze = zzjcVarZzC.zze();
                    zzjcVarZzC.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzN(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzW(object2)) {
                Object objZze2 = zzjcVarZzC.zze();
                zzjcVarZzC.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzjcVarZzC.zzg(object2, object);
        }
    }

    private final void zzL(Object obj, int i, zzjb zzjbVar) throws IOException {
        if (zzS(i)) {
            zzkg.zzs(obj, i & 1048575, zzjbVar.zzs());
        } else if (this.zzi) {
            zzkg.zzs(obj, i & 1048575, zzjbVar.zzr());
        } else {
            zzkg.zzs(obj, i & 1048575, zzjbVar.zzp());
        }
    }

    private final void zzM(Object obj, int i) {
        int iZzw = zzw(i);
        long j = 1048575 & iZzw;
        if (j == 1048575) {
            return;
        }
        zzkg.zzq(obj, j, (1 << (iZzw >>> 20)) | zzkg.zzc(obj, j));
    }

    private final void zzN(Object obj, int i, int i2) {
        zzkg.zzq(obj, zzw(i2) & 1048575, i);
    }

    private final void zzO(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzz(i) & 1048575, obj2);
        zzM(obj, i);
    }

    private final void zzP(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzz(i2) & 1048575, obj2);
        zzN(obj, i, i2);
    }

    private final void zzQ(zzko zzkoVar, int i, Object obj, int i2) throws IOException {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private final boolean zzR(Object obj, Object obj2, int i) {
        return zzT(obj, i) == zzT(obj2, i);
    }

    private static boolean zzS(int i) {
        return (i & 536870912) != 0;
    }

    private final boolean zzT(Object obj, int i) {
        int iZzw = zzw(i);
        long j = iZzw & 1048575;
        if (j != 1048575) {
            return (zzkg.zzc(obj, j) & (1 << (iZzw >>> 20))) != 0;
        }
        int iZzz = zzz(i);
        long j2 = iZzz & 1048575;
        switch (zzy(iZzz)) {
            case 0:
                return Double.doubleToRawLongBits(zzkg.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzkg.zzb(obj, j2)) != 0;
            case 2:
                return zzkg.zzd(obj, j2) != 0;
            case 3:
                return zzkg.zzd(obj, j2) != 0;
            case 4:
                return zzkg.zzc(obj, j2) != 0;
            case 5:
                return zzkg.zzd(obj, j2) != 0;
            case 6:
                return zzkg.zzc(obj, j2) != 0;
            case 7:
                return zzkg.zzw(obj, j2);
            case 8:
                Object objZzf = zzkg.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzfi) {
                    return !zzfi.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzkg.zzf(obj, j2) != null;
            case 10:
                return !zzfi.zzb.equals(zzkg.zzf(obj, j2));
            case 11:
                return zzkg.zzc(obj, j2) != 0;
            case 12:
                return zzkg.zzc(obj, j2) != 0;
            case 13:
                return zzkg.zzc(obj, j2) != 0;
            case 14:
                return zzkg.zzd(obj, j2) != 0;
            case 15:
                return zzkg.zzc(obj, j2) != 0;
            case 16:
                return zzkg.zzd(obj, j2) != 0;
            case 17:
                return zzkg.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzU(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzT(obj, i) : (i3 & i4) != 0;
    }

    private static boolean zzV(Object obj, int i, zzjc zzjcVar) {
        return zzjcVar.zzl(zzkg.zzf(obj, i & 1048575));
    }

    private static boolean zzW(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzhf) {
            return ((zzhf) obj).zzF();
        }
        return true;
    }

    private final boolean zzX(Object obj, int i, int i2) {
        return zzkg.zzc(obj, (long) (zzw(i2) & 1048575)) == i;
    }

    private static boolean zzY(Object obj, long j) {
        return ((Boolean) zzkg.zzf(obj, j)).booleanValue();
    }

    private static final void zzZ(int i, Object obj, zzko zzkoVar) throws IOException {
        if (obj instanceof String) {
            zzkoVar.zzG(i, (String) obj);
        } else {
            zzkoVar.zzd(i, (zzfi) obj);
        }
    }

    static zzjx zzd(Object obj) {
        zzhf zzhfVar = (zzhf) obj;
        zzjx zzjxVar = zzhfVar.zzc;
        if (zzjxVar != zzjx.zzc()) {
            return zzjxVar;
        }
        zzjx zzjxVarZzf = zzjx.zzf();
        zzhfVar.zzc = zzjxVarZzf;
        return zzjxVarZzf;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x026d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static com.google.android.recaptcha.internal.zzis zzm(java.lang.Class r32, com.google.android.recaptcha.internal.zzim r33, com.google.android.recaptcha.internal.zziv r34, com.google.android.recaptcha.internal.zzid r35, com.google.android.recaptcha.internal.zzjw r36, com.google.android.recaptcha.internal.zzgr r37, com.google.android.recaptcha.internal.zzik r38) {
        /*
            Method dump skipped, instruction units count: 995
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzis.zzm(java.lang.Class, com.google.android.recaptcha.internal.zzim, com.google.android.recaptcha.internal.zziv, com.google.android.recaptcha.internal.zzid, com.google.android.recaptcha.internal.zzjw, com.google.android.recaptcha.internal.zzgr, com.google.android.recaptcha.internal.zzik):com.google.android.recaptcha.internal.zzis");
    }

    private static double zzn(Object obj, long j) {
        return ((Double) zzkg.zzf(obj, j)).doubleValue();
    }

    private static float zzo(Object obj, long j) {
        return ((Float) zzkg.zzf(obj, j)).floatValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int zzp(Object obj) {
        int i;
        int iZzy;
        int iZzy2;
        int iZzz;
        int iZzy3;
        int iZzy4;
        int iZzy5;
        int iZzy6;
        int iZzt;
        boolean z;
        int iZzc;
        int iZzh;
        int iZzy7;
        int iZzy8;
        int iZzy9;
        int iZzy10;
        int iZzy11;
        int iZzy12;
        int iZzy13;
        Unsafe unsafe = zzb;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int iZzy14 = 0;
        int i5 = 0;
        while (i4 < this.zzc.length) {
            int iZzz2 = zzz(i4);
            int[] iArr = this.zzc;
            int i6 = iArr[i4];
            int iZzy15 = zzy(iZzz2);
            if (iZzy15 <= 17) {
                int i7 = iArr[i4 + 2];
                int i8 = i7 & i2;
                if (i8 != i3) {
                    i5 = unsafe.getInt(obj, i8);
                    i3 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            long j = iZzz2 & i2;
            switch (iZzy15) {
                case 0:
                    if ((i5 & i) != 0) {
                        iZzy = zzft.zzy(i6 << 3);
                        iZzy4 = iZzy + 8;
                        iZzy14 += iZzy4;
                    }
                    break;
                case 1:
                    if ((i5 & i) != 0) {
                        iZzy2 = zzft.zzy(i6 << 3);
                        iZzy4 = iZzy2 + 4;
                        iZzy14 += iZzy4;
                    }
                    break;
                case 2:
                    if ((i5 & i) != 0) {
                        iZzz = zzft.zzz(unsafe.getLong(obj, j));
                        iZzy3 = zzft.zzy(i6 << 3);
                        iZzy14 += iZzy3 + iZzz;
                    }
                    break;
                case 3:
                    if ((i5 & i) != 0) {
                        iZzz = zzft.zzz(unsafe.getLong(obj, j));
                        iZzy3 = zzft.zzy(i6 << 3);
                        iZzy14 += iZzy3 + iZzz;
                    }
                    break;
                case 4:
                    if ((i5 & i) != 0) {
                        iZzz = zzft.zzu(unsafe.getInt(obj, j));
                        iZzy3 = zzft.zzy(i6 << 3);
                        iZzy14 += iZzy3 + iZzz;
                    }
                    break;
                case 5:
                    if ((i5 & i) != 0) {
                        iZzy = zzft.zzy(i6 << 3);
                        iZzy4 = iZzy + 8;
                        iZzy14 += iZzy4;
                    }
                    break;
                case 6:
                    if ((i5 & i) != 0) {
                        iZzy2 = zzft.zzy(i6 << 3);
                        iZzy4 = iZzy2 + 4;
                        iZzy14 += iZzy4;
                    }
                    break;
                case 7:
                    if ((i5 & i) != 0) {
                        iZzy4 = zzft.zzy(i6 << 3) + 1;
                        iZzy14 += iZzy4;
                    }
                    break;
                case 8:
                    if ((i5 & i) != 0) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzfi) {
                            int iZzd = ((zzfi) object).zzd();
                            iZzy5 = zzft.zzy(iZzd) + iZzd;
                            iZzy6 = zzft.zzy(i6 << 3);
                            iZzy4 = iZzy6 + iZzy5;
                            iZzy14 += iZzy4;
                        } else {
                            iZzz = zzft.zzx((String) object);
                            iZzy3 = zzft.zzy(i6 << 3);
                            iZzy14 += iZzy3 + iZzz;
                        }
                    }
                    break;
                case 9:
                    if ((i5 & i) != 0) {
                        iZzy4 = zzje.zzn(i6, unsafe.getObject(obj, j), zzC(i4));
                        iZzy14 += iZzy4;
                    }
                    break;
                case 10:
                    if ((i5 & i) != 0) {
                        int iZzd2 = ((zzfi) unsafe.getObject(obj, j)).zzd();
                        iZzy5 = zzft.zzy(iZzd2) + iZzd2;
                        iZzy6 = zzft.zzy(i6 << 3);
                        iZzy4 = iZzy6 + iZzy5;
                        iZzy14 += iZzy4;
                    }
                    break;
                case 11:
                    if ((i5 & i) != 0) {
                        iZzz = zzft.zzy(unsafe.getInt(obj, j));
                        iZzy3 = zzft.zzy(i6 << 3);
                        iZzy14 += iZzy3 + iZzz;
                    }
                    break;
                case 12:
                    if ((i5 & i) != 0) {
                        iZzz = zzft.zzu(unsafe.getInt(obj, j));
                        iZzy3 = zzft.zzy(i6 << 3);
                        iZzy14 += iZzy3 + iZzz;
                    }
                    break;
                case 13:
                    if ((i5 & i) != 0) {
                        iZzy2 = zzft.zzy(i6 << 3);
                        iZzy4 = iZzy2 + 4;
                        iZzy14 += iZzy4;
                    }
                    break;
                case 14:
                    if ((i5 & i) != 0) {
                        iZzy = zzft.zzy(i6 << 3);
                        iZzy4 = iZzy + 8;
                        iZzy14 += iZzy4;
                    }
                    break;
                case 15:
                    if ((i5 & i) != 0) {
                        int i9 = unsafe.getInt(obj, j);
                        iZzy3 = zzft.zzy(i6 << 3);
                        iZzz = zzft.zzy((i9 + i9) ^ (i9 >> 31));
                        iZzy14 += iZzy3 + iZzz;
                    }
                    break;
                case 16:
                    if ((i & i5) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        iZzy14 += zzft.zzy(i6 << 3) + zzft.zzz((j2 + j2) ^ (j2 >> 63));
                    }
                    break;
                case 17:
                    if ((i5 & i) != 0) {
                        iZzy4 = zzft.zzt(i6, (zzip) unsafe.getObject(obj, j), zzC(i4));
                        iZzy14 += iZzy4;
                    }
                    break;
                case 18:
                    iZzy4 = zzje.zzg(i6, (List) unsafe.getObject(obj, j), false);
                    iZzy14 += iZzy4;
                    break;
                case 19:
                    iZzy4 = zzje.zze(i6, (List) unsafe.getObject(obj, j), false);
                    iZzy14 += iZzy4;
                    break;
                case 20:
                    iZzy4 = zzje.zzl(i6, (List) unsafe.getObject(obj, j), false);
                    iZzy14 += iZzy4;
                    break;
                case 21:
                    iZzy4 = zzje.zzw(i6, (List) unsafe.getObject(obj, j), false);
                    iZzy14 += iZzy4;
                    break;
                case 22:
                    iZzy4 = zzje.zzj(i6, (List) unsafe.getObject(obj, j), false);
                    iZzy14 += iZzy4;
                    break;
                case 23:
                    iZzy4 = zzje.zzg(i6, (List) unsafe.getObject(obj, j), false);
                    iZzy14 += iZzy4;
                    break;
                case 24:
                    iZzy4 = zzje.zze(i6, (List) unsafe.getObject(obj, j), false);
                    iZzy14 += iZzy4;
                    break;
                case 25:
                    iZzy4 = zzje.zza(i6, (List) unsafe.getObject(obj, j), false);
                    iZzy14 += iZzy4;
                    break;
                case 26:
                    iZzt = zzje.zzt(i6, (List) unsafe.getObject(obj, j));
                    iZzy14 += iZzt;
                    break;
                case 27:
                    iZzt = zzje.zzo(i6, (List) unsafe.getObject(obj, j), zzC(i4));
                    iZzy14 += iZzt;
                    break;
                case 28:
                    iZzt = zzje.zzb(i6, (List) unsafe.getObject(obj, j));
                    iZzy14 += iZzt;
                    break;
                case 29:
                    iZzt = zzje.zzu(i6, (List) unsafe.getObject(obj, j), false);
                    iZzy14 += iZzt;
                    break;
                case 30:
                    z = false;
                    iZzc = zzje.zzc(i6, (List) unsafe.getObject(obj, j), false);
                    iZzy14 += iZzc;
                    break;
                case 31:
                    z = false;
                    iZzc = zzje.zze(i6, (List) unsafe.getObject(obj, j), false);
                    iZzy14 += iZzc;
                    break;
                case 32:
                    z = false;
                    iZzc = zzje.zzg(i6, (List) unsafe.getObject(obj, j), false);
                    iZzy14 += iZzc;
                    break;
                case 33:
                    z = false;
                    iZzc = zzje.zzp(i6, (List) unsafe.getObject(obj, j), false);
                    iZzy14 += iZzc;
                    break;
                case 34:
                    z = false;
                    iZzc = zzje.zzr(i6, (List) unsafe.getObject(obj, j), false);
                    iZzy14 += iZzc;
                    break;
                case 35:
                    iZzh = zzje.zzh((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzy7 = zzft.zzy(iZzh);
                        iZzy8 = zzft.zzy(i6 << 3);
                        iZzy9 = iZzy7 + iZzy8;
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 36:
                    iZzh = zzje.zzf((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzy7 = zzft.zzy(iZzh);
                        iZzy8 = zzft.zzy(i6 << 3);
                        iZzy9 = iZzy7 + iZzy8;
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 37:
                    iZzh = zzje.zzm((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzy7 = zzft.zzy(iZzh);
                        iZzy8 = zzft.zzy(i6 << 3);
                        iZzy9 = iZzy7 + iZzy8;
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 38:
                    iZzh = zzje.zzx((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzy7 = zzft.zzy(iZzh);
                        iZzy8 = zzft.zzy(i6 << 3);
                        iZzy9 = iZzy7 + iZzy8;
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 39:
                    iZzh = zzje.zzk((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzy7 = zzft.zzy(iZzh);
                        iZzy8 = zzft.zzy(i6 << 3);
                        iZzy9 = iZzy7 + iZzy8;
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 40:
                    iZzh = zzje.zzh((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzy7 = zzft.zzy(iZzh);
                        iZzy8 = zzft.zzy(i6 << 3);
                        iZzy9 = iZzy7 + iZzy8;
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 41:
                    iZzh = zzje.zzf((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzy7 = zzft.zzy(iZzh);
                        iZzy8 = zzft.zzy(i6 << 3);
                        iZzy9 = iZzy7 + iZzy8;
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 42:
                    iZzh = ((List) unsafe.getObject(obj, j)).size();
                    if (iZzh > 0) {
                        iZzy7 = zzft.zzy(iZzh);
                        iZzy8 = zzft.zzy(i6 << 3);
                        iZzy9 = iZzy7 + iZzy8;
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 43:
                    iZzh = zzje.zzv((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzy7 = zzft.zzy(iZzh);
                        iZzy8 = zzft.zzy(i6 << 3);
                        iZzy9 = iZzy7 + iZzy8;
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 44:
                    iZzh = zzje.zzd((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzy7 = zzft.zzy(iZzh);
                        iZzy8 = zzft.zzy(i6 << 3);
                        iZzy9 = iZzy7 + iZzy8;
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 45:
                    iZzh = zzje.zzf((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzy7 = zzft.zzy(iZzh);
                        iZzy8 = zzft.zzy(i6 << 3);
                        iZzy9 = iZzy7 + iZzy8;
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 46:
                    iZzh = zzje.zzh((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzy7 = zzft.zzy(iZzh);
                        iZzy8 = zzft.zzy(i6 << 3);
                        iZzy9 = iZzy7 + iZzy8;
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 47:
                    iZzh = zzje.zzq((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzy7 = zzft.zzy(iZzh);
                        iZzy8 = zzft.zzy(i6 << 3);
                        iZzy9 = iZzy7 + iZzy8;
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 48:
                    iZzh = zzje.zzs((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzy7 = zzft.zzy(iZzh);
                        iZzy8 = zzft.zzy(i6 << 3);
                        iZzy9 = iZzy7 + iZzy8;
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 49:
                    iZzt = zzje.zzi(i6, (List) unsafe.getObject(obj, j), zzC(i4));
                    iZzy14 += iZzt;
                    break;
                case 50:
                    zzik.zza(i6, unsafe.getObject(obj, j), zzE(i4));
                    break;
                case 51:
                    if (zzX(obj, i6, i4)) {
                        iZzy10 = zzft.zzy(i6 << 3);
                        iZzt = iZzy10 + 8;
                        iZzy14 += iZzt;
                    }
                    break;
                case 52:
                    if (zzX(obj, i6, i4)) {
                        iZzy11 = zzft.zzy(i6 << 3);
                        iZzt = iZzy11 + 4;
                        iZzy14 += iZzt;
                    }
                    break;
                case 53:
                    if (zzX(obj, i6, i4)) {
                        iZzh = zzft.zzz(zzA(obj, j));
                        iZzy9 = zzft.zzy(i6 << 3);
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 54:
                    if (zzX(obj, i6, i4)) {
                        iZzh = zzft.zzz(zzA(obj, j));
                        iZzy9 = zzft.zzy(i6 << 3);
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 55:
                    if (zzX(obj, i6, i4)) {
                        iZzh = zzft.zzu(zzq(obj, j));
                        iZzy9 = zzft.zzy(i6 << 3);
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 56:
                    if (zzX(obj, i6, i4)) {
                        iZzy10 = zzft.zzy(i6 << 3);
                        iZzt = iZzy10 + 8;
                        iZzy14 += iZzt;
                    }
                    break;
                case 57:
                    if (zzX(obj, i6, i4)) {
                        iZzy11 = zzft.zzy(i6 << 3);
                        iZzt = iZzy11 + 4;
                        iZzy14 += iZzt;
                    }
                    break;
                case 58:
                    if (zzX(obj, i6, i4)) {
                        iZzt = zzft.zzy(i6 << 3) + 1;
                        iZzy14 += iZzt;
                    }
                    break;
                case 59:
                    if (zzX(obj, i6, i4)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzfi) {
                            int iZzd3 = ((zzfi) object2).zzd();
                            iZzy12 = zzft.zzy(iZzd3) + iZzd3;
                            iZzy13 = zzft.zzy(i6 << 3);
                            iZzt = iZzy13 + iZzy12;
                            iZzy14 += iZzt;
                        } else {
                            iZzh = zzft.zzx((String) object2);
                            iZzy9 = zzft.zzy(i6 << 3);
                            iZzy14 += iZzy9 + iZzh;
                        }
                    }
                    break;
                case 60:
                    if (zzX(obj, i6, i4)) {
                        iZzt = zzje.zzn(i6, unsafe.getObject(obj, j), zzC(i4));
                        iZzy14 += iZzt;
                    }
                    break;
                case 61:
                    if (zzX(obj, i6, i4)) {
                        int iZzd4 = ((zzfi) unsafe.getObject(obj, j)).zzd();
                        iZzy12 = zzft.zzy(iZzd4) + iZzd4;
                        iZzy13 = zzft.zzy(i6 << 3);
                        iZzt = iZzy13 + iZzy12;
                        iZzy14 += iZzt;
                    }
                    break;
                case 62:
                    if (zzX(obj, i6, i4)) {
                        iZzh = zzft.zzy(zzq(obj, j));
                        iZzy9 = zzft.zzy(i6 << 3);
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 63:
                    if (zzX(obj, i6, i4)) {
                        iZzh = zzft.zzu(zzq(obj, j));
                        iZzy9 = zzft.zzy(i6 << 3);
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 64:
                    if (zzX(obj, i6, i4)) {
                        iZzy11 = zzft.zzy(i6 << 3);
                        iZzt = iZzy11 + 4;
                        iZzy14 += iZzt;
                    }
                    break;
                case 65:
                    if (zzX(obj, i6, i4)) {
                        iZzy10 = zzft.zzy(i6 << 3);
                        iZzt = iZzy10 + 8;
                        iZzy14 += iZzt;
                    }
                    break;
                case 66:
                    if (zzX(obj, i6, i4)) {
                        int iZzq = zzq(obj, j);
                        iZzy9 = zzft.zzy(i6 << 3);
                        iZzh = zzft.zzy((iZzq + iZzq) ^ (iZzq >> 31));
                        iZzy14 += iZzy9 + iZzh;
                    }
                    break;
                case 67:
                    if (zzX(obj, i6, i4)) {
                        long jZzA = zzA(obj, j);
                        iZzy14 += zzft.zzy(i6 << 3) + zzft.zzz((jZzA + jZzA) ^ (jZzA >> 63));
                    }
                    break;
                case 68:
                    if (zzX(obj, i6, i4)) {
                        iZzt = zzft.zzt(i6, (zzip) unsafe.getObject(obj, j), zzC(i4));
                        iZzy14 += iZzt;
                    }
                    break;
            }
            i4 += 3;
            i2 = 1048575;
        }
        int iZza = 0;
        zzjw zzjwVar = this.zzn;
        int iZza2 = iZzy14 + zzjwVar.zza(zzjwVar.zzd(obj));
        if (!this.zzh) {
            return iZza2;
        }
        zzgv zzgvVarZzb = this.zzo.zzb(obj);
        for (int i10 = 0; i10 < zzgvVarZzb.zza.zzb(); i10++) {
            Map.Entry entryZzg = zzgvVarZzb.zza.zzg(i10);
            iZza += zzgv.zza((zzgu) entryZzg.getKey(), entryZzg.getValue());
        }
        for (Map.Entry entry : zzgvVarZzb.zza.zzc()) {
            iZza += zzgv.zza((zzgu) entry.getKey(), entry.getValue());
        }
        return iZza2 + iZza;
    }

    private static int zzq(Object obj, long j) {
        return ((Integer) zzkg.zzf(obj, j)).intValue();
    }

    private final int zzr(Object obj, byte[] bArr, int i, int i2, int i3, long j, zzev zzevVar) throws IOException {
        Unsafe unsafe = zzb;
        Object objZzE = zzE(i3);
        Object object = unsafe.getObject(obj, j);
        if (zzik.zzb(object)) {
            zzij zzijVarZzb = zzij.zza().zzb();
            zzik.zzc(zzijVarZzb, object);
            unsafe.putObject(obj, j, zzijVarZzb);
        }
        throw null;
    }

    private final int zzs(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzev zzevVar) throws IOException {
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(zzew.zzq(bArr, i))));
                unsafe.putInt(obj, j2, i4);
                return i + 8;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(zzew.zzb(bArr, i))));
                unsafe.putInt(obj, j2, i4);
                return i + 4;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iZzm = zzew.zzm(bArr, i, zzevVar);
                unsafe.putObject(obj, j, Long.valueOf(zzevVar.zzb));
                unsafe.putInt(obj, j2, i4);
                return iZzm;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iZzj = zzew.zzj(bArr, i, zzevVar);
                unsafe.putObject(obj, j, Integer.valueOf(zzevVar.zza));
                unsafe.putInt(obj, j2, i4);
                return iZzj;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(zzew.zzq(bArr, i)));
                unsafe.putInt(obj, j2, i4);
                return i + 8;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(zzew.zzb(bArr, i)));
                unsafe.putInt(obj, j2, i4);
                return i + 4;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iZzm2 = zzew.zzm(bArr, i, zzevVar);
                unsafe.putObject(obj, j, Boolean.valueOf(zzevVar.zzb != 0));
                unsafe.putInt(obj, j2, i4);
                return iZzm2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iZzj2 = zzew.zzj(bArr, i, zzevVar);
                int i9 = zzevVar.zza;
                if (i9 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !zzkl.zzf(bArr, iZzj2, iZzj2 + i9)) {
                        throw zzhp.zzd();
                    }
                    unsafe.putObject(obj, j, new String(bArr, iZzj2, i9, zzhn.zzb));
                    iZzj2 += i9;
                }
                unsafe.putInt(obj, j2, i4);
                return iZzj2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                Object objZzG = zzG(obj, i4, i8);
                int iZzo = zzew.zzo(objZzG, zzC(i8), bArr, i, i2, zzevVar);
                zzP(obj, i4, i8, objZzG);
                return iZzo;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iZza = zzew.zza(bArr, i, zzevVar);
                unsafe.putObject(obj, j, zzevVar.zzc);
                unsafe.putInt(obj, j2, i4);
                return iZza;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iZzj3 = zzew.zzj(bArr, i, zzevVar);
                int i10 = zzevVar.zza;
                zzhj zzhjVarZzB = zzB(i8);
                if (zzhjVarZzB == null || zzhjVarZzB.zza(i10)) {
                    unsafe.putObject(obj, j, Integer.valueOf(i10));
                    unsafe.putInt(obj, j2, i4);
                } else {
                    zzd(obj).zzj(i3, Long.valueOf(i10));
                }
                return iZzj3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iZzj4 = zzew.zzj(bArr, i, zzevVar);
                unsafe.putObject(obj, j, Integer.valueOf(zzfo.zzF(zzevVar.zza)));
                unsafe.putInt(obj, j2, i4);
                return iZzj4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iZzm3 = zzew.zzm(bArr, i, zzevVar);
                unsafe.putObject(obj, j, Long.valueOf(zzfo.zzG(zzevVar.zzb)));
                unsafe.putInt(obj, j2, i4);
                return iZzm3;
            case 68:
                if (i5 != 3) {
                    return i;
                }
                Object objZzG2 = zzG(obj, i4, i8);
                int iZzn = zzew.zzn(objZzG2, zzC(i8), bArr, i, i2, (i3 & (-8)) | 4, zzevVar);
                zzP(obj, i4, i8, objZzG2);
                return iZzn;
            default:
                return i;
        }
    }

    private final int zzt(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzev zzevVar) throws IOException {
        int i8;
        int i9;
        int i10;
        int i11;
        int iZzj;
        int i12 = i;
        Unsafe unsafe = zzb;
        zzhm zzhmVarZzd = (zzhm) unsafe.getObject(obj, j2);
        if (!zzhmVarZzd.zzc()) {
            int size = zzhmVarZzd.size();
            zzhmVarZzd = zzhmVarZzd.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j2, zzhmVarZzd);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    zzgk zzgkVar = (zzgk) zzhmVarZzd;
                    int iZzj2 = zzew.zzj(bArr, i12, zzevVar);
                    int i13 = zzevVar.zza + iZzj2;
                    while (iZzj2 < i13) {
                        zzgkVar.zze(Double.longBitsToDouble(zzew.zzq(bArr, iZzj2)));
                        iZzj2 += 8;
                    }
                    if (iZzj2 == i13) {
                        return iZzj2;
                    }
                    throw zzhp.zzj();
                }
                if (i5 == 1) {
                    zzgk zzgkVar2 = (zzgk) zzhmVarZzd;
                    zzgkVar2.zze(Double.longBitsToDouble(zzew.zzq(bArr, i)));
                    while (true) {
                        i8 = i12 + 8;
                        if (i8 < i2) {
                            int iZzj3 = zzew.zzj(bArr, i8, zzevVar);
                            if (i3 == zzevVar.zza) {
                                zzgkVar2.zze(Double.longBitsToDouble(zzew.zzq(bArr, iZzj3)));
                                i12 = iZzj3;
                            }
                        }
                    }
                    return i8;
                }
                return i12;
            case 19:
            case 36:
                if (i5 == 2) {
                    zzgx zzgxVar = (zzgx) zzhmVarZzd;
                    int iZzj4 = zzew.zzj(bArr, i12, zzevVar);
                    int i14 = zzevVar.zza + iZzj4;
                    while (iZzj4 < i14) {
                        zzgxVar.zze(Float.intBitsToFloat(zzew.zzb(bArr, iZzj4)));
                        iZzj4 += 4;
                    }
                    if (iZzj4 == i14) {
                        return iZzj4;
                    }
                    throw zzhp.zzj();
                }
                if (i5 == 5) {
                    zzgx zzgxVar2 = (zzgx) zzhmVarZzd;
                    zzgxVar2.zze(Float.intBitsToFloat(zzew.zzb(bArr, i)));
                    while (true) {
                        i9 = i12 + 4;
                        if (i9 < i2) {
                            int iZzj5 = zzew.zzj(bArr, i9, zzevVar);
                            if (i3 == zzevVar.zza) {
                                zzgxVar2.zze(Float.intBitsToFloat(zzew.zzb(bArr, iZzj5)));
                                i12 = iZzj5;
                            }
                        }
                    }
                    return i9;
                }
                return i12;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    zzie zzieVar = (zzie) zzhmVarZzd;
                    int iZzj6 = zzew.zzj(bArr, i12, zzevVar);
                    int i15 = zzevVar.zza + iZzj6;
                    while (iZzj6 < i15) {
                        iZzj6 = zzew.zzm(bArr, iZzj6, zzevVar);
                        zzieVar.zzf(zzevVar.zzb);
                    }
                    if (iZzj6 == i15) {
                        return iZzj6;
                    }
                    throw zzhp.zzj();
                }
                if (i5 == 0) {
                    zzie zzieVar2 = (zzie) zzhmVarZzd;
                    int iZzm = zzew.zzm(bArr, i12, zzevVar);
                    zzieVar2.zzf(zzevVar.zzb);
                    while (iZzm < i2) {
                        int iZzj7 = zzew.zzj(bArr, iZzm, zzevVar);
                        if (i3 != zzevVar.zza) {
                            return iZzm;
                        }
                        iZzm = zzew.zzm(bArr, iZzj7, zzevVar);
                        zzieVar2.zzf(zzevVar.zzb);
                    }
                    return iZzm;
                }
                return i12;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzew.zzf(bArr, i12, zzhmVarZzd, zzevVar);
                }
                if (i5 == 0) {
                    return zzew.zzl(i3, bArr, i, i2, zzhmVarZzd, zzevVar);
                }
                return i12;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    zzie zzieVar3 = (zzie) zzhmVarZzd;
                    int iZzj8 = zzew.zzj(bArr, i12, zzevVar);
                    int i16 = zzevVar.zza + iZzj8;
                    while (iZzj8 < i16) {
                        zzieVar3.zzf(zzew.zzq(bArr, iZzj8));
                        iZzj8 += 8;
                    }
                    if (iZzj8 == i16) {
                        return iZzj8;
                    }
                    throw zzhp.zzj();
                }
                if (i5 == 1) {
                    zzie zzieVar4 = (zzie) zzhmVarZzd;
                    zzieVar4.zzf(zzew.zzq(bArr, i));
                    while (true) {
                        i10 = i12 + 8;
                        if (i10 < i2) {
                            int iZzj9 = zzew.zzj(bArr, i10, zzevVar);
                            if (i3 == zzevVar.zza) {
                                zzieVar4.zzf(zzew.zzq(bArr, iZzj9));
                                i12 = iZzj9;
                            }
                        }
                    }
                    return i10;
                }
                return i12;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    zzhg zzhgVar = (zzhg) zzhmVarZzd;
                    int iZzj10 = zzew.zzj(bArr, i12, zzevVar);
                    int i17 = zzevVar.zza + iZzj10;
                    while (iZzj10 < i17) {
                        zzhgVar.zzg(zzew.zzb(bArr, iZzj10));
                        iZzj10 += 4;
                    }
                    if (iZzj10 == i17) {
                        return iZzj10;
                    }
                    throw zzhp.zzj();
                }
                if (i5 == 5) {
                    zzhg zzhgVar2 = (zzhg) zzhmVarZzd;
                    zzhgVar2.zzg(zzew.zzb(bArr, i));
                    while (true) {
                        i11 = i12 + 4;
                        if (i11 < i2) {
                            int iZzj11 = zzew.zzj(bArr, i11, zzevVar);
                            if (i3 == zzevVar.zza) {
                                zzhgVar2.zzg(zzew.zzb(bArr, iZzj11));
                                i12 = iZzj11;
                            }
                        }
                    }
                    return i11;
                }
                return i12;
            case 25:
            case 42:
                if (i5 == 2) {
                    zzex zzexVar = (zzex) zzhmVarZzd;
                    iZzj = zzew.zzj(bArr, i12, zzevVar);
                    int i18 = zzevVar.zza + iZzj;
                    while (iZzj < i18) {
                        iZzj = zzew.zzm(bArr, iZzj, zzevVar);
                        zzexVar.zze(zzevVar.zzb != 0);
                    }
                    if (iZzj != i18) {
                        throw zzhp.zzj();
                    }
                    return iZzj;
                }
                if (i5 == 0) {
                    zzex zzexVar2 = (zzex) zzhmVarZzd;
                    int iZzm2 = zzew.zzm(bArr, i12, zzevVar);
                    zzexVar2.zze(zzevVar.zzb != 0);
                    while (iZzm2 < i2) {
                        int iZzj12 = zzew.zzj(bArr, iZzm2, zzevVar);
                        if (i3 != zzevVar.zza) {
                            return iZzm2;
                        }
                        iZzm2 = zzew.zzm(bArr, iZzj12, zzevVar);
                        zzexVar2.zze(zzevVar.zzb != 0);
                    }
                    return iZzm2;
                }
                return i12;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int iZzj13 = zzew.zzj(bArr, i12, zzevVar);
                        int i19 = zzevVar.zza;
                        if (i19 < 0) {
                            throw zzhp.zzf();
                        }
                        if (i19 == 0) {
                            zzhmVarZzd.add("");
                        } else {
                            zzhmVarZzd.add(new String(bArr, iZzj13, i19, zzhn.zzb));
                            iZzj13 += i19;
                        }
                        while (iZzj13 < i2) {
                            int iZzj14 = zzew.zzj(bArr, iZzj13, zzevVar);
                            if (i3 != zzevVar.zza) {
                                return iZzj13;
                            }
                            iZzj13 = zzew.zzj(bArr, iZzj14, zzevVar);
                            int i20 = zzevVar.zza;
                            if (i20 < 0) {
                                throw zzhp.zzf();
                            }
                            if (i20 == 0) {
                                zzhmVarZzd.add("");
                            } else {
                                zzhmVarZzd.add(new String(bArr, iZzj13, i20, zzhn.zzb));
                                iZzj13 += i20;
                            }
                        }
                        return iZzj13;
                    }
                    int iZzj15 = zzew.zzj(bArr, i12, zzevVar);
                    int i21 = zzevVar.zza;
                    if (i21 < 0) {
                        throw zzhp.zzf();
                    }
                    if (i21 == 0) {
                        zzhmVarZzd.add("");
                    } else {
                        int i22 = iZzj15 + i21;
                        if (!zzkl.zzf(bArr, iZzj15, i22)) {
                            throw zzhp.zzd();
                        }
                        zzhmVarZzd.add(new String(bArr, iZzj15, i21, zzhn.zzb));
                        iZzj15 = i22;
                    }
                    while (iZzj15 < i2) {
                        int iZzj16 = zzew.zzj(bArr, iZzj15, zzevVar);
                        if (i3 != zzevVar.zza) {
                            return iZzj15;
                        }
                        iZzj15 = zzew.zzj(bArr, iZzj16, zzevVar);
                        int i23 = zzevVar.zza;
                        if (i23 < 0) {
                            throw zzhp.zzf();
                        }
                        if (i23 == 0) {
                            zzhmVarZzd.add("");
                        } else {
                            int i24 = iZzj15 + i23;
                            if (!zzkl.zzf(bArr, iZzj15, i24)) {
                                throw zzhp.zzd();
                            }
                            zzhmVarZzd.add(new String(bArr, iZzj15, i23, zzhn.zzb));
                            iZzj15 = i24;
                        }
                    }
                    return iZzj15;
                }
                return i12;
            case 27:
                if (i5 == 2) {
                    return zzew.zze(zzC(i6), i3, bArr, i, i2, zzhmVarZzd, zzevVar);
                }
                return i12;
            case 28:
                if (i5 == 2) {
                    int iZzj17 = zzew.zzj(bArr, i12, zzevVar);
                    int i25 = zzevVar.zza;
                    if (i25 < 0) {
                        throw zzhp.zzf();
                    }
                    if (i25 > bArr.length - iZzj17) {
                        throw zzhp.zzj();
                    }
                    if (i25 == 0) {
                        zzhmVarZzd.add(zzfi.zzb);
                    } else {
                        zzhmVarZzd.add(zzfi.zzm(bArr, iZzj17, i25));
                        iZzj17 += i25;
                    }
                    while (iZzj17 < i2) {
                        int iZzj18 = zzew.zzj(bArr, iZzj17, zzevVar);
                        if (i3 != zzevVar.zza) {
                            return iZzj17;
                        }
                        iZzj17 = zzew.zzj(bArr, iZzj18, zzevVar);
                        int i26 = zzevVar.zza;
                        if (i26 < 0) {
                            throw zzhp.zzf();
                        }
                        if (i26 > bArr.length - iZzj17) {
                            throw zzhp.zzj();
                        }
                        if (i26 == 0) {
                            zzhmVarZzd.add(zzfi.zzb);
                        } else {
                            zzhmVarZzd.add(zzfi.zzm(bArr, iZzj17, i26));
                            iZzj17 += i26;
                        }
                    }
                    return iZzj17;
                }
                return i12;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        iZzj = zzew.zzl(i3, bArr, i, i2, zzhmVarZzd, zzevVar);
                    }
                    return i12;
                }
                iZzj = zzew.zzf(bArr, i12, zzhmVarZzd, zzevVar);
                zzje.zzA(obj, i4, zzhmVarZzd, zzB(i6), null, this.zzn);
                return iZzj;
            case 33:
            case 47:
                if (i5 == 2) {
                    zzhg zzhgVar3 = (zzhg) zzhmVarZzd;
                    int iZzj19 = zzew.zzj(bArr, i12, zzevVar);
                    int i27 = zzevVar.zza + iZzj19;
                    while (iZzj19 < i27) {
                        iZzj19 = zzew.zzj(bArr, iZzj19, zzevVar);
                        zzhgVar3.zzg(zzfo.zzF(zzevVar.zza));
                    }
                    if (iZzj19 == i27) {
                        return iZzj19;
                    }
                    throw zzhp.zzj();
                }
                if (i5 == 0) {
                    zzhg zzhgVar4 = (zzhg) zzhmVarZzd;
                    int iZzj20 = zzew.zzj(bArr, i12, zzevVar);
                    zzhgVar4.zzg(zzfo.zzF(zzevVar.zza));
                    while (iZzj20 < i2) {
                        int iZzj21 = zzew.zzj(bArr, iZzj20, zzevVar);
                        if (i3 != zzevVar.zza) {
                            return iZzj20;
                        }
                        iZzj20 = zzew.zzj(bArr, iZzj21, zzevVar);
                        zzhgVar4.zzg(zzfo.zzF(zzevVar.zza));
                    }
                    return iZzj20;
                }
                return i12;
            case 34:
            case 48:
                if (i5 == 2) {
                    zzie zzieVar5 = (zzie) zzhmVarZzd;
                    int iZzj22 = zzew.zzj(bArr, i12, zzevVar);
                    int i28 = zzevVar.zza + iZzj22;
                    while (iZzj22 < i28) {
                        iZzj22 = zzew.zzm(bArr, iZzj22, zzevVar);
                        zzieVar5.zzf(zzfo.zzG(zzevVar.zzb));
                    }
                    if (iZzj22 == i28) {
                        return iZzj22;
                    }
                    throw zzhp.zzj();
                }
                if (i5 == 0) {
                    zzie zzieVar6 = (zzie) zzhmVarZzd;
                    int iZzm3 = zzew.zzm(bArr, i12, zzevVar);
                    zzieVar6.zzf(zzfo.zzG(zzevVar.zzb));
                    while (iZzm3 < i2) {
                        int iZzj23 = zzew.zzj(bArr, iZzm3, zzevVar);
                        if (i3 != zzevVar.zza) {
                            return iZzm3;
                        }
                        iZzm3 = zzew.zzm(bArr, iZzj23, zzevVar);
                        zzieVar6.zzf(zzfo.zzG(zzevVar.zzb));
                    }
                    return iZzm3;
                }
                return i12;
            default:
                if (i5 == 3) {
                    zzjc zzjcVarZzC = zzC(i6);
                    int i29 = (i3 & (-8)) | 4;
                    int iZzc = zzew.zzc(zzjcVarZzC, bArr, i, i2, i29, zzevVar);
                    zzhmVarZzd.add(zzevVar.zzc);
                    while (iZzc < i2) {
                        int iZzj24 = zzew.zzj(bArr, iZzc, zzevVar);
                        if (i3 != zzevVar.zza) {
                            return iZzc;
                        }
                        iZzc = zzew.zzc(zzjcVarZzC, bArr, iZzj24, i2, i29, zzevVar);
                        zzhmVarZzd.add(zzevVar.zzc);
                    }
                    return iZzc;
                }
                return i12;
        }
    }

    private final int zzu(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzx(i, 0);
    }

    private final int zzv(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzx(i, i2);
    }

    private final int zzw(int i) {
        return this.zzc[i + 2];
    }

    private final int zzx(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int zzy(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzz(int i) {
        return this.zzc[i + 1];
    }

    @Override // com.google.android.recaptcha.internal.zzjc
    public final int zza(Object obj) {
        int iZzy;
        int iZzy2;
        int iZzz;
        int iZzy3;
        int iZzy4;
        int iZzy5;
        int iZzy6;
        int iZzn;
        int iZzy7;
        int iZzz2;
        int iZzy8;
        int iZzy9;
        if (this.zzp - 1 == 0) {
            return zzp(obj);
        }
        Unsafe unsafe = zzb;
        int i = 0;
        for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
            int iZzz3 = zzz(i2);
            int iZzy10 = zzy(iZzz3);
            int i3 = this.zzc[i2];
            if (iZzy10 >= zzgw.DOUBLE_LIST_PACKED.zza() && iZzy10 <= zzgw.SINT64_LIST_PACKED.zza()) {
                int i4 = this.zzc[i2 + 2];
            }
            long j = iZzz3 & 1048575;
            switch (iZzy10) {
                case 0:
                    if (zzT(obj, i2)) {
                        iZzy = zzft.zzy(i3 << 3);
                        iZzn = iZzy + 8;
                        i += iZzn;
                    }
                    break;
                case 1:
                    if (zzT(obj, i2)) {
                        iZzy2 = zzft.zzy(i3 << 3);
                        iZzn = iZzy2 + 4;
                        i += iZzn;
                    }
                    break;
                case 2:
                    if (zzT(obj, i2)) {
                        iZzz = zzft.zzz(zzkg.zzd(obj, j));
                        iZzy3 = zzft.zzy(i3 << 3);
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 3:
                    if (zzT(obj, i2)) {
                        iZzz = zzft.zzz(zzkg.zzd(obj, j));
                        iZzy3 = zzft.zzy(i3 << 3);
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 4:
                    if (zzT(obj, i2)) {
                        iZzz = zzft.zzu(zzkg.zzc(obj, j));
                        iZzy3 = zzft.zzy(i3 << 3);
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 5:
                    if (zzT(obj, i2)) {
                        iZzy = zzft.zzy(i3 << 3);
                        iZzn = iZzy + 8;
                        i += iZzn;
                    }
                    break;
                case 6:
                    if (zzT(obj, i2)) {
                        iZzy2 = zzft.zzy(i3 << 3);
                        iZzn = iZzy2 + 4;
                        i += iZzn;
                    }
                    break;
                case 7:
                    if (zzT(obj, i2)) {
                        iZzy4 = zzft.zzy(i3 << 3);
                        iZzn = iZzy4 + 1;
                        i += iZzn;
                    }
                    break;
                case 8:
                    if (zzT(obj, i2)) {
                        Object objZzf = zzkg.zzf(obj, j);
                        if (objZzf instanceof zzfi) {
                            int iZzd = ((zzfi) objZzf).zzd();
                            iZzy5 = zzft.zzy(iZzd) + iZzd;
                            iZzy6 = zzft.zzy(i3 << 3);
                            iZzn = iZzy6 + iZzy5;
                            i += iZzn;
                        } else {
                            iZzz = zzft.zzx((String) objZzf);
                            iZzy3 = zzft.zzy(i3 << 3);
                            i += iZzy3 + iZzz;
                        }
                    }
                    break;
                case 9:
                    if (zzT(obj, i2)) {
                        iZzn = zzje.zzn(i3, zzkg.zzf(obj, j), zzC(i2));
                        i += iZzn;
                    }
                    break;
                case 10:
                    if (zzT(obj, i2)) {
                        int iZzd2 = ((zzfi) zzkg.zzf(obj, j)).zzd();
                        iZzy5 = zzft.zzy(iZzd2) + iZzd2;
                        iZzy6 = zzft.zzy(i3 << 3);
                        iZzn = iZzy6 + iZzy5;
                        i += iZzn;
                    }
                    break;
                case 11:
                    if (zzT(obj, i2)) {
                        iZzz = zzft.zzy(zzkg.zzc(obj, j));
                        iZzy3 = zzft.zzy(i3 << 3);
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 12:
                    if (zzT(obj, i2)) {
                        iZzz = zzft.zzu(zzkg.zzc(obj, j));
                        iZzy3 = zzft.zzy(i3 << 3);
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 13:
                    if (zzT(obj, i2)) {
                        iZzy2 = zzft.zzy(i3 << 3);
                        iZzn = iZzy2 + 4;
                        i += iZzn;
                    }
                    break;
                case 14:
                    if (zzT(obj, i2)) {
                        iZzy = zzft.zzy(i3 << 3);
                        iZzn = iZzy + 8;
                        i += iZzn;
                    }
                    break;
                case 15:
                    if (zzT(obj, i2)) {
                        int iZzc = zzkg.zzc(obj, j);
                        iZzy3 = zzft.zzy(i3 << 3);
                        iZzz = zzft.zzy((iZzc + iZzc) ^ (iZzc >> 31));
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 16:
                    if (zzT(obj, i2)) {
                        long jZzd = zzkg.zzd(obj, j);
                        iZzy7 = zzft.zzy(i3 << 3);
                        iZzz2 = zzft.zzz((jZzd >> 63) ^ (jZzd + jZzd));
                        iZzn = iZzz2 + iZzy7;
                        i += iZzn;
                    }
                    break;
                case 17:
                    if (zzT(obj, i2)) {
                        iZzn = zzft.zzt(i3, (zzip) zzkg.zzf(obj, j), zzC(i2));
                        i += iZzn;
                    }
                    break;
                case 18:
                    iZzn = zzje.zzg(i3, (List) zzkg.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 19:
                    iZzn = zzje.zze(i3, (List) zzkg.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 20:
                    iZzn = zzje.zzl(i3, (List) zzkg.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 21:
                    iZzn = zzje.zzw(i3, (List) zzkg.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 22:
                    iZzn = zzje.zzj(i3, (List) zzkg.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 23:
                    iZzn = zzje.zzg(i3, (List) zzkg.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 24:
                    iZzn = zzje.zze(i3, (List) zzkg.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 25:
                    iZzn = zzje.zza(i3, (List) zzkg.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 26:
                    iZzn = zzje.zzt(i3, (List) zzkg.zzf(obj, j));
                    i += iZzn;
                    break;
                case 27:
                    iZzn = zzje.zzo(i3, (List) zzkg.zzf(obj, j), zzC(i2));
                    i += iZzn;
                    break;
                case 28:
                    iZzn = zzje.zzb(i3, (List) zzkg.zzf(obj, j));
                    i += iZzn;
                    break;
                case 29:
                    iZzn = zzje.zzu(i3, (List) zzkg.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 30:
                    iZzn = zzje.zzc(i3, (List) zzkg.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 31:
                    iZzn = zzje.zze(i3, (List) zzkg.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 32:
                    iZzn = zzje.zzg(i3, (List) zzkg.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 33:
                    iZzn = zzje.zzp(i3, (List) zzkg.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 34:
                    iZzn = zzje.zzr(i3, (List) zzkg.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 35:
                    iZzz = zzje.zzh((List) unsafe.getObject(obj, j));
                    if (iZzz > 0) {
                        iZzy8 = zzft.zzy(iZzz);
                        iZzy9 = zzft.zzy(i3 << 3);
                        iZzy3 = iZzy8 + iZzy9;
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 36:
                    iZzz = zzje.zzf((List) unsafe.getObject(obj, j));
                    if (iZzz > 0) {
                        iZzy8 = zzft.zzy(iZzz);
                        iZzy9 = zzft.zzy(i3 << 3);
                        iZzy3 = iZzy8 + iZzy9;
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 37:
                    iZzz = zzje.zzm((List) unsafe.getObject(obj, j));
                    if (iZzz > 0) {
                        iZzy8 = zzft.zzy(iZzz);
                        iZzy9 = zzft.zzy(i3 << 3);
                        iZzy3 = iZzy8 + iZzy9;
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 38:
                    iZzz = zzje.zzx((List) unsafe.getObject(obj, j));
                    if (iZzz > 0) {
                        iZzy8 = zzft.zzy(iZzz);
                        iZzy9 = zzft.zzy(i3 << 3);
                        iZzy3 = iZzy8 + iZzy9;
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 39:
                    iZzz = zzje.zzk((List) unsafe.getObject(obj, j));
                    if (iZzz > 0) {
                        iZzy8 = zzft.zzy(iZzz);
                        iZzy9 = zzft.zzy(i3 << 3);
                        iZzy3 = iZzy8 + iZzy9;
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 40:
                    iZzz = zzje.zzh((List) unsafe.getObject(obj, j));
                    if (iZzz > 0) {
                        iZzy8 = zzft.zzy(iZzz);
                        iZzy9 = zzft.zzy(i3 << 3);
                        iZzy3 = iZzy8 + iZzy9;
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 41:
                    iZzz = zzje.zzf((List) unsafe.getObject(obj, j));
                    if (iZzz > 0) {
                        iZzy8 = zzft.zzy(iZzz);
                        iZzy9 = zzft.zzy(i3 << 3);
                        iZzy3 = iZzy8 + iZzy9;
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 42:
                    iZzz = ((List) unsafe.getObject(obj, j)).size();
                    if (iZzz > 0) {
                        iZzy8 = zzft.zzy(iZzz);
                        iZzy9 = zzft.zzy(i3 << 3);
                        iZzy3 = iZzy8 + iZzy9;
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 43:
                    iZzz = zzje.zzv((List) unsafe.getObject(obj, j));
                    if (iZzz > 0) {
                        iZzy8 = zzft.zzy(iZzz);
                        iZzy9 = zzft.zzy(i3 << 3);
                        iZzy3 = iZzy8 + iZzy9;
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 44:
                    iZzz = zzje.zzd((List) unsafe.getObject(obj, j));
                    if (iZzz > 0) {
                        iZzy8 = zzft.zzy(iZzz);
                        iZzy9 = zzft.zzy(i3 << 3);
                        iZzy3 = iZzy8 + iZzy9;
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 45:
                    iZzz = zzje.zzf((List) unsafe.getObject(obj, j));
                    if (iZzz > 0) {
                        iZzy8 = zzft.zzy(iZzz);
                        iZzy9 = zzft.zzy(i3 << 3);
                        iZzy3 = iZzy8 + iZzy9;
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 46:
                    iZzz = zzje.zzh((List) unsafe.getObject(obj, j));
                    if (iZzz > 0) {
                        iZzy8 = zzft.zzy(iZzz);
                        iZzy9 = zzft.zzy(i3 << 3);
                        iZzy3 = iZzy8 + iZzy9;
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 47:
                    iZzz = zzje.zzq((List) unsafe.getObject(obj, j));
                    if (iZzz > 0) {
                        iZzy8 = zzft.zzy(iZzz);
                        iZzy9 = zzft.zzy(i3 << 3);
                        iZzy3 = iZzy8 + iZzy9;
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 48:
                    iZzz = zzje.zzs((List) unsafe.getObject(obj, j));
                    if (iZzz > 0) {
                        iZzy8 = zzft.zzy(iZzz);
                        iZzy9 = zzft.zzy(i3 << 3);
                        iZzy3 = iZzy8 + iZzy9;
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 49:
                    iZzn = zzje.zzi(i3, (List) zzkg.zzf(obj, j), zzC(i2));
                    i += iZzn;
                    break;
                case 50:
                    zzik.zza(i3, zzkg.zzf(obj, j), zzE(i2));
                    break;
                case 51:
                    if (zzX(obj, i3, i2)) {
                        iZzy = zzft.zzy(i3 << 3);
                        iZzn = iZzy + 8;
                        i += iZzn;
                    }
                    break;
                case 52:
                    if (zzX(obj, i3, i2)) {
                        iZzy2 = zzft.zzy(i3 << 3);
                        iZzn = iZzy2 + 4;
                        i += iZzn;
                    }
                    break;
                case 53:
                    if (zzX(obj, i3, i2)) {
                        iZzz = zzft.zzz(zzA(obj, j));
                        iZzy3 = zzft.zzy(i3 << 3);
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 54:
                    if (zzX(obj, i3, i2)) {
                        iZzz = zzft.zzz(zzA(obj, j));
                        iZzy3 = zzft.zzy(i3 << 3);
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 55:
                    if (zzX(obj, i3, i2)) {
                        iZzz = zzft.zzu(zzq(obj, j));
                        iZzy3 = zzft.zzy(i3 << 3);
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 56:
                    if (zzX(obj, i3, i2)) {
                        iZzy = zzft.zzy(i3 << 3);
                        iZzn = iZzy + 8;
                        i += iZzn;
                    }
                    break;
                case 57:
                    if (zzX(obj, i3, i2)) {
                        iZzy2 = zzft.zzy(i3 << 3);
                        iZzn = iZzy2 + 4;
                        i += iZzn;
                    }
                    break;
                case 58:
                    if (zzX(obj, i3, i2)) {
                        iZzy4 = zzft.zzy(i3 << 3);
                        iZzn = iZzy4 + 1;
                        i += iZzn;
                    }
                    break;
                case 59:
                    if (zzX(obj, i3, i2)) {
                        Object objZzf2 = zzkg.zzf(obj, j);
                        if (objZzf2 instanceof zzfi) {
                            int iZzd3 = ((zzfi) objZzf2).zzd();
                            iZzy5 = zzft.zzy(iZzd3) + iZzd3;
                            iZzy6 = zzft.zzy(i3 << 3);
                            iZzn = iZzy6 + iZzy5;
                            i += iZzn;
                        } else {
                            iZzz = zzft.zzx((String) objZzf2);
                            iZzy3 = zzft.zzy(i3 << 3);
                            i += iZzy3 + iZzz;
                        }
                    }
                    break;
                case 60:
                    if (zzX(obj, i3, i2)) {
                        iZzn = zzje.zzn(i3, zzkg.zzf(obj, j), zzC(i2));
                        i += iZzn;
                    }
                    break;
                case 61:
                    if (zzX(obj, i3, i2)) {
                        int iZzd4 = ((zzfi) zzkg.zzf(obj, j)).zzd();
                        iZzy5 = zzft.zzy(iZzd4) + iZzd4;
                        iZzy6 = zzft.zzy(i3 << 3);
                        iZzn = iZzy6 + iZzy5;
                        i += iZzn;
                    }
                    break;
                case 62:
                    if (zzX(obj, i3, i2)) {
                        iZzz = zzft.zzy(zzq(obj, j));
                        iZzy3 = zzft.zzy(i3 << 3);
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 63:
                    if (zzX(obj, i3, i2)) {
                        iZzz = zzft.zzu(zzq(obj, j));
                        iZzy3 = zzft.zzy(i3 << 3);
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 64:
                    if (zzX(obj, i3, i2)) {
                        iZzy2 = zzft.zzy(i3 << 3);
                        iZzn = iZzy2 + 4;
                        i += iZzn;
                    }
                    break;
                case 65:
                    if (zzX(obj, i3, i2)) {
                        iZzy = zzft.zzy(i3 << 3);
                        iZzn = iZzy + 8;
                        i += iZzn;
                    }
                    break;
                case 66:
                    if (zzX(obj, i3, i2)) {
                        int iZzq = zzq(obj, j);
                        iZzy3 = zzft.zzy(i3 << 3);
                        iZzz = zzft.zzy((iZzq + iZzq) ^ (iZzq >> 31));
                        i += iZzy3 + iZzz;
                    }
                    break;
                case 67:
                    if (zzX(obj, i3, i2)) {
                        long jZzA = zzA(obj, j);
                        iZzy7 = zzft.zzy(i3 << 3);
                        iZzz2 = zzft.zzz((jZzA >> 63) ^ (jZzA + jZzA));
                        iZzn = iZzz2 + iZzy7;
                        i += iZzn;
                    }
                    break;
                case 68:
                    if (zzX(obj, i3, i2)) {
                        iZzn = zzft.zzt(i3, (zzip) zzkg.zzf(obj, j), zzC(i2));
                        i += iZzn;
                    }
                    break;
            }
        }
        zzjw zzjwVar = this.zzn;
        return i + zzjwVar.zza(zzjwVar.zzd(obj));
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x01a0  */
    @Override // com.google.android.recaptcha.internal.zzjc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzb(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 688
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzis.zzb(java.lang.Object):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:166:0x04ed, code lost:
    
        if (r5 == r1) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x04ef, code lost:
    
        r29.putInt(r12, r5, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x04f5, code lost:
    
        r10 = r9.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x04fa, code lost:
    
        if (r10 >= r9.zzl) goto L253;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x04fc, code lost:
    
        zzD(r32, r9.zzj[r10], null, r9.zzn, r32);
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x050f, code lost:
    
        if (r7 != 0) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0513, code lost:
    
        if (r6 != r35) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x051a, code lost:
    
        throw com.google.android.recaptcha.internal.zzhp.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x051d, code lost:
    
        if (r6 > r35) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x051f, code lost:
    
        if (r8 != r7) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0521, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0526, code lost:
    
        throw com.google.android.recaptcha.internal.zzhp.zzg();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final int zzc(java.lang.Object r32, byte[] r33, int r34, int r35, int r36, com.google.android.recaptcha.internal.zzev r37) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzis.zzc(java.lang.Object, byte[], int, int, int, com.google.android.recaptcha.internal.zzev):int");
    }

    @Override // com.google.android.recaptcha.internal.zzjc
    public final Object zze() {
        return ((zzhf) this.zzg).zzs();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    @Override // com.google.android.recaptcha.internal.zzjc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzf(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzis.zzf(java.lang.Object):void");
    }

    @Override // com.google.android.recaptcha.internal.zzjc
    public final void zzg(Object obj, Object obj2) {
        zzI(obj);
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzz = zzz(i);
            int i2 = this.zzc[i];
            long j = iZzz & 1048575;
            switch (zzy(iZzz)) {
                case 0:
                    if (zzT(obj2, i)) {
                        zzkg.zzo(obj, j, zzkg.zza(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 1:
                    if (zzT(obj2, i)) {
                        zzkg.zzp(obj, j, zzkg.zzb(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 2:
                    if (zzT(obj2, i)) {
                        zzkg.zzr(obj, j, zzkg.zzd(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 3:
                    if (zzT(obj2, i)) {
                        zzkg.zzr(obj, j, zzkg.zzd(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 4:
                    if (zzT(obj2, i)) {
                        zzkg.zzq(obj, j, zzkg.zzc(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 5:
                    if (zzT(obj2, i)) {
                        zzkg.zzr(obj, j, zzkg.zzd(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 6:
                    if (zzT(obj2, i)) {
                        zzkg.zzq(obj, j, zzkg.zzc(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 7:
                    if (zzT(obj2, i)) {
                        zzkg.zzm(obj, j, zzkg.zzw(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 8:
                    if (zzT(obj2, i)) {
                        zzkg.zzs(obj, j, zzkg.zzf(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 9:
                    zzJ(obj, obj2, i);
                    break;
                case 10:
                    if (zzT(obj2, i)) {
                        zzkg.zzs(obj, j, zzkg.zzf(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 11:
                    if (zzT(obj2, i)) {
                        zzkg.zzq(obj, j, zzkg.zzc(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 12:
                    if (zzT(obj2, i)) {
                        zzkg.zzq(obj, j, zzkg.zzc(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 13:
                    if (zzT(obj2, i)) {
                        zzkg.zzq(obj, j, zzkg.zzc(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 14:
                    if (zzT(obj2, i)) {
                        zzkg.zzr(obj, j, zzkg.zzd(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 15:
                    if (zzT(obj2, i)) {
                        zzkg.zzq(obj, j, zzkg.zzc(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 16:
                    if (zzT(obj2, i)) {
                        zzkg.zzr(obj, j, zzkg.zzd(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 17:
                    zzJ(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzm.zzc(obj, obj2, j);
                    break;
                case 50:
                    zzkg.zzs(obj, j, zzik.zzc(zzkg.zzf(obj, j), zzkg.zzf(obj2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzX(obj2, i2, i)) {
                        zzkg.zzs(obj, j, zzkg.zzf(obj2, j));
                        zzN(obj, i2, i);
                    }
                    break;
                case 60:
                    zzK(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzX(obj2, i2, i)) {
                        zzkg.zzs(obj, j, zzkg.zzf(obj2, j));
                        zzN(obj, i2, i);
                    }
                    break;
                case 68:
                    zzK(obj, obj2, i);
                    break;
            }
        }
        zzje.zzD(this.zzn, obj, obj2);
        if (this.zzh) {
            zzje.zzC(this.zzo, obj, obj2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x02be, code lost:
    
        if (r0 != r2) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x02c1, code lost:
    
        r4 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02ef, code lost:
    
        if (r0 != r15) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x030c, code lost:
    
        if (r0 != r15) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x030e, code lost:
    
        r15 = r32;
        r14 = r33;
        r12 = r34;
        r13 = r36;
        r11 = r37;
        r2 = r18;
        r8 = r19;
        r1 = r20;
        r9 = r21;
        r5 = r27;
        r6 = r28;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x009a. Please report as an issue. */
    @Override // com.google.android.recaptcha.internal.zzjc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzi(java.lang.Object r33, byte[] r34, int r35, int r36, com.google.android.recaptcha.internal.zzev r37) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 936
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzis.zzi(java.lang.Object, byte[], int, int, com.google.android.recaptcha.internal.zzev):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    @Override // com.google.android.recaptcha.internal.zzjc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzj(java.lang.Object r18, com.google.android.recaptcha.internal.zzko r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2848
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzis.zzj(java.lang.Object, com.google.android.recaptcha.internal.zzko):void");
    }

    @Override // com.google.android.recaptcha.internal.zzjc
    public final boolean zzk(Object obj, Object obj2) {
        boolean zZzX;
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int iZzz = zzz(i);
            long j = iZzz & 1048575;
            switch (zzy(iZzz)) {
                case 0:
                    if (!zzR(obj, obj2, i) || Double.doubleToLongBits(zzkg.zza(obj, j)) != Double.doubleToLongBits(zzkg.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzR(obj, obj2, i) || Float.floatToIntBits(zzkg.zzb(obj, j)) != Float.floatToIntBits(zzkg.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzR(obj, obj2, i) || zzkg.zzd(obj, j) != zzkg.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzR(obj, obj2, i) || zzkg.zzd(obj, j) != zzkg.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzR(obj, obj2, i) || zzkg.zzc(obj, j) != zzkg.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzR(obj, obj2, i) || zzkg.zzd(obj, j) != zzkg.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzR(obj, obj2, i) || zzkg.zzc(obj, j) != zzkg.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzR(obj, obj2, i) || zzkg.zzw(obj, j) != zzkg.zzw(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzR(obj, obj2, i) || !zzje.zzX(zzkg.zzf(obj, j), zzkg.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzR(obj, obj2, i) || !zzje.zzX(zzkg.zzf(obj, j), zzkg.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzR(obj, obj2, i) || !zzje.zzX(zzkg.zzf(obj, j), zzkg.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzR(obj, obj2, i) || zzkg.zzc(obj, j) != zzkg.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzR(obj, obj2, i) || zzkg.zzc(obj, j) != zzkg.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzR(obj, obj2, i) || zzkg.zzc(obj, j) != zzkg.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzR(obj, obj2, i) || zzkg.zzd(obj, j) != zzkg.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzR(obj, obj2, i) || zzkg.zzc(obj, j) != zzkg.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzR(obj, obj2, i) || zzkg.zzd(obj, j) != zzkg.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzR(obj, obj2, i) || !zzje.zzX(zzkg.zzf(obj, j), zzkg.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzX = zzje.zzX(zzkg.zzf(obj, j), zzkg.zzf(obj2, j));
                    break;
                case 50:
                    zZzX = zzje.zzX(zzkg.zzf(obj, j), zzkg.zzf(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzw = zzw(i) & 1048575;
                    if (zzkg.zzc(obj, jZzw) != zzkg.zzc(obj2, jZzw) || !zzje.zzX(zzkg.zzf(obj, j), zzkg.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    break;
            }
            if (!zZzX) {
                return false;
            }
        }
        if (!this.zzn.zzd(obj).equals(this.zzn.zzd(obj2))) {
            return false;
        }
        if (this.zzh) {
            return this.zzo.zzb(obj).equals(this.zzo.zzb(obj2));
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0099  */
    @Override // com.google.android.recaptcha.internal.zzjc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzl(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzis.zzl(java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x064e A[LOOP:2: B:181:0x064a->B:183:0x064e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0662  */
    @Override // com.google.android.recaptcha.internal.zzjc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzh(java.lang.Object r18, com.google.android.recaptcha.internal.zzjb r19, com.google.android.recaptcha.internal.zzgq r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1780
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzis.zzh(java.lang.Object, com.google.android.recaptcha.internal.zzjb, com.google.android.recaptcha.internal.zzgq):void");
    }

    private zzis(int[] iArr, Object[] objArr, int i, int i2, zzip zzipVar, int i3, boolean z, int[] iArr2, int i4, int i5, zziv zzivVar, zzid zzidVar, zzjw zzjwVar, zzgr zzgrVar, zzik zzikVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzipVar instanceof zzhf;
        this.zzp = i3;
        boolean z2 = false;
        if (zzgrVar != null && zzgrVar.zzj(zzipVar)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzj = iArr2;
        this.zzk = i4;
        this.zzl = i5;
        this.zzq = zzivVar;
        this.zzm = zzidVar;
        this.zzn = zzjwVar;
        this.zzo = zzgrVar;
        this.zzg = zzipVar;
        this.zzr = zzikVar;
    }
}
