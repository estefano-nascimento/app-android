package com.google.android.gms.internal.p003firebaseauthapi;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes9.dex */
final class zzahs<T> implements zzaib<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzajc.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzahp zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzahd zzn;
    private final zzais zzo;
    private final zzafy zzp;
    private final zzahu zzq;
    private final zzahk zzr;

    private zzahs(int[] iArr, Object[] objArr, int i, int i2, zzahp zzahpVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, zzahu zzahuVar, zzahd zzahdVar, zzais zzaisVar, zzafy zzafyVar, zzahk zzahkVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzahpVar instanceof zzagk;
        this.zzj = z;
        this.zzh = zzafyVar != null && zzafyVar.zzh(zzahpVar);
        this.zzk = iArr2;
        this.zzl = i3;
        this.zzm = i4;
        this.zzq = zzahuVar;
        this.zzn = zzahdVar;
        this.zzo = zzaisVar;
        this.zzp = zzafyVar;
        this.zzg = zzahpVar;
        this.zzr = zzahkVar;
    }

    private static long zzA(Object obj, long j) {
        return ((Long) zzajc.zzf(obj, j)).longValue();
    }

    private final zzago zzB(int i) {
        int i2 = i / 3;
        return (zzago) this.zzd[i2 + i2 + 1];
    }

    private final zzaib zzC(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzaib zzaibVar = (zzaib) this.zzd[i3];
        if (zzaibVar != null) {
            return zzaibVar;
        }
        zzaib zzaibVarZzb = zzahx.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzaibVarZzb;
        return zzaibVarZzb;
    }

    private final Object zzD(Object obj, int i, Object obj2, zzais zzaisVar, Object obj3) {
        int i2 = this.zzc[i];
        Object objZzf = zzajc.zzf(obj, zzz(i) & 1048575);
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
        zzaib zzaibVarZzC = zzC(i);
        int iZzz = zzz(i);
        if (!zzS(obj, i)) {
            return zzaibVarZzC.zze();
        }
        Object object = zzb.getObject(obj, 1048575 & iZzz);
        if (zzV(object)) {
            return object;
        }
        Object objZze = zzaibVarZzC.zze();
        if (object != null) {
            zzaibVarZzC.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzG(Object obj, int i, int i2) {
        zzaib zzaibVarZzC = zzC(i2);
        if (!zzW(obj, i, i2)) {
            return zzaibVarZzC.zze();
        }
        Object object = zzb.getObject(obj, zzz(i2) & 1048575);
        if (zzV(object)) {
            return object;
        }
        Object objZze = zzaibVarZzC.zze();
        if (object != null) {
            zzaibVarZzC.zzg(objZze, object);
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
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static void zzI(Object obj) {
        if (!zzV(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(String.valueOf(obj))));
        }
    }

    private final void zzJ(Object obj, Object obj2, int i) {
        if (zzS(obj2, i)) {
            int iZzz = zzz(i);
            Unsafe unsafe = zzb;
            long j = iZzz & 1048575;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzaib zzaibVarZzC = zzC(i);
            if (!zzS(obj, i)) {
                if (zzV(object)) {
                    Object objZze = zzaibVarZzC.zze();
                    zzaibVarZzC.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzM(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzV(object2)) {
                Object objZze2 = zzaibVarZzC.zze();
                zzaibVarZzC.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzaibVarZzC.zzg(object2, object);
        }
    }

    private final void zzK(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzW(obj2, i2, i)) {
            int iZzz = zzz(i);
            Unsafe unsafe = zzb;
            long j = iZzz & 1048575;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzaib zzaibVarZzC = zzC(i);
            if (!zzW(obj, i2, i)) {
                if (zzV(object)) {
                    Object objZze = zzaibVarZzC.zze();
                    zzaibVarZzC.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzN(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzV(object2)) {
                Object objZze2 = zzaibVarZzC.zze();
                zzaibVarZzC.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzaibVarZzC.zzg(object2, object);
        }
    }

    private final void zzL(Object obj, int i, zzaia zzaiaVar) throws IOException {
        if (zzR(i)) {
            zzajc.zzs(obj, i & 1048575, zzaiaVar.zzs());
        } else if (this.zzi) {
            zzajc.zzs(obj, i & 1048575, zzaiaVar.zzr());
        } else {
            zzajc.zzs(obj, i & 1048575, zzaiaVar.zzp());
        }
    }

    private final void zzM(Object obj, int i) {
        int iZzw = zzw(i);
        long j = 1048575 & iZzw;
        if (j == 1048575) {
            return;
        }
        zzajc.zzq(obj, j, (1 << (iZzw >>> 20)) | zzajc.zzc(obj, j));
    }

    private final void zzN(Object obj, int i, int i2) {
        zzajc.zzq(obj, zzw(i2) & 1048575, i);
    }

    private final void zzO(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzz(i) & 1048575, obj2);
        zzM(obj, i);
    }

    private final void zzP(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzz(i2) & 1048575, obj2);
        zzN(obj, i, i2);
    }

    private final boolean zzQ(Object obj, Object obj2, int i) {
        return zzS(obj, i) == zzS(obj2, i);
    }

    private static boolean zzR(int i) {
        return (i & 536870912) != 0;
    }

    private final boolean zzS(Object obj, int i) {
        int iZzw = zzw(i);
        long j = iZzw & 1048575;
        if (j != 1048575) {
            return (zzajc.zzc(obj, j) & (1 << (iZzw >>> 20))) != 0;
        }
        int iZzz = zzz(i);
        long j2 = iZzz & 1048575;
        switch (zzy(iZzz)) {
            case 0:
                return Double.doubleToRawLongBits(zzajc.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzajc.zzb(obj, j2)) != 0;
            case 2:
                return zzajc.zzd(obj, j2) != 0;
            case 3:
                return zzajc.zzd(obj, j2) != 0;
            case 4:
                return zzajc.zzc(obj, j2) != 0;
            case 5:
                return zzajc.zzd(obj, j2) != 0;
            case 6:
                return zzajc.zzc(obj, j2) != 0;
            case 7:
                return zzajc.zzw(obj, j2);
            case 8:
                Object objZzf = zzajc.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzaff) {
                    return !zzaff.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzajc.zzf(obj, j2) != null;
            case 10:
                return !zzaff.zzb.equals(zzajc.zzf(obj, j2));
            case 11:
                return zzajc.zzc(obj, j2) != 0;
            case 12:
                return zzajc.zzc(obj, j2) != 0;
            case 13:
                return zzajc.zzc(obj, j2) != 0;
            case 14:
                return zzajc.zzd(obj, j2) != 0;
            case 15:
                return zzajc.zzc(obj, j2) != 0;
            case 16:
                return zzajc.zzd(obj, j2) != 0;
            case 17:
                return zzajc.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzT(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzS(obj, i) : (i3 & i4) != 0;
    }

    private static boolean zzU(Object obj, int i, zzaib zzaibVar) {
        return zzaibVar.zzk(zzajc.zzf(obj, i & 1048575));
    }

    private static boolean zzV(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzagk) {
            return ((zzagk) obj).zzL();
        }
        return true;
    }

    private final boolean zzW(Object obj, int i, int i2) {
        return zzajc.zzc(obj, (long) (zzw(i2) & 1048575)) == i;
    }

    private static boolean zzX(Object obj, long j) {
        return ((Boolean) zzajc.zzf(obj, j)).booleanValue();
    }

    private final void zzY(zzaft zzaftVar, int i, Object obj, int i2) throws IOException {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private static final void zzZ(int i, Object obj, zzaft zzaftVar) throws IOException {
        if (obj instanceof String) {
            zzaftVar.zzF(i, (String) obj);
        } else {
            zzaftVar.zzd(i, (zzaff) obj);
        }
    }

    static zzait zzd(Object obj) {
        zzagk zzagkVar = (zzagk) obj;
        zzait zzaitVar = zzagkVar.zzc;
        if (zzaitVar != zzait.zzc()) {
            return zzaitVar;
        }
        zzait zzaitVarZzf = zzait.zzf();
        zzagkVar.zzc = zzaitVarZzf;
        return zzaitVarZzf;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x036e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static com.google.android.gms.internal.p003firebaseauthapi.zzahs zzl(java.lang.Class r33, com.google.android.gms.internal.p003firebaseauthapi.zzahm r34, com.google.android.gms.internal.p003firebaseauthapi.zzahu r35, com.google.android.gms.internal.p003firebaseauthapi.zzahd r36, com.google.android.gms.internal.p003firebaseauthapi.zzais r37, com.google.android.gms.internal.p003firebaseauthapi.zzafy r38, com.google.android.gms.internal.p003firebaseauthapi.zzahk r39) {
        /*
            Method dump skipped, instruction units count: 992
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p003firebaseauthapi.zzahs.zzl(java.lang.Class, com.google.android.gms.internal.firebase-auth-api.zzahm, com.google.android.gms.internal.firebase-auth-api.zzahu, com.google.android.gms.internal.firebase-auth-api.zzahd, com.google.android.gms.internal.firebase-auth-api.zzais, com.google.android.gms.internal.firebase-auth-api.zzafy, com.google.android.gms.internal.firebase-auth-api.zzahk):com.google.android.gms.internal.firebase-auth-api.zzahs");
    }

    private static double zzn(Object obj, long j) {
        return ((Double) zzajc.zzf(obj, j)).doubleValue();
    }

    private static float zzo(Object obj, long j) {
        return ((Float) zzajc.zzf(obj, j)).floatValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int zzp(Object obj) {
        int i;
        int iZzA;
        int iZzA2;
        int iZzB;
        int iZzA3;
        int iZzA4;
        int iZzA5;
        int iZzA6;
        int iZzt;
        boolean z;
        int iZzc;
        int iZzh;
        int iZzA7;
        int iZzA8;
        int iZzA9;
        int iZzA10;
        int iZzA11;
        int iZzA12;
        int iZzA13;
        Unsafe unsafe = zzb;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int iZzA14 = 0;
        int i5 = 0;
        while (i4 < this.zzc.length) {
            int iZzz = zzz(i4);
            int[] iArr = this.zzc;
            int i6 = iArr[i4];
            int iZzy = zzy(iZzz);
            if (iZzy <= 17) {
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
            long j = iZzz & i2;
            switch (iZzy) {
                case 0:
                    if ((i5 & i) != 0) {
                        iZzA = zzafs.zzA(i6 << 3);
                        iZzA4 = iZzA + 8;
                        iZzA14 += iZzA4;
                    }
                    break;
                case 1:
                    if ((i5 & i) != 0) {
                        iZzA2 = zzafs.zzA(i6 << 3);
                        iZzA4 = iZzA2 + 4;
                        iZzA14 += iZzA4;
                    }
                    break;
                case 2:
                    if ((i5 & i) != 0) {
                        iZzB = zzafs.zzB(unsafe.getLong(obj, j));
                        iZzA3 = zzafs.zzA(i6 << 3);
                        iZzA14 += iZzA3 + iZzB;
                    }
                    break;
                case 3:
                    if ((i5 & i) != 0) {
                        iZzB = zzafs.zzB(unsafe.getLong(obj, j));
                        iZzA3 = zzafs.zzA(i6 << 3);
                        iZzA14 += iZzA3 + iZzB;
                    }
                    break;
                case 4:
                    if ((i5 & i) != 0) {
                        iZzB = zzafs.zzx(unsafe.getInt(obj, j));
                        iZzA3 = zzafs.zzA(i6 << 3);
                        iZzA14 += iZzA3 + iZzB;
                    }
                    break;
                case 5:
                    if ((i5 & i) != 0) {
                        iZzA = zzafs.zzA(i6 << 3);
                        iZzA4 = iZzA + 8;
                        iZzA14 += iZzA4;
                    }
                    break;
                case 6:
                    if ((i5 & i) != 0) {
                        iZzA2 = zzafs.zzA(i6 << 3);
                        iZzA4 = iZzA2 + 4;
                        iZzA14 += iZzA4;
                    }
                    break;
                case 7:
                    if ((i5 & i) != 0) {
                        iZzA4 = zzafs.zzA(i6 << 3) + 1;
                        iZzA14 += iZzA4;
                    }
                    break;
                case 8:
                    if ((i5 & i) != 0) {
                        Object object = unsafe.getObject(obj, j);
                        if (!(object instanceof zzaff)) {
                            iZzB = zzafs.zzz((String) object);
                            iZzA3 = zzafs.zzA(i6 << 3);
                            iZzA14 += iZzA3 + iZzB;
                        } else {
                            int i9 = zzafs.zzf;
                            int iZzd = ((zzaff) object).zzd();
                            iZzA5 = zzafs.zzA(iZzd) + iZzd;
                            iZzA6 = zzafs.zzA(i6 << 3);
                            iZzA4 = iZzA6 + iZzA5;
                            iZzA14 += iZzA4;
                        }
                    }
                    break;
                case 9:
                    if ((i5 & i) != 0) {
                        iZzA4 = zzaid.zzn(i6, unsafe.getObject(obj, j), zzC(i4));
                        iZzA14 += iZzA4;
                    }
                    break;
                case 10:
                    if ((i5 & i) != 0) {
                        zzaff zzaffVar = (zzaff) unsafe.getObject(obj, j);
                        int i10 = zzafs.zzf;
                        int iZzd2 = zzaffVar.zzd();
                        iZzA5 = zzafs.zzA(iZzd2) + iZzd2;
                        iZzA6 = zzafs.zzA(i6 << 3);
                        iZzA4 = iZzA6 + iZzA5;
                        iZzA14 += iZzA4;
                    }
                    break;
                case 11:
                    if ((i5 & i) != 0) {
                        iZzB = zzafs.zzA(unsafe.getInt(obj, j));
                        iZzA3 = zzafs.zzA(i6 << 3);
                        iZzA14 += iZzA3 + iZzB;
                    }
                    break;
                case 12:
                    if ((i5 & i) != 0) {
                        iZzB = zzafs.zzx(unsafe.getInt(obj, j));
                        iZzA3 = zzafs.zzA(i6 << 3);
                        iZzA14 += iZzA3 + iZzB;
                    }
                    break;
                case 13:
                    if ((i5 & i) != 0) {
                        iZzA2 = zzafs.zzA(i6 << 3);
                        iZzA4 = iZzA2 + 4;
                        iZzA14 += iZzA4;
                    }
                    break;
                case 14:
                    if ((i5 & i) != 0) {
                        iZzA = zzafs.zzA(i6 << 3);
                        iZzA4 = iZzA + 8;
                        iZzA14 += iZzA4;
                    }
                    break;
                case 15:
                    if ((i5 & i) != 0) {
                        int i11 = unsafe.getInt(obj, j);
                        iZzA3 = zzafs.zzA(i6 << 3);
                        iZzB = zzafs.zzA((i11 + i11) ^ (i11 >> 31));
                        iZzA14 += iZzA3 + iZzB;
                    }
                    break;
                case 16:
                    if ((i & i5) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        iZzA14 += zzafs.zzA(i6 << 3) + zzafs.zzB((j2 + j2) ^ (j2 >> 63));
                    }
                    break;
                case 17:
                    if ((i5 & i) != 0) {
                        iZzA4 = zzafs.zzw(i6, (zzahp) unsafe.getObject(obj, j), zzC(i4));
                        iZzA14 += iZzA4;
                    }
                    break;
                case 18:
                    iZzA4 = zzaid.zzg(i6, (List) unsafe.getObject(obj, j), false);
                    iZzA14 += iZzA4;
                    break;
                case 19:
                    iZzA4 = zzaid.zze(i6, (List) unsafe.getObject(obj, j), false);
                    iZzA14 += iZzA4;
                    break;
                case 20:
                    iZzA4 = zzaid.zzl(i6, (List) unsafe.getObject(obj, j), false);
                    iZzA14 += iZzA4;
                    break;
                case 21:
                    iZzA4 = zzaid.zzw(i6, (List) unsafe.getObject(obj, j), false);
                    iZzA14 += iZzA4;
                    break;
                case 22:
                    iZzA4 = zzaid.zzj(i6, (List) unsafe.getObject(obj, j), false);
                    iZzA14 += iZzA4;
                    break;
                case 23:
                    iZzA4 = zzaid.zzg(i6, (List) unsafe.getObject(obj, j), false);
                    iZzA14 += iZzA4;
                    break;
                case 24:
                    iZzA4 = zzaid.zze(i6, (List) unsafe.getObject(obj, j), false);
                    iZzA14 += iZzA4;
                    break;
                case 25:
                    iZzA4 = zzaid.zza(i6, (List) unsafe.getObject(obj, j), false);
                    iZzA14 += iZzA4;
                    break;
                case 26:
                    iZzt = zzaid.zzt(i6, (List) unsafe.getObject(obj, j));
                    iZzA14 += iZzt;
                    break;
                case 27:
                    iZzt = zzaid.zzo(i6, (List) unsafe.getObject(obj, j), zzC(i4));
                    iZzA14 += iZzt;
                    break;
                case 28:
                    iZzt = zzaid.zzb(i6, (List) unsafe.getObject(obj, j));
                    iZzA14 += iZzt;
                    break;
                case 29:
                    iZzt = zzaid.zzu(i6, (List) unsafe.getObject(obj, j), false);
                    iZzA14 += iZzt;
                    break;
                case 30:
                    z = false;
                    iZzc = zzaid.zzc(i6, (List) unsafe.getObject(obj, j), false);
                    iZzA14 += iZzc;
                    break;
                case 31:
                    z = false;
                    iZzc = zzaid.zze(i6, (List) unsafe.getObject(obj, j), false);
                    iZzA14 += iZzc;
                    break;
                case 32:
                    z = false;
                    iZzc = zzaid.zzg(i6, (List) unsafe.getObject(obj, j), false);
                    iZzA14 += iZzc;
                    break;
                case 33:
                    z = false;
                    iZzc = zzaid.zzp(i6, (List) unsafe.getObject(obj, j), false);
                    iZzA14 += iZzc;
                    break;
                case 34:
                    z = false;
                    iZzc = zzaid.zzr(i6, (List) unsafe.getObject(obj, j), false);
                    iZzA14 += iZzc;
                    break;
                case 35:
                    iZzh = zzaid.zzh((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzA7 = zzafs.zzA(iZzh);
                        iZzA8 = zzafs.zzA(i6 << 3);
                        iZzA9 = iZzA7 + iZzA8;
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 36:
                    iZzh = zzaid.zzf((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzA7 = zzafs.zzA(iZzh);
                        iZzA8 = zzafs.zzA(i6 << 3);
                        iZzA9 = iZzA7 + iZzA8;
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 37:
                    iZzh = zzaid.zzm((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzA7 = zzafs.zzA(iZzh);
                        iZzA8 = zzafs.zzA(i6 << 3);
                        iZzA9 = iZzA7 + iZzA8;
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 38:
                    iZzh = zzaid.zzx((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzA7 = zzafs.zzA(iZzh);
                        iZzA8 = zzafs.zzA(i6 << 3);
                        iZzA9 = iZzA7 + iZzA8;
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 39:
                    iZzh = zzaid.zzk((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzA7 = zzafs.zzA(iZzh);
                        iZzA8 = zzafs.zzA(i6 << 3);
                        iZzA9 = iZzA7 + iZzA8;
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 40:
                    iZzh = zzaid.zzh((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzA7 = zzafs.zzA(iZzh);
                        iZzA8 = zzafs.zzA(i6 << 3);
                        iZzA9 = iZzA7 + iZzA8;
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 41:
                    iZzh = zzaid.zzf((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzA7 = zzafs.zzA(iZzh);
                        iZzA8 = zzafs.zzA(i6 << 3);
                        iZzA9 = iZzA7 + iZzA8;
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 42:
                    List list = (List) unsafe.getObject(obj, j);
                    int i12 = zzaid.zza;
                    iZzh = list.size();
                    if (iZzh > 0) {
                        iZzA7 = zzafs.zzA(iZzh);
                        iZzA8 = zzafs.zzA(i6 << 3);
                        iZzA9 = iZzA7 + iZzA8;
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 43:
                    iZzh = zzaid.zzv((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzA7 = zzafs.zzA(iZzh);
                        iZzA8 = zzafs.zzA(i6 << 3);
                        iZzA9 = iZzA7 + iZzA8;
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 44:
                    iZzh = zzaid.zzd((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzA7 = zzafs.zzA(iZzh);
                        iZzA8 = zzafs.zzA(i6 << 3);
                        iZzA9 = iZzA7 + iZzA8;
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 45:
                    iZzh = zzaid.zzf((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzA7 = zzafs.zzA(iZzh);
                        iZzA8 = zzafs.zzA(i6 << 3);
                        iZzA9 = iZzA7 + iZzA8;
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 46:
                    iZzh = zzaid.zzh((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzA7 = zzafs.zzA(iZzh);
                        iZzA8 = zzafs.zzA(i6 << 3);
                        iZzA9 = iZzA7 + iZzA8;
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 47:
                    iZzh = zzaid.zzq((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzA7 = zzafs.zzA(iZzh);
                        iZzA8 = zzafs.zzA(i6 << 3);
                        iZzA9 = iZzA7 + iZzA8;
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 48:
                    iZzh = zzaid.zzs((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iZzA7 = zzafs.zzA(iZzh);
                        iZzA8 = zzafs.zzA(i6 << 3);
                        iZzA9 = iZzA7 + iZzA8;
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 49:
                    iZzt = zzaid.zzi(i6, (List) unsafe.getObject(obj, j), zzC(i4));
                    iZzA14 += iZzt;
                    break;
                case 50:
                    zzahk.zza(i6, unsafe.getObject(obj, j), zzE(i4));
                    break;
                case 51:
                    if (zzW(obj, i6, i4)) {
                        iZzA10 = zzafs.zzA(i6 << 3);
                        iZzt = iZzA10 + 8;
                        iZzA14 += iZzt;
                    }
                    break;
                case 52:
                    if (zzW(obj, i6, i4)) {
                        iZzA11 = zzafs.zzA(i6 << 3);
                        iZzt = iZzA11 + 4;
                        iZzA14 += iZzt;
                    }
                    break;
                case 53:
                    if (zzW(obj, i6, i4)) {
                        iZzh = zzafs.zzB(zzA(obj, j));
                        iZzA9 = zzafs.zzA(i6 << 3);
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 54:
                    if (zzW(obj, i6, i4)) {
                        iZzh = zzafs.zzB(zzA(obj, j));
                        iZzA9 = zzafs.zzA(i6 << 3);
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 55:
                    if (zzW(obj, i6, i4)) {
                        iZzh = zzafs.zzx(zzq(obj, j));
                        iZzA9 = zzafs.zzA(i6 << 3);
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 56:
                    if (zzW(obj, i6, i4)) {
                        iZzA10 = zzafs.zzA(i6 << 3);
                        iZzt = iZzA10 + 8;
                        iZzA14 += iZzt;
                    }
                    break;
                case 57:
                    if (zzW(obj, i6, i4)) {
                        iZzA11 = zzafs.zzA(i6 << 3);
                        iZzt = iZzA11 + 4;
                        iZzA14 += iZzt;
                    }
                    break;
                case 58:
                    if (zzW(obj, i6, i4)) {
                        iZzt = zzafs.zzA(i6 << 3) + 1;
                        iZzA14 += iZzt;
                    }
                    break;
                case 59:
                    if (zzW(obj, i6, i4)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzaff) {
                            int i13 = zzafs.zzf;
                            int iZzd3 = ((zzaff) object2).zzd();
                            iZzA12 = zzafs.zzA(iZzd3) + iZzd3;
                            iZzA13 = zzafs.zzA(i6 << 3);
                            iZzt = iZzA13 + iZzA12;
                            iZzA14 += iZzt;
                        } else {
                            iZzh = zzafs.zzz((String) object2);
                            iZzA9 = zzafs.zzA(i6 << 3);
                            iZzA14 += iZzA9 + iZzh;
                        }
                    }
                    break;
                case 60:
                    if (zzW(obj, i6, i4)) {
                        iZzt = zzaid.zzn(i6, unsafe.getObject(obj, j), zzC(i4));
                        iZzA14 += iZzt;
                    }
                    break;
                case 61:
                    if (zzW(obj, i6, i4)) {
                        zzaff zzaffVar2 = (zzaff) unsafe.getObject(obj, j);
                        int i14 = zzafs.zzf;
                        int iZzd4 = zzaffVar2.zzd();
                        iZzA12 = zzafs.zzA(iZzd4) + iZzd4;
                        iZzA13 = zzafs.zzA(i6 << 3);
                        iZzt = iZzA13 + iZzA12;
                        iZzA14 += iZzt;
                    }
                    break;
                case 62:
                    if (zzW(obj, i6, i4)) {
                        iZzh = zzafs.zzA(zzq(obj, j));
                        iZzA9 = zzafs.zzA(i6 << 3);
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 63:
                    if (zzW(obj, i6, i4)) {
                        iZzh = zzafs.zzx(zzq(obj, j));
                        iZzA9 = zzafs.zzA(i6 << 3);
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 64:
                    if (zzW(obj, i6, i4)) {
                        iZzA11 = zzafs.zzA(i6 << 3);
                        iZzt = iZzA11 + 4;
                        iZzA14 += iZzt;
                    }
                    break;
                case 65:
                    if (zzW(obj, i6, i4)) {
                        iZzA10 = zzafs.zzA(i6 << 3);
                        iZzt = iZzA10 + 8;
                        iZzA14 += iZzt;
                    }
                    break;
                case 66:
                    if (zzW(obj, i6, i4)) {
                        int iZzq = zzq(obj, j);
                        iZzA9 = zzafs.zzA(i6 << 3);
                        iZzh = zzafs.zzA((iZzq + iZzq) ^ (iZzq >> 31));
                        iZzA14 += iZzA9 + iZzh;
                    }
                    break;
                case 67:
                    if (zzW(obj, i6, i4)) {
                        long jZzA = zzA(obj, j);
                        iZzA14 += zzafs.zzA(i6 << 3) + zzafs.zzB((jZzA + jZzA) ^ (jZzA >> 63));
                    }
                    break;
                case 68:
                    if (zzW(obj, i6, i4)) {
                        iZzt = zzafs.zzw(i6, (zzahp) unsafe.getObject(obj, j), zzC(i4));
                        iZzA14 += iZzt;
                    }
                    break;
            }
            i4 += 3;
            i2 = 1048575;
        }
        zzais zzaisVar = this.zzo;
        int iZza = zzaisVar.zza(zzaisVar.zzd(obj));
        if (!this.zzh) {
            return iZzA14 + iZza;
        }
        this.zzp.zza(obj);
        throw null;
    }

    private static int zzq(Object obj, long j) {
        return ((Integer) zzajc.zzf(obj, j)).intValue();
    }

    private final int zzr(Object obj, byte[] bArr, int i, int i2, int i3, long j, zzaes zzaesVar) throws IOException {
        Unsafe unsafe = zzb;
        Object objZzE = zzE(i3);
        Object object = unsafe.getObject(obj, j);
        if (zzahk.zzb(object)) {
            zzahj zzahjVarZzb = zzahj.zza().zzb();
            zzahk.zzc(zzahjVarZzb, object);
            unsafe.putObject(obj, j, zzahjVarZzb);
        }
        throw null;
    }

    private final int zzs(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzaes zzaesVar) throws IOException {
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(zzaet.zzp(bArr, i))));
                unsafe.putInt(obj, j2, i4);
                return i + 8;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(zzaet.zzb(bArr, i))));
                unsafe.putInt(obj, j2, i4);
                return i + 4;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iZzm = zzaet.zzm(bArr, i, zzaesVar);
                unsafe.putObject(obj, j, Long.valueOf(zzaesVar.zzb));
                unsafe.putInt(obj, j2, i4);
                return iZzm;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iZzj = zzaet.zzj(bArr, i, zzaesVar);
                unsafe.putObject(obj, j, Integer.valueOf(zzaesVar.zza));
                unsafe.putInt(obj, j2, i4);
                return iZzj;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(zzaet.zzp(bArr, i)));
                unsafe.putInt(obj, j2, i4);
                return i + 8;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(zzaet.zzb(bArr, i)));
                unsafe.putInt(obj, j2, i4);
                return i + 4;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iZzm2 = zzaet.zzm(bArr, i, zzaesVar);
                unsafe.putObject(obj, j, Boolean.valueOf(zzaesVar.zzb != 0));
                unsafe.putInt(obj, j2, i4);
                return iZzm2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iZzj2 = zzaet.zzj(bArr, i, zzaesVar);
                int i9 = zzaesVar.zza;
                if (i9 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !zzajh.zzf(bArr, iZzj2, iZzj2 + i9)) {
                        throw zzags.zzd();
                    }
                    unsafe.putObject(obj, j, new String(bArr, iZzj2, i9, zzagq.zzb));
                    iZzj2 += i9;
                }
                unsafe.putInt(obj, j2, i4);
                return iZzj2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                Object objZzG = zzG(obj, i4, i8);
                int iZzo = zzaet.zzo(objZzG, zzC(i8), bArr, i, i2, zzaesVar);
                zzP(obj, i4, i8, objZzG);
                return iZzo;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iZza = zzaet.zza(bArr, i, zzaesVar);
                unsafe.putObject(obj, j, zzaesVar.zzc);
                unsafe.putInt(obj, j2, i4);
                return iZza;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iZzj3 = zzaet.zzj(bArr, i, zzaesVar);
                int i10 = zzaesVar.zza;
                zzago zzagoVarZzB = zzB(i8);
                if (zzagoVarZzB == null || zzagoVarZzB.zza()) {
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
                int iZzj4 = zzaet.zzj(bArr, i, zzaesVar);
                unsafe.putObject(obj, j, Integer.valueOf(zzafl.zzF(zzaesVar.zza)));
                unsafe.putInt(obj, j2, i4);
                return iZzj4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iZzm3 = zzaet.zzm(bArr, i, zzaesVar);
                unsafe.putObject(obj, j, Long.valueOf(zzafl.zzG(zzaesVar.zzb)));
                unsafe.putInt(obj, j2, i4);
                return iZzm3;
            case 68:
                if (i5 != 3) {
                    return i;
                }
                Object objZzG2 = zzG(obj, i4, i8);
                int iZzn = zzaet.zzn(objZzG2, zzC(i8), bArr, i, i2, (i3 & (-8)) | 4, zzaesVar);
                zzP(obj, i4, i8, objZzG2);
                return iZzn;
            default:
                return i;
        }
    }

    private final int zzt(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzaes zzaesVar) throws IOException {
        int i8;
        int i9;
        int i10;
        int i11;
        int iZzj;
        int i12 = i;
        Unsafe unsafe = zzb;
        zzagp zzagpVarZzd = (zzagp) unsafe.getObject(obj, j2);
        if (!zzagpVarZzd.zzc()) {
            int size = zzagpVarZzd.size();
            zzagpVarZzd = zzagpVarZzd.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j2, zzagpVarZzd);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    zzafu zzafuVar = (zzafu) zzagpVarZzd;
                    int iZzj2 = zzaet.zzj(bArr, i12, zzaesVar);
                    int i13 = zzaesVar.zza + iZzj2;
                    while (iZzj2 < i13) {
                        zzafuVar.zze(Double.longBitsToDouble(zzaet.zzp(bArr, iZzj2)));
                        iZzj2 += 8;
                    }
                    if (iZzj2 == i13) {
                        return iZzj2;
                    }
                    throw zzags.zzj();
                }
                if (i5 == 1) {
                    zzafu zzafuVar2 = (zzafu) zzagpVarZzd;
                    zzafuVar2.zze(Double.longBitsToDouble(zzaet.zzp(bArr, i)));
                    while (true) {
                        i8 = i12 + 8;
                        if (i8 < i2) {
                            int iZzj3 = zzaet.zzj(bArr, i8, zzaesVar);
                            if (i3 == zzaesVar.zza) {
                                zzafuVar2.zze(Double.longBitsToDouble(zzaet.zzp(bArr, iZzj3)));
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
                    zzage zzageVar = (zzage) zzagpVarZzd;
                    int iZzj4 = zzaet.zzj(bArr, i12, zzaesVar);
                    int i14 = zzaesVar.zza + iZzj4;
                    while (iZzj4 < i14) {
                        zzageVar.zze(Float.intBitsToFloat(zzaet.zzb(bArr, iZzj4)));
                        iZzj4 += 4;
                    }
                    if (iZzj4 == i14) {
                        return iZzj4;
                    }
                    throw zzags.zzj();
                }
                if (i5 == 5) {
                    zzage zzageVar2 = (zzage) zzagpVarZzd;
                    zzageVar2.zze(Float.intBitsToFloat(zzaet.zzb(bArr, i)));
                    while (true) {
                        i9 = i12 + 4;
                        if (i9 < i2) {
                            int iZzj5 = zzaet.zzj(bArr, i9, zzaesVar);
                            if (i3 == zzaesVar.zza) {
                                zzageVar2.zze(Float.intBitsToFloat(zzaet.zzb(bArr, iZzj5)));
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
                    zzahe zzaheVar = (zzahe) zzagpVarZzd;
                    int iZzj6 = zzaet.zzj(bArr, i12, zzaesVar);
                    int i15 = zzaesVar.zza + iZzj6;
                    while (iZzj6 < i15) {
                        iZzj6 = zzaet.zzm(bArr, iZzj6, zzaesVar);
                        zzaheVar.zzf(zzaesVar.zzb);
                    }
                    if (iZzj6 == i15) {
                        return iZzj6;
                    }
                    throw zzags.zzj();
                }
                if (i5 == 0) {
                    zzahe zzaheVar2 = (zzahe) zzagpVarZzd;
                    int iZzm = zzaet.zzm(bArr, i12, zzaesVar);
                    zzaheVar2.zzf(zzaesVar.zzb);
                    while (iZzm < i2) {
                        int iZzj7 = zzaet.zzj(bArr, iZzm, zzaesVar);
                        if (i3 != zzaesVar.zza) {
                            return iZzm;
                        }
                        iZzm = zzaet.zzm(bArr, iZzj7, zzaesVar);
                        zzaheVar2.zzf(zzaesVar.zzb);
                    }
                    return iZzm;
                }
                return i12;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzaet.zzf(bArr, i12, zzagpVarZzd, zzaesVar);
                }
                if (i5 == 0) {
                    return zzaet.zzl(i3, bArr, i, i2, zzagpVarZzd, zzaesVar);
                }
                return i12;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    zzahe zzaheVar3 = (zzahe) zzagpVarZzd;
                    int iZzj8 = zzaet.zzj(bArr, i12, zzaesVar);
                    int i16 = zzaesVar.zza + iZzj8;
                    while (iZzj8 < i16) {
                        zzaheVar3.zzf(zzaet.zzp(bArr, iZzj8));
                        iZzj8 += 8;
                    }
                    if (iZzj8 == i16) {
                        return iZzj8;
                    }
                    throw zzags.zzj();
                }
                if (i5 == 1) {
                    zzahe zzaheVar4 = (zzahe) zzagpVarZzd;
                    zzaheVar4.zzf(zzaet.zzp(bArr, i));
                    while (true) {
                        i10 = i12 + 8;
                        if (i10 < i2) {
                            int iZzj9 = zzaet.zzj(bArr, i10, zzaesVar);
                            if (i3 == zzaesVar.zza) {
                                zzaheVar4.zzf(zzaet.zzp(bArr, iZzj9));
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
                    zzagl zzaglVar = (zzagl) zzagpVarZzd;
                    int iZzj10 = zzaet.zzj(bArr, i12, zzaesVar);
                    int i17 = zzaesVar.zza + iZzj10;
                    while (iZzj10 < i17) {
                        zzaglVar.zzf(zzaet.zzb(bArr, iZzj10));
                        iZzj10 += 4;
                    }
                    if (iZzj10 == i17) {
                        return iZzj10;
                    }
                    throw zzags.zzj();
                }
                if (i5 == 5) {
                    zzagl zzaglVar2 = (zzagl) zzagpVarZzd;
                    zzaglVar2.zzf(zzaet.zzb(bArr, i));
                    while (true) {
                        i11 = i12 + 4;
                        if (i11 < i2) {
                            int iZzj11 = zzaet.zzj(bArr, i11, zzaesVar);
                            if (i3 == zzaesVar.zza) {
                                zzaglVar2.zzf(zzaet.zzb(bArr, iZzj11));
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
                    zzaeu zzaeuVar = (zzaeu) zzagpVarZzd;
                    iZzj = zzaet.zzj(bArr, i12, zzaesVar);
                    int i18 = zzaesVar.zza + iZzj;
                    while (iZzj < i18) {
                        iZzj = zzaet.zzm(bArr, iZzj, zzaesVar);
                        zzaeuVar.zze(zzaesVar.zzb != 0);
                    }
                    if (iZzj != i18) {
                        throw zzags.zzj();
                    }
                    return iZzj;
                }
                if (i5 == 0) {
                    zzaeu zzaeuVar2 = (zzaeu) zzagpVarZzd;
                    int iZzm2 = zzaet.zzm(bArr, i12, zzaesVar);
                    zzaeuVar2.zze(zzaesVar.zzb != 0);
                    while (iZzm2 < i2) {
                        int iZzj12 = zzaet.zzj(bArr, iZzm2, zzaesVar);
                        if (i3 != zzaesVar.zza) {
                            return iZzm2;
                        }
                        iZzm2 = zzaet.zzm(bArr, iZzj12, zzaesVar);
                        zzaeuVar2.zze(zzaesVar.zzb != 0);
                    }
                    return iZzm2;
                }
                return i12;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int iZzj13 = zzaet.zzj(bArr, i12, zzaesVar);
                        int i19 = zzaesVar.zza;
                        if (i19 < 0) {
                            throw zzags.zzf();
                        }
                        if (i19 == 0) {
                            zzagpVarZzd.add("");
                        } else {
                            zzagpVarZzd.add(new String(bArr, iZzj13, i19, zzagq.zzb));
                            iZzj13 += i19;
                        }
                        while (iZzj13 < i2) {
                            int iZzj14 = zzaet.zzj(bArr, iZzj13, zzaesVar);
                            if (i3 != zzaesVar.zza) {
                                return iZzj13;
                            }
                            iZzj13 = zzaet.zzj(bArr, iZzj14, zzaesVar);
                            int i20 = zzaesVar.zza;
                            if (i20 < 0) {
                                throw zzags.zzf();
                            }
                            if (i20 == 0) {
                                zzagpVarZzd.add("");
                            } else {
                                zzagpVarZzd.add(new String(bArr, iZzj13, i20, zzagq.zzb));
                                iZzj13 += i20;
                            }
                        }
                        return iZzj13;
                    }
                    int iZzj15 = zzaet.zzj(bArr, i12, zzaesVar);
                    int i21 = zzaesVar.zza;
                    if (i21 < 0) {
                        throw zzags.zzf();
                    }
                    if (i21 == 0) {
                        zzagpVarZzd.add("");
                    } else {
                        int i22 = iZzj15 + i21;
                        if (!zzajh.zzf(bArr, iZzj15, i22)) {
                            throw zzags.zzd();
                        }
                        zzagpVarZzd.add(new String(bArr, iZzj15, i21, zzagq.zzb));
                        iZzj15 = i22;
                    }
                    while (iZzj15 < i2) {
                        int iZzj16 = zzaet.zzj(bArr, iZzj15, zzaesVar);
                        if (i3 != zzaesVar.zza) {
                            return iZzj15;
                        }
                        iZzj15 = zzaet.zzj(bArr, iZzj16, zzaesVar);
                        int i23 = zzaesVar.zza;
                        if (i23 < 0) {
                            throw zzags.zzf();
                        }
                        if (i23 == 0) {
                            zzagpVarZzd.add("");
                        } else {
                            int i24 = iZzj15 + i23;
                            if (!zzajh.zzf(bArr, iZzj15, i24)) {
                                throw zzags.zzd();
                            }
                            zzagpVarZzd.add(new String(bArr, iZzj15, i23, zzagq.zzb));
                            iZzj15 = i24;
                        }
                    }
                    return iZzj15;
                }
                return i12;
            case 27:
                if (i5 == 2) {
                    return zzaet.zze(zzC(i6), i3, bArr, i, i2, zzagpVarZzd, zzaesVar);
                }
                return i12;
            case 28:
                if (i5 == 2) {
                    int iZzj17 = zzaet.zzj(bArr, i12, zzaesVar);
                    int i25 = zzaesVar.zza;
                    if (i25 < 0) {
                        throw zzags.zzf();
                    }
                    if (i25 > bArr.length - iZzj17) {
                        throw zzags.zzj();
                    }
                    if (i25 == 0) {
                        zzagpVarZzd.add(zzaff.zzb);
                    } else {
                        zzagpVarZzd.add(zzaff.zzn(bArr, iZzj17, i25));
                        iZzj17 += i25;
                    }
                    while (iZzj17 < i2) {
                        int iZzj18 = zzaet.zzj(bArr, iZzj17, zzaesVar);
                        if (i3 != zzaesVar.zza) {
                            return iZzj17;
                        }
                        iZzj17 = zzaet.zzj(bArr, iZzj18, zzaesVar);
                        int i26 = zzaesVar.zza;
                        if (i26 < 0) {
                            throw zzags.zzf();
                        }
                        if (i26 > bArr.length - iZzj17) {
                            throw zzags.zzj();
                        }
                        if (i26 == 0) {
                            zzagpVarZzd.add(zzaff.zzb);
                        } else {
                            zzagpVarZzd.add(zzaff.zzn(bArr, iZzj17, i26));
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
                        iZzj = zzaet.zzl(i3, bArr, i, i2, zzagpVarZzd, zzaesVar);
                    }
                    return i12;
                }
                iZzj = zzaet.zzf(bArr, i12, zzagpVarZzd, zzaesVar);
                zzaid.zzB(obj, i4, zzagpVarZzd, zzB(i6), null, this.zzo);
                return iZzj;
            case 33:
            case 47:
                if (i5 == 2) {
                    zzagl zzaglVar3 = (zzagl) zzagpVarZzd;
                    int iZzj19 = zzaet.zzj(bArr, i12, zzaesVar);
                    int i27 = zzaesVar.zza + iZzj19;
                    while (iZzj19 < i27) {
                        iZzj19 = zzaet.zzj(bArr, iZzj19, zzaesVar);
                        zzaglVar3.zzf(zzafl.zzF(zzaesVar.zza));
                    }
                    if (iZzj19 == i27) {
                        return iZzj19;
                    }
                    throw zzags.zzj();
                }
                if (i5 == 0) {
                    zzagl zzaglVar4 = (zzagl) zzagpVarZzd;
                    int iZzj20 = zzaet.zzj(bArr, i12, zzaesVar);
                    zzaglVar4.zzf(zzafl.zzF(zzaesVar.zza));
                    while (iZzj20 < i2) {
                        int iZzj21 = zzaet.zzj(bArr, iZzj20, zzaesVar);
                        if (i3 != zzaesVar.zza) {
                            return iZzj20;
                        }
                        iZzj20 = zzaet.zzj(bArr, iZzj21, zzaesVar);
                        zzaglVar4.zzf(zzafl.zzF(zzaesVar.zza));
                    }
                    return iZzj20;
                }
                return i12;
            case 34:
            case 48:
                if (i5 == 2) {
                    zzahe zzaheVar5 = (zzahe) zzagpVarZzd;
                    int iZzj22 = zzaet.zzj(bArr, i12, zzaesVar);
                    int i28 = zzaesVar.zza + iZzj22;
                    while (iZzj22 < i28) {
                        iZzj22 = zzaet.zzm(bArr, iZzj22, zzaesVar);
                        zzaheVar5.zzf(zzafl.zzG(zzaesVar.zzb));
                    }
                    if (iZzj22 == i28) {
                        return iZzj22;
                    }
                    throw zzags.zzj();
                }
                if (i5 == 0) {
                    zzahe zzaheVar6 = (zzahe) zzagpVarZzd;
                    int iZzm3 = zzaet.zzm(bArr, i12, zzaesVar);
                    zzaheVar6.zzf(zzafl.zzG(zzaesVar.zzb));
                    while (iZzm3 < i2) {
                        int iZzj23 = zzaet.zzj(bArr, iZzm3, zzaesVar);
                        if (i3 != zzaesVar.zza) {
                            return iZzm3;
                        }
                        iZzm3 = zzaet.zzm(bArr, iZzj23, zzaesVar);
                        zzaheVar6.zzf(zzafl.zzG(zzaesVar.zzb));
                    }
                    return iZzm3;
                }
                return i12;
            default:
                if (i5 == 3) {
                    zzaib zzaibVarZzC = zzC(i6);
                    int i29 = (i3 & (-8)) | 4;
                    int iZzc = zzaet.zzc(zzaibVarZzC, bArr, i, i2, i29, zzaesVar);
                    zzagpVarZzd.add(zzaesVar.zzc);
                    while (iZzc < i2) {
                        int iZzj24 = zzaet.zzj(bArr, iZzc, zzaesVar);
                        if (i3 != zzaesVar.zza) {
                            return iZzc;
                        }
                        iZzc = zzaet.zzc(zzaibVarZzC, bArr, iZzj24, i2, i29, zzaesVar);
                        zzagpVarZzd.add(zzaesVar.zzc);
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

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    public final int zza(Object obj) {
        int iZzA;
        int iZzA2;
        int iZzB;
        int iZzA3;
        int iZzA4;
        int iZzA5;
        int iZzA6;
        int iZzn;
        int iZzA7;
        int iZzB2;
        int iZzA8;
        int iZzA9;
        if (!this.zzj) {
            return zzp(obj);
        }
        Unsafe unsafe = zzb;
        int i = 0;
        for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
            int iZzz = zzz(i2);
            int iZzy = zzy(iZzz);
            int i3 = this.zzc[i2];
            if (iZzy >= zzagd.DOUBLE_LIST_PACKED.zza() && iZzy <= zzagd.SINT64_LIST_PACKED.zza()) {
                int i4 = this.zzc[i2 + 2];
            }
            long j = iZzz & 1048575;
            switch (iZzy) {
                case 0:
                    if (zzS(obj, i2)) {
                        iZzA = zzafs.zzA(i3 << 3);
                        iZzn = iZzA + 8;
                        i += iZzn;
                    }
                    break;
                case 1:
                    if (zzS(obj, i2)) {
                        iZzA2 = zzafs.zzA(i3 << 3);
                        iZzn = iZzA2 + 4;
                        i += iZzn;
                    }
                    break;
                case 2:
                    if (zzS(obj, i2)) {
                        iZzB = zzafs.zzB(zzajc.zzd(obj, j));
                        iZzA3 = zzafs.zzA(i3 << 3);
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 3:
                    if (zzS(obj, i2)) {
                        iZzB = zzafs.zzB(zzajc.zzd(obj, j));
                        iZzA3 = zzafs.zzA(i3 << 3);
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 4:
                    if (zzS(obj, i2)) {
                        iZzB = zzafs.zzx(zzajc.zzc(obj, j));
                        iZzA3 = zzafs.zzA(i3 << 3);
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 5:
                    if (zzS(obj, i2)) {
                        iZzA = zzafs.zzA(i3 << 3);
                        iZzn = iZzA + 8;
                        i += iZzn;
                    }
                    break;
                case 6:
                    if (zzS(obj, i2)) {
                        iZzA2 = zzafs.zzA(i3 << 3);
                        iZzn = iZzA2 + 4;
                        i += iZzn;
                    }
                    break;
                case 7:
                    if (zzS(obj, i2)) {
                        iZzA4 = zzafs.zzA(i3 << 3);
                        iZzn = iZzA4 + 1;
                        i += iZzn;
                    }
                    break;
                case 8:
                    if (zzS(obj, i2)) {
                        Object objZzf = zzajc.zzf(obj, j);
                        if (objZzf instanceof zzaff) {
                            int i5 = zzafs.zzf;
                            int iZzd = ((zzaff) objZzf).zzd();
                            iZzA5 = zzafs.zzA(iZzd) + iZzd;
                            iZzA6 = zzafs.zzA(i3 << 3);
                            iZzn = iZzA6 + iZzA5;
                            i += iZzn;
                        } else {
                            iZzB = zzafs.zzz((String) objZzf);
                            iZzA3 = zzafs.zzA(i3 << 3);
                            i += iZzA3 + iZzB;
                        }
                    }
                    break;
                case 9:
                    if (zzS(obj, i2)) {
                        iZzn = zzaid.zzn(i3, zzajc.zzf(obj, j), zzC(i2));
                        i += iZzn;
                    }
                    break;
                case 10:
                    if (zzS(obj, i2)) {
                        zzaff zzaffVar = (zzaff) zzajc.zzf(obj, j);
                        int i6 = zzafs.zzf;
                        int iZzd2 = zzaffVar.zzd();
                        iZzA5 = zzafs.zzA(iZzd2) + iZzd2;
                        iZzA6 = zzafs.zzA(i3 << 3);
                        iZzn = iZzA6 + iZzA5;
                        i += iZzn;
                    }
                    break;
                case 11:
                    if (zzS(obj, i2)) {
                        iZzB = zzafs.zzA(zzajc.zzc(obj, j));
                        iZzA3 = zzafs.zzA(i3 << 3);
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 12:
                    if (zzS(obj, i2)) {
                        iZzB = zzafs.zzx(zzajc.zzc(obj, j));
                        iZzA3 = zzafs.zzA(i3 << 3);
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 13:
                    if (zzS(obj, i2)) {
                        iZzA2 = zzafs.zzA(i3 << 3);
                        iZzn = iZzA2 + 4;
                        i += iZzn;
                    }
                    break;
                case 14:
                    if (zzS(obj, i2)) {
                        iZzA = zzafs.zzA(i3 << 3);
                        iZzn = iZzA + 8;
                        i += iZzn;
                    }
                    break;
                case 15:
                    if (zzS(obj, i2)) {
                        int iZzc = zzajc.zzc(obj, j);
                        iZzA3 = zzafs.zzA(i3 << 3);
                        iZzB = zzafs.zzA((iZzc + iZzc) ^ (iZzc >> 31));
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 16:
                    if (zzS(obj, i2)) {
                        long jZzd = zzajc.zzd(obj, j);
                        iZzA7 = zzafs.zzA(i3 << 3);
                        iZzB2 = zzafs.zzB((jZzd >> 63) ^ (jZzd + jZzd));
                        iZzn = iZzB2 + iZzA7;
                        i += iZzn;
                    }
                    break;
                case 17:
                    if (zzS(obj, i2)) {
                        iZzn = zzafs.zzw(i3, (zzahp) zzajc.zzf(obj, j), zzC(i2));
                        i += iZzn;
                    }
                    break;
                case 18:
                    iZzn = zzaid.zzg(i3, (List) zzajc.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 19:
                    iZzn = zzaid.zze(i3, (List) zzajc.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 20:
                    iZzn = zzaid.zzl(i3, (List) zzajc.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 21:
                    iZzn = zzaid.zzw(i3, (List) zzajc.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 22:
                    iZzn = zzaid.zzj(i3, (List) zzajc.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 23:
                    iZzn = zzaid.zzg(i3, (List) zzajc.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 24:
                    iZzn = zzaid.zze(i3, (List) zzajc.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 25:
                    iZzn = zzaid.zza(i3, (List) zzajc.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 26:
                    iZzn = zzaid.zzt(i3, (List) zzajc.zzf(obj, j));
                    i += iZzn;
                    break;
                case 27:
                    iZzn = zzaid.zzo(i3, (List) zzajc.zzf(obj, j), zzC(i2));
                    i += iZzn;
                    break;
                case 28:
                    iZzn = zzaid.zzb(i3, (List) zzajc.zzf(obj, j));
                    i += iZzn;
                    break;
                case 29:
                    iZzn = zzaid.zzu(i3, (List) zzajc.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 30:
                    iZzn = zzaid.zzc(i3, (List) zzajc.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 31:
                    iZzn = zzaid.zze(i3, (List) zzajc.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 32:
                    iZzn = zzaid.zzg(i3, (List) zzajc.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 33:
                    iZzn = zzaid.zzp(i3, (List) zzajc.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 34:
                    iZzn = zzaid.zzr(i3, (List) zzajc.zzf(obj, j), false);
                    i += iZzn;
                    break;
                case 35:
                    iZzB = zzaid.zzh((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzA8 = zzafs.zzA(iZzB);
                        iZzA9 = zzafs.zzA(i3 << 3);
                        iZzA3 = iZzA8 + iZzA9;
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 36:
                    iZzB = zzaid.zzf((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzA8 = zzafs.zzA(iZzB);
                        iZzA9 = zzafs.zzA(i3 << 3);
                        iZzA3 = iZzA8 + iZzA9;
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 37:
                    iZzB = zzaid.zzm((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzA8 = zzafs.zzA(iZzB);
                        iZzA9 = zzafs.zzA(i3 << 3);
                        iZzA3 = iZzA8 + iZzA9;
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 38:
                    iZzB = zzaid.zzx((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzA8 = zzafs.zzA(iZzB);
                        iZzA9 = zzafs.zzA(i3 << 3);
                        iZzA3 = iZzA8 + iZzA9;
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 39:
                    iZzB = zzaid.zzk((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzA8 = zzafs.zzA(iZzB);
                        iZzA9 = zzafs.zzA(i3 << 3);
                        iZzA3 = iZzA8 + iZzA9;
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 40:
                    iZzB = zzaid.zzh((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzA8 = zzafs.zzA(iZzB);
                        iZzA9 = zzafs.zzA(i3 << 3);
                        iZzA3 = iZzA8 + iZzA9;
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 41:
                    iZzB = zzaid.zzf((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzA8 = zzafs.zzA(iZzB);
                        iZzA9 = zzafs.zzA(i3 << 3);
                        iZzA3 = iZzA8 + iZzA9;
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 42:
                    List list = (List) unsafe.getObject(obj, j);
                    int i7 = zzaid.zza;
                    iZzB = list.size();
                    if (iZzB > 0) {
                        iZzA8 = zzafs.zzA(iZzB);
                        iZzA9 = zzafs.zzA(i3 << 3);
                        iZzA3 = iZzA8 + iZzA9;
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 43:
                    iZzB = zzaid.zzv((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzA8 = zzafs.zzA(iZzB);
                        iZzA9 = zzafs.zzA(i3 << 3);
                        iZzA3 = iZzA8 + iZzA9;
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 44:
                    iZzB = zzaid.zzd((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzA8 = zzafs.zzA(iZzB);
                        iZzA9 = zzafs.zzA(i3 << 3);
                        iZzA3 = iZzA8 + iZzA9;
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 45:
                    iZzB = zzaid.zzf((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzA8 = zzafs.zzA(iZzB);
                        iZzA9 = zzafs.zzA(i3 << 3);
                        iZzA3 = iZzA8 + iZzA9;
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 46:
                    iZzB = zzaid.zzh((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzA8 = zzafs.zzA(iZzB);
                        iZzA9 = zzafs.zzA(i3 << 3);
                        iZzA3 = iZzA8 + iZzA9;
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 47:
                    iZzB = zzaid.zzq((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzA8 = zzafs.zzA(iZzB);
                        iZzA9 = zzafs.zzA(i3 << 3);
                        iZzA3 = iZzA8 + iZzA9;
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 48:
                    iZzB = zzaid.zzs((List) unsafe.getObject(obj, j));
                    if (iZzB > 0) {
                        iZzA8 = zzafs.zzA(iZzB);
                        iZzA9 = zzafs.zzA(i3 << 3);
                        iZzA3 = iZzA8 + iZzA9;
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 49:
                    iZzn = zzaid.zzi(i3, (List) zzajc.zzf(obj, j), zzC(i2));
                    i += iZzn;
                    break;
                case 50:
                    zzahk.zza(i3, zzajc.zzf(obj, j), zzE(i2));
                    break;
                case 51:
                    if (zzW(obj, i3, i2)) {
                        iZzA = zzafs.zzA(i3 << 3);
                        iZzn = iZzA + 8;
                        i += iZzn;
                    }
                    break;
                case 52:
                    if (zzW(obj, i3, i2)) {
                        iZzA2 = zzafs.zzA(i3 << 3);
                        iZzn = iZzA2 + 4;
                        i += iZzn;
                    }
                    break;
                case 53:
                    if (zzW(obj, i3, i2)) {
                        iZzB = zzafs.zzB(zzA(obj, j));
                        iZzA3 = zzafs.zzA(i3 << 3);
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 54:
                    if (zzW(obj, i3, i2)) {
                        iZzB = zzafs.zzB(zzA(obj, j));
                        iZzA3 = zzafs.zzA(i3 << 3);
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 55:
                    if (zzW(obj, i3, i2)) {
                        iZzB = zzafs.zzx(zzq(obj, j));
                        iZzA3 = zzafs.zzA(i3 << 3);
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 56:
                    if (zzW(obj, i3, i2)) {
                        iZzA = zzafs.zzA(i3 << 3);
                        iZzn = iZzA + 8;
                        i += iZzn;
                    }
                    break;
                case 57:
                    if (zzW(obj, i3, i2)) {
                        iZzA2 = zzafs.zzA(i3 << 3);
                        iZzn = iZzA2 + 4;
                        i += iZzn;
                    }
                    break;
                case 58:
                    if (zzW(obj, i3, i2)) {
                        iZzA4 = zzafs.zzA(i3 << 3);
                        iZzn = iZzA4 + 1;
                        i += iZzn;
                    }
                    break;
                case 59:
                    if (zzW(obj, i3, i2)) {
                        Object objZzf2 = zzajc.zzf(obj, j);
                        if (objZzf2 instanceof zzaff) {
                            int i8 = zzafs.zzf;
                            int iZzd3 = ((zzaff) objZzf2).zzd();
                            iZzA5 = zzafs.zzA(iZzd3) + iZzd3;
                            iZzA6 = zzafs.zzA(i3 << 3);
                            iZzn = iZzA6 + iZzA5;
                            i += iZzn;
                        } else {
                            iZzB = zzafs.zzz((String) objZzf2);
                            iZzA3 = zzafs.zzA(i3 << 3);
                            i += iZzA3 + iZzB;
                        }
                    }
                    break;
                case 60:
                    if (zzW(obj, i3, i2)) {
                        iZzn = zzaid.zzn(i3, zzajc.zzf(obj, j), zzC(i2));
                        i += iZzn;
                    }
                    break;
                case 61:
                    if (zzW(obj, i3, i2)) {
                        zzaff zzaffVar2 = (zzaff) zzajc.zzf(obj, j);
                        int i9 = zzafs.zzf;
                        int iZzd4 = zzaffVar2.zzd();
                        iZzA5 = zzafs.zzA(iZzd4) + iZzd4;
                        iZzA6 = zzafs.zzA(i3 << 3);
                        iZzn = iZzA6 + iZzA5;
                        i += iZzn;
                    }
                    break;
                case 62:
                    if (zzW(obj, i3, i2)) {
                        iZzB = zzafs.zzA(zzq(obj, j));
                        iZzA3 = zzafs.zzA(i3 << 3);
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 63:
                    if (zzW(obj, i3, i2)) {
                        iZzB = zzafs.zzx(zzq(obj, j));
                        iZzA3 = zzafs.zzA(i3 << 3);
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 64:
                    if (zzW(obj, i3, i2)) {
                        iZzA2 = zzafs.zzA(i3 << 3);
                        iZzn = iZzA2 + 4;
                        i += iZzn;
                    }
                    break;
                case 65:
                    if (zzW(obj, i3, i2)) {
                        iZzA = zzafs.zzA(i3 << 3);
                        iZzn = iZzA + 8;
                        i += iZzn;
                    }
                    break;
                case 66:
                    if (zzW(obj, i3, i2)) {
                        int iZzq = zzq(obj, j);
                        iZzA3 = zzafs.zzA(i3 << 3);
                        iZzB = zzafs.zzA((iZzq + iZzq) ^ (iZzq >> 31));
                        i += iZzA3 + iZzB;
                    }
                    break;
                case 67:
                    if (zzW(obj, i3, i2)) {
                        long jZzA = zzA(obj, j);
                        iZzA7 = zzafs.zzA(i3 << 3);
                        iZzB2 = zzafs.zzB((jZzA >> 63) ^ (jZzA + jZzA));
                        iZzn = iZzB2 + iZzA7;
                        i += iZzn;
                    }
                    break;
                case 68:
                    if (zzW(obj, i3, i2)) {
                        iZzn = zzafs.zzw(i3, (zzahp) zzajc.zzf(obj, j), zzC(i2));
                        i += iZzn;
                    }
                    break;
            }
        }
        zzais zzaisVar = this.zzo;
        return i + zzaisVar.zza(zzaisVar.zzd(obj));
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x01b1  */
    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzb(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 704
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p003firebaseauthapi.zzahs.zzb(java.lang.Object):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x02fe, code lost:
    
        if (r0 != r21) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x032d, code lost:
    
        if (r0 != r15) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0355, code lost:
    
        if (r0 != r15) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0357, code lost:
    
        r8 = r27;
        r12 = r28;
        r11 = r30;
        r9 = r32;
        r10 = r33;
        r5 = r19;
        r7 = r20;
        r2 = r21;
        r6 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x036b, code lost:
    
        r2 = r0;
        r7 = r20;
        r6 = r23;
        r0 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x03f4, code lost:
    
        if (r0 == r1) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x03f6, code lost:
    
        r26.putInt(r12, r0, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x03fc, code lost:
    
        r10 = r8.zzl;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0401, code lost:
    
        if (r10 >= r8.zzm) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0403, code lost:
    
        zzD(r28, r8.zzk[r10], null, r8.zzo, r28);
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0416, code lost:
    
        if (r9 != 0) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x041a, code lost:
    
        if (r6 != r31) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0421, code lost:
    
        throw com.google.android.gms.internal.p003firebaseauthapi.zzags.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0424, code lost:
    
        if (r6 > r31) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0426, code lost:
    
        if (r7 != r9) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0428, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x042d, code lost:
    
        throw com.google.android.gms.internal.p003firebaseauthapi.zzags.zzg();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final int zzc(java.lang.Object r28, byte[] r29, int r30, int r31, int r32, com.google.android.gms.internal.p003firebaseauthapi.zzaes r33) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1108
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p003firebaseauthapi.zzahs.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.firebase-auth-api.zzaes):int");
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    public final Object zze() {
        return ((zzagk) this.zzg).zzw();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzf(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p003firebaseauthapi.zzahs.zzf(java.lang.Object):void");
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    public final void zzg(Object obj, Object obj2) {
        zzI(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzz = zzz(i);
            int i2 = this.zzc[i];
            long j = iZzz & 1048575;
            switch (zzy(iZzz)) {
                case 0:
                    if (zzS(obj2, i)) {
                        zzajc.zzo(obj, j, zzajc.zza(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 1:
                    if (zzS(obj2, i)) {
                        zzajc.zzp(obj, j, zzajc.zzb(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 2:
                    if (zzS(obj2, i)) {
                        zzajc.zzr(obj, j, zzajc.zzd(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 3:
                    if (zzS(obj2, i)) {
                        zzajc.zzr(obj, j, zzajc.zzd(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 4:
                    if (zzS(obj2, i)) {
                        zzajc.zzq(obj, j, zzajc.zzc(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 5:
                    if (zzS(obj2, i)) {
                        zzajc.zzr(obj, j, zzajc.zzd(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 6:
                    if (zzS(obj2, i)) {
                        zzajc.zzq(obj, j, zzajc.zzc(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 7:
                    if (zzS(obj2, i)) {
                        zzajc.zzm(obj, j, zzajc.zzw(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 8:
                    if (zzS(obj2, i)) {
                        zzajc.zzs(obj, j, zzajc.zzf(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 9:
                    zzJ(obj, obj2, i);
                    break;
                case 10:
                    if (zzS(obj2, i)) {
                        zzajc.zzs(obj, j, zzajc.zzf(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 11:
                    if (zzS(obj2, i)) {
                        zzajc.zzq(obj, j, zzajc.zzc(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 12:
                    if (zzS(obj2, i)) {
                        zzajc.zzq(obj, j, zzajc.zzc(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 13:
                    if (zzS(obj2, i)) {
                        zzajc.zzq(obj, j, zzajc.zzc(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 14:
                    if (zzS(obj2, i)) {
                        zzajc.zzr(obj, j, zzajc.zzd(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 15:
                    if (zzS(obj2, i)) {
                        zzajc.zzq(obj, j, zzajc.zzc(obj2, j));
                        zzM(obj, i);
                    }
                    break;
                case 16:
                    if (zzS(obj2, i)) {
                        zzajc.zzr(obj, j, zzajc.zzd(obj2, j));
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
                    this.zzn.zzc(obj, obj2, j);
                    break;
                case 50:
                    int i3 = zzaid.zza;
                    zzajc.zzs(obj, j, zzahk.zzc(zzajc.zzf(obj, j), zzajc.zzf(obj2, j)));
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
                    if (zzW(obj2, i2, i)) {
                        zzajc.zzs(obj, j, zzajc.zzf(obj2, j));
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
                    if (zzW(obj2, i2, i)) {
                        zzajc.zzs(obj, j, zzajc.zzf(obj2, j));
                        zzN(obj, i2, i);
                    }
                    break;
                case 68:
                    zzK(obj, obj2, i);
                    break;
            }
        }
        zzaid.zzD(this.zzo, obj, obj2);
        if (this.zzh) {
            this.zzp.zza(obj2);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0618 A[Catch: all -> 0x0645, TryCatch #3 {all -> 0x0645, blocks: (B:154:0x05eb, B:165:0x0613, B:167:0x0618, B:168:0x061c), top: B:194:0x05eb }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0656 A[LOOP:1: B:186:0x0652->B:188:0x0656, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0622 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzh(java.lang.Object r18, com.google.android.gms.internal.p003firebaseauthapi.zzaia r19, com.google.android.gms.internal.p003firebaseauthapi.zzafx r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1788
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p003firebaseauthapi.zzahs.zzh(java.lang.Object, com.google.android.gms.internal.firebase-auth-api.zzaia, com.google.android.gms.internal.firebase-auth-api.zzafx):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x02e7, code lost:
    
        if (r0 != r24) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02eb, code lost:
    
        r4 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0318, code lost:
    
        if (r0 != r14) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0337, code lost:
    
        if (r0 != r14) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0339, code lost:
    
        r2 = r15;
        r6 = r25;
        r7 = r26;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x0098. Please report as an issue. */
    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzi(java.lang.Object r31, byte[] r32, int r33, int r34, com.google.android.gms.internal.p003firebaseauthapi.zzaes r35) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 958
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p003firebaseauthapi.zzahs.zzi(java.lang.Object, byte[], int, int, com.google.android.gms.internal.firebase-auth-api.zzaes):void");
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    public final boolean zzj(Object obj, Object obj2) {
        boolean zZzF;
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int iZzz = zzz(i);
            long j = iZzz & 1048575;
            switch (zzy(iZzz)) {
                case 0:
                    if (!zzQ(obj, obj2, i) || Double.doubleToLongBits(zzajc.zza(obj, j)) != Double.doubleToLongBits(zzajc.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzQ(obj, obj2, i) || Float.floatToIntBits(zzajc.zzb(obj, j)) != Float.floatToIntBits(zzajc.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzQ(obj, obj2, i) || zzajc.zzd(obj, j) != zzajc.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzQ(obj, obj2, i) || zzajc.zzd(obj, j) != zzajc.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzQ(obj, obj2, i) || zzajc.zzc(obj, j) != zzajc.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzQ(obj, obj2, i) || zzajc.zzd(obj, j) != zzajc.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzQ(obj, obj2, i) || zzajc.zzc(obj, j) != zzajc.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzQ(obj, obj2, i) || zzajc.zzw(obj, j) != zzajc.zzw(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzQ(obj, obj2, i) || !zzaid.zzF(zzajc.zzf(obj, j), zzajc.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzQ(obj, obj2, i) || !zzaid.zzF(zzajc.zzf(obj, j), zzajc.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzQ(obj, obj2, i) || !zzaid.zzF(zzajc.zzf(obj, j), zzajc.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzQ(obj, obj2, i) || zzajc.zzc(obj, j) != zzajc.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzQ(obj, obj2, i) || zzajc.zzc(obj, j) != zzajc.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzQ(obj, obj2, i) || zzajc.zzc(obj, j) != zzajc.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzQ(obj, obj2, i) || zzajc.zzd(obj, j) != zzajc.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzQ(obj, obj2, i) || zzajc.zzc(obj, j) != zzajc.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzQ(obj, obj2, i) || zzajc.zzd(obj, j) != zzajc.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzQ(obj, obj2, i) || !zzaid.zzF(zzajc.zzf(obj, j), zzajc.zzf(obj2, j))) {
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
                    zZzF = zzaid.zzF(zzajc.zzf(obj, j), zzajc.zzf(obj2, j));
                    break;
                case 50:
                    zZzF = zzaid.zzF(zzajc.zzf(obj, j), zzajc.zzf(obj2, j));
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
                    if (zzajc.zzc(obj, jZzw) != zzajc.zzc(obj2, jZzw) || !zzaid.zzF(zzajc.zzf(obj, j), zzajc.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    break;
            }
            if (!zZzF) {
                return false;
            }
        }
        if (!this.zzo.zzd(obj).equals(this.zzo.zzd(obj2))) {
            return false;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzp.zza(obj);
        this.zzp.zza(obj2);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x009f  */
    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzk(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p003firebaseauthapi.zzahs.zzk(java.lang.Object):boolean");
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    public final void zzm(Object obj, zzaft zzaftVar) throws IOException {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 1048575;
        if (this.zzj) {
            if (this.zzh) {
                this.zzp.zza(obj);
                throw null;
            }
            int length = this.zzc.length;
            for (int i5 = 0; i5 < length; i5 += 3) {
                int iZzz = zzz(i5);
                int i6 = this.zzc[i5];
                switch (zzy(iZzz)) {
                    case 0:
                        if (zzS(obj, i5)) {
                            zzaftVar.zzf(i6, zzajc.zza(obj, iZzz & 1048575));
                        }
                        break;
                    case 1:
                        if (zzS(obj, i5)) {
                            zzaftVar.zzo(i6, zzajc.zzb(obj, iZzz & 1048575));
                        }
                        break;
                    case 2:
                        if (zzS(obj, i5)) {
                            zzaftVar.zzt(i6, zzajc.zzd(obj, iZzz & 1048575));
                        }
                        break;
                    case 3:
                        if (zzS(obj, i5)) {
                            zzaftVar.zzJ(i6, zzajc.zzd(obj, iZzz & 1048575));
                        }
                        break;
                    case 4:
                        if (zzS(obj, i5)) {
                            zzaftVar.zzr(i6, zzajc.zzc(obj, iZzz & 1048575));
                        }
                        break;
                    case 5:
                        if (zzS(obj, i5)) {
                            zzaftVar.zzm(i6, zzajc.zzd(obj, iZzz & 1048575));
                        }
                        break;
                    case 6:
                        if (zzS(obj, i5)) {
                            zzaftVar.zzk(i6, zzajc.zzc(obj, iZzz & 1048575));
                        }
                        break;
                    case 7:
                        if (zzS(obj, i5)) {
                            zzaftVar.zzb(i6, zzajc.zzw(obj, iZzz & 1048575));
                        }
                        break;
                    case 8:
                        if (zzS(obj, i5)) {
                            zzZ(i6, zzajc.zzf(obj, iZzz & 1048575), zzaftVar);
                        }
                        break;
                    case 9:
                        if (zzS(obj, i5)) {
                            zzaftVar.zzv(i6, zzajc.zzf(obj, iZzz & 1048575), zzC(i5));
                        }
                        break;
                    case 10:
                        if (zzS(obj, i5)) {
                            zzaftVar.zzd(i6, (zzaff) zzajc.zzf(obj, iZzz & 1048575));
                        }
                        break;
                    case 11:
                        if (zzS(obj, i5)) {
                            zzaftVar.zzH(i6, zzajc.zzc(obj, iZzz & 1048575));
                        }
                        break;
                    case 12:
                        if (zzS(obj, i5)) {
                            zzaftVar.zzi(i6, zzajc.zzc(obj, iZzz & 1048575));
                        }
                        break;
                    case 13:
                        if (zzS(obj, i5)) {
                            zzaftVar.zzw(i6, zzajc.zzc(obj, iZzz & 1048575));
                        }
                        break;
                    case 14:
                        if (zzS(obj, i5)) {
                            zzaftVar.zzy(i6, zzajc.zzd(obj, iZzz & 1048575));
                        }
                        break;
                    case 15:
                        if (zzS(obj, i5)) {
                            zzaftVar.zzA(i6, zzajc.zzc(obj, iZzz & 1048575));
                        }
                        break;
                    case 16:
                        if (zzS(obj, i5)) {
                            zzaftVar.zzC(i6, zzajc.zzd(obj, iZzz & 1048575));
                        }
                        break;
                    case 17:
                        if (zzS(obj, i5)) {
                            zzaftVar.zzq(i6, zzajc.zzf(obj, iZzz & 1048575), zzC(i5));
                        }
                        break;
                    case 18:
                        zzaid.zzI(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, false);
                        break;
                    case 19:
                        zzaid.zzM(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, false);
                        break;
                    case 20:
                        zzaid.zzP(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, false);
                        break;
                    case 21:
                        zzaid.zzX(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, false);
                        break;
                    case 22:
                        zzaid.zzO(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, false);
                        break;
                    case 23:
                        zzaid.zzL(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, false);
                        break;
                    case 24:
                        zzaid.zzK(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, false);
                        break;
                    case 25:
                        zzaid.zzG(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, false);
                        break;
                    case 26:
                        zzaid.zzV(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar);
                        break;
                    case 27:
                        zzaid.zzQ(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, zzC(i5));
                        break;
                    case 28:
                        zzaid.zzH(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar);
                        break;
                    case 29:
                        zzaid.zzW(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, false);
                        break;
                    case 30:
                        zzaid.zzJ(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, false);
                        break;
                    case 31:
                        zzaid.zzR(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, false);
                        break;
                    case 32:
                        zzaid.zzS(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, false);
                        break;
                    case 33:
                        zzaid.zzT(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, false);
                        break;
                    case 34:
                        zzaid.zzU(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, false);
                        break;
                    case 35:
                        zzaid.zzI(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, true);
                        break;
                    case 36:
                        zzaid.zzM(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, true);
                        break;
                    case 37:
                        zzaid.zzP(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, true);
                        break;
                    case 38:
                        zzaid.zzX(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, true);
                        break;
                    case 39:
                        zzaid.zzO(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, true);
                        break;
                    case 40:
                        zzaid.zzL(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, true);
                        break;
                    case 41:
                        zzaid.zzK(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, true);
                        break;
                    case 42:
                        zzaid.zzG(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, true);
                        break;
                    case 43:
                        zzaid.zzW(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, true);
                        break;
                    case 44:
                        zzaid.zzJ(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, true);
                        break;
                    case 45:
                        zzaid.zzR(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, true);
                        break;
                    case 46:
                        zzaid.zzS(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, true);
                        break;
                    case 47:
                        zzaid.zzT(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, true);
                        break;
                    case 48:
                        zzaid.zzU(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, true);
                        break;
                    case 49:
                        zzaid.zzN(i6, (List) zzajc.zzf(obj, iZzz & 1048575), zzaftVar, zzC(i5));
                        break;
                    case 50:
                        zzY(zzaftVar, i6, zzajc.zzf(obj, iZzz & 1048575), i5);
                        break;
                    case 51:
                        if (zzW(obj, i6, i5)) {
                            zzaftVar.zzf(i6, zzn(obj, iZzz & 1048575));
                        }
                        break;
                    case 52:
                        if (zzW(obj, i6, i5)) {
                            zzaftVar.zzo(i6, zzo(obj, iZzz & 1048575));
                        }
                        break;
                    case 53:
                        if (zzW(obj, i6, i5)) {
                            zzaftVar.zzt(i6, zzA(obj, iZzz & 1048575));
                        }
                        break;
                    case 54:
                        if (zzW(obj, i6, i5)) {
                            zzaftVar.zzJ(i6, zzA(obj, iZzz & 1048575));
                        }
                        break;
                    case 55:
                        if (zzW(obj, i6, i5)) {
                            zzaftVar.zzr(i6, zzq(obj, iZzz & 1048575));
                        }
                        break;
                    case 56:
                        if (zzW(obj, i6, i5)) {
                            zzaftVar.zzm(i6, zzA(obj, iZzz & 1048575));
                        }
                        break;
                    case 57:
                        if (zzW(obj, i6, i5)) {
                            zzaftVar.zzk(i6, zzq(obj, iZzz & 1048575));
                        }
                        break;
                    case 58:
                        if (zzW(obj, i6, i5)) {
                            zzaftVar.zzb(i6, zzX(obj, iZzz & 1048575));
                        }
                        break;
                    case 59:
                        if (zzW(obj, i6, i5)) {
                            zzZ(i6, zzajc.zzf(obj, iZzz & 1048575), zzaftVar);
                        }
                        break;
                    case 60:
                        if (zzW(obj, i6, i5)) {
                            zzaftVar.zzv(i6, zzajc.zzf(obj, iZzz & 1048575), zzC(i5));
                        }
                        break;
                    case 61:
                        if (zzW(obj, i6, i5)) {
                            zzaftVar.zzd(i6, (zzaff) zzajc.zzf(obj, iZzz & 1048575));
                        }
                        break;
                    case 62:
                        if (zzW(obj, i6, i5)) {
                            zzaftVar.zzH(i6, zzq(obj, iZzz & 1048575));
                        }
                        break;
                    case 63:
                        if (zzW(obj, i6, i5)) {
                            zzaftVar.zzi(i6, zzq(obj, iZzz & 1048575));
                        }
                        break;
                    case 64:
                        if (zzW(obj, i6, i5)) {
                            zzaftVar.zzw(i6, zzq(obj, iZzz & 1048575));
                        }
                        break;
                    case 65:
                        if (zzW(obj, i6, i5)) {
                            zzaftVar.zzy(i6, zzA(obj, iZzz & 1048575));
                        }
                        break;
                    case 66:
                        if (zzW(obj, i6, i5)) {
                            zzaftVar.zzA(i6, zzq(obj, iZzz & 1048575));
                        }
                        break;
                    case 67:
                        if (zzW(obj, i6, i5)) {
                            zzaftVar.zzC(i6, zzA(obj, iZzz & 1048575));
                        }
                        break;
                    case 68:
                        if (zzW(obj, i6, i5)) {
                            zzaftVar.zzq(i6, zzajc.zzf(obj, iZzz & 1048575), zzC(i5));
                        }
                        break;
                }
            }
            zzais zzaisVar = this.zzo;
            zzaisVar.zzr(zzaisVar.zzd(obj), zzaftVar);
            return;
        }
        if (this.zzh) {
            this.zzp.zza(obj);
            throw null;
        }
        int length2 = this.zzc.length;
        Unsafe unsafe = zzb;
        int i7 = 0;
        int i8 = 0;
        int i9 = 1048575;
        while (i7 < length2) {
            int iZzz2 = zzz(i7);
            int[] iArr = this.zzc;
            int i10 = iArr[i7];
            int iZzy = zzy(iZzz2);
            if (iZzy <= 17) {
                int i11 = iArr[i7 + 2];
                int i12 = i11 & i4;
                if (i12 != i9) {
                    i8 = unsafe.getInt(obj, i12);
                    i9 = i12;
                }
                i = 1 << (i11 >>> 20);
            } else {
                i = i3;
            }
            long j = iZzz2 & i4;
            switch (iZzy) {
                case 0:
                    i2 = 0;
                    if ((i8 & i) != 0) {
                        zzaftVar.zzf(i10, zzajc.zza(obj, j));
                        continue;
                    }
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 1:
                    i2 = 0;
                    if ((i8 & i) != 0) {
                        zzaftVar.zzo(i10, zzajc.zzb(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 2:
                    i2 = 0;
                    if ((i8 & i) != 0) {
                        zzaftVar.zzt(i10, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 3:
                    i2 = 0;
                    if ((i8 & i) != 0) {
                        zzaftVar.zzJ(i10, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 4:
                    i2 = 0;
                    if ((i8 & i) != 0) {
                        zzaftVar.zzr(i10, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 5:
                    i2 = 0;
                    if ((i8 & i) != 0) {
                        zzaftVar.zzm(i10, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 6:
                    i2 = 0;
                    if ((i8 & i) != 0) {
                        zzaftVar.zzk(i10, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 7:
                    i2 = 0;
                    if ((i8 & i) != 0) {
                        zzaftVar.zzb(i10, zzajc.zzw(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 8:
                    i2 = 0;
                    if ((i8 & i) != 0) {
                        zzZ(i10, unsafe.getObject(obj, j), zzaftVar);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 9:
                    i2 = 0;
                    if ((i8 & i) != 0) {
                        zzaftVar.zzv(i10, unsafe.getObject(obj, j), zzC(i7));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 10:
                    i2 = 0;
                    if ((i8 & i) != 0) {
                        zzaftVar.zzd(i10, (zzaff) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 11:
                    i2 = 0;
                    if ((i8 & i) != 0) {
                        zzaftVar.zzH(i10, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 12:
                    i2 = 0;
                    if ((i8 & i) != 0) {
                        zzaftVar.zzi(i10, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 13:
                    i2 = 0;
                    if ((i8 & i) != 0) {
                        zzaftVar.zzw(i10, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 14:
                    i2 = 0;
                    if ((i8 & i) != 0) {
                        zzaftVar.zzy(i10, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 15:
                    i2 = 0;
                    if ((i8 & i) != 0) {
                        zzaftVar.zzA(i10, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 16:
                    i2 = 0;
                    if ((i8 & i) != 0) {
                        zzaftVar.zzC(i10, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 17:
                    i2 = 0;
                    if ((i8 & i) != 0) {
                        zzaftVar.zzq(i10, unsafe.getObject(obj, j), zzC(i7));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 18:
                    i2 = 0;
                    zzaid.zzI(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, false);
                    continue;
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 19:
                    i2 = 0;
                    zzaid.zzM(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, false);
                    continue;
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 20:
                    i2 = 0;
                    zzaid.zzP(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, false);
                    continue;
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 21:
                    i2 = 0;
                    zzaid.zzX(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, false);
                    continue;
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 22:
                    i2 = 0;
                    zzaid.zzO(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, false);
                    continue;
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 23:
                    i2 = 0;
                    zzaid.zzL(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, false);
                    continue;
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 24:
                    i2 = 0;
                    zzaid.zzK(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, false);
                    continue;
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 25:
                    i2 = 0;
                    zzaid.zzG(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, false);
                    continue;
                    i7 += 3;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 26:
                    zzaid.zzV(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar);
                    break;
                case 27:
                    zzaid.zzQ(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, zzC(i7));
                    break;
                case 28:
                    zzaid.zzH(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar);
                    break;
                case 29:
                    zzaid.zzW(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, false);
                    break;
                case 30:
                    zzaid.zzJ(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, false);
                    break;
                case 31:
                    zzaid.zzR(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, false);
                    break;
                case 32:
                    zzaid.zzS(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, false);
                    break;
                case 33:
                    zzaid.zzT(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, false);
                    break;
                case 34:
                    zzaid.zzU(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, false);
                    break;
                case 35:
                    zzaid.zzI(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, true);
                    break;
                case 36:
                    zzaid.zzM(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, true);
                    break;
                case 37:
                    zzaid.zzP(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, true);
                    break;
                case 38:
                    zzaid.zzX(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, true);
                    break;
                case 39:
                    zzaid.zzO(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, true);
                    break;
                case 40:
                    zzaid.zzL(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, true);
                    break;
                case 41:
                    zzaid.zzK(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, true);
                    break;
                case 42:
                    zzaid.zzG(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, true);
                    break;
                case 43:
                    zzaid.zzW(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, true);
                    break;
                case 44:
                    zzaid.zzJ(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, true);
                    break;
                case 45:
                    zzaid.zzR(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, true);
                    break;
                case 46:
                    zzaid.zzS(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, true);
                    break;
                case 47:
                    zzaid.zzT(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, true);
                    break;
                case 48:
                    zzaid.zzU(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, true);
                    break;
                case 49:
                    zzaid.zzN(this.zzc[i7], (List) unsafe.getObject(obj, j), zzaftVar, zzC(i7));
                    break;
                case 50:
                    zzY(zzaftVar, i10, unsafe.getObject(obj, j), i7);
                    break;
                case 51:
                    if (zzW(obj, i10, i7)) {
                        zzaftVar.zzf(i10, zzn(obj, j));
                    }
                    break;
                case 52:
                    if (zzW(obj, i10, i7)) {
                        zzaftVar.zzo(i10, zzo(obj, j));
                    }
                    break;
                case 53:
                    if (zzW(obj, i10, i7)) {
                        zzaftVar.zzt(i10, zzA(obj, j));
                    }
                    break;
                case 54:
                    if (zzW(obj, i10, i7)) {
                        zzaftVar.zzJ(i10, zzA(obj, j));
                    }
                    break;
                case 55:
                    if (zzW(obj, i10, i7)) {
                        zzaftVar.zzr(i10, zzq(obj, j));
                    }
                    break;
                case 56:
                    if (zzW(obj, i10, i7)) {
                        zzaftVar.zzm(i10, zzA(obj, j));
                    }
                    break;
                case 57:
                    if (zzW(obj, i10, i7)) {
                        zzaftVar.zzk(i10, zzq(obj, j));
                    }
                    break;
                case 58:
                    if (zzW(obj, i10, i7)) {
                        zzaftVar.zzb(i10, zzX(obj, j));
                    }
                    break;
                case 59:
                    if (zzW(obj, i10, i7)) {
                        zzZ(i10, unsafe.getObject(obj, j), zzaftVar);
                    }
                    break;
                case 60:
                    if (zzW(obj, i10, i7)) {
                        zzaftVar.zzv(i10, unsafe.getObject(obj, j), zzC(i7));
                    }
                    break;
                case 61:
                    if (zzW(obj, i10, i7)) {
                        zzaftVar.zzd(i10, (zzaff) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (zzW(obj, i10, i7)) {
                        zzaftVar.zzH(i10, zzq(obj, j));
                    }
                    break;
                case 63:
                    if (zzW(obj, i10, i7)) {
                        zzaftVar.zzi(i10, zzq(obj, j));
                    }
                    break;
                case 64:
                    if (zzW(obj, i10, i7)) {
                        zzaftVar.zzw(i10, zzq(obj, j));
                    }
                    break;
                case 65:
                    if (zzW(obj, i10, i7)) {
                        zzaftVar.zzy(i10, zzA(obj, j));
                    }
                    break;
                case 66:
                    if (zzW(obj, i10, i7)) {
                        zzaftVar.zzA(i10, zzq(obj, j));
                    }
                    break;
                case 67:
                    if (zzW(obj, i10, i7)) {
                        zzaftVar.zzC(i10, zzA(obj, j));
                    }
                    break;
                case 68:
                    if (zzW(obj, i10, i7)) {
                        zzaftVar.zzq(i10, unsafe.getObject(obj, j), zzC(i7));
                    }
                    break;
            }
            i2 = 0;
            i7 += 3;
            i3 = i2;
            i4 = 1048575;
        }
        zzais zzaisVar2 = this.zzo;
        zzaisVar2.zzr(zzaisVar2.zzd(obj), zzaftVar);
    }
}
