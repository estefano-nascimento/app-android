package com.google.android.recaptcha.internal;

import com.google.common.base.Ascii;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class zzew {
    static int zza(byte[] bArr, int i, zzev zzevVar) throws zzhp {
        int iZzj = zzj(bArr, i, zzevVar);
        int i2 = zzevVar.zza;
        if (i2 < 0) {
            throw zzhp.zzf();
        }
        if (i2 > bArr.length - iZzj) {
            throw zzhp.zzj();
        }
        if (i2 == 0) {
            zzevVar.zzc = zzfi.zzb;
            return iZzj;
        }
        zzevVar.zzc = zzfi.zzm(bArr, iZzj, i2);
        return iZzj + i2;
    }

    static int zzb(byte[] bArr, int i) {
        byte b = bArr[i];
        return ((bArr[i + 3] & 255) << 24) | ((bArr[i + 1] & 255) << 8) | (b & 255) | ((bArr[i + 2] & 255) << 16);
    }

    static int zzc(zzjc zzjcVar, byte[] bArr, int i, int i2, int i3, zzev zzevVar) throws IOException {
        Object objZze = zzjcVar.zze();
        int iZzn = zzn(objZze, zzjcVar, bArr, i, i2, i3, zzevVar);
        zzjcVar.zzf(objZze);
        zzevVar.zzc = objZze;
        return iZzn;
    }

    static int zzd(zzjc zzjcVar, byte[] bArr, int i, int i2, zzev zzevVar) throws IOException {
        Object objZze = zzjcVar.zze();
        int iZzo = zzo(objZze, zzjcVar, bArr, i, i2, zzevVar);
        zzjcVar.zzf(objZze);
        zzevVar.zzc = objZze;
        return iZzo;
    }

    static int zze(zzjc zzjcVar, int i, byte[] bArr, int i2, int i3, zzhm zzhmVar, zzev zzevVar) throws IOException {
        int iZzd = zzd(zzjcVar, bArr, i2, i3, zzevVar);
        zzhmVar.add(zzevVar.zzc);
        while (iZzd < i3) {
            int iZzj = zzj(bArr, iZzd, zzevVar);
            if (i != zzevVar.zza) {
                break;
            }
            iZzd = zzd(zzjcVar, bArr, iZzj, i3, zzevVar);
            zzhmVar.add(zzevVar.zzc);
        }
        return iZzd;
    }

    static int zzf(byte[] bArr, int i, zzhm zzhmVar, zzev zzevVar) throws IOException {
        zzhg zzhgVar = (zzhg) zzhmVar;
        int iZzj = zzj(bArr, i, zzevVar);
        int i2 = zzevVar.zza + iZzj;
        while (iZzj < i2) {
            iZzj = zzj(bArr, iZzj, zzevVar);
            zzhgVar.zzg(zzevVar.zza);
        }
        if (iZzj == i2) {
            return iZzj;
        }
        throw zzhp.zzj();
    }

    static int zzg(byte[] bArr, int i, zzev zzevVar) throws zzhp {
        int iZzj = zzj(bArr, i, zzevVar);
        int i2 = zzevVar.zza;
        if (i2 < 0) {
            throw zzhp.zzf();
        }
        if (i2 == 0) {
            zzevVar.zzc = "";
            return iZzj;
        }
        zzevVar.zzc = new String(bArr, iZzj, i2, zzhn.zzb);
        return iZzj + i2;
    }

    static int zzh(byte[] bArr, int i, zzev zzevVar) throws zzhp {
        int iZzj = zzj(bArr, i, zzevVar);
        int i2 = zzevVar.zza;
        if (i2 < 0) {
            throw zzhp.zzf();
        }
        if (i2 == 0) {
            zzevVar.zzc = "";
            return iZzj;
        }
        zzevVar.zzc = zzkl.zzd(bArr, iZzj, i2);
        return iZzj + i2;
    }

    static int zzi(int i, byte[] bArr, int i2, int i3, zzjx zzjxVar, zzev zzevVar) throws zzhp {
        if ((i >>> 3) == 0) {
            throw zzhp.zzc();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iZzm = zzm(bArr, i2, zzevVar);
            zzjxVar.zzj(i, Long.valueOf(zzevVar.zzb));
            return iZzm;
        }
        if (i4 == 1) {
            zzjxVar.zzj(i, Long.valueOf(zzq(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iZzj = zzj(bArr, i2, zzevVar);
            int i5 = zzevVar.zza;
            if (i5 < 0) {
                throw zzhp.zzf();
            }
            if (i5 > bArr.length - iZzj) {
                throw zzhp.zzj();
            }
            if (i5 == 0) {
                zzjxVar.zzj(i, zzfi.zzb);
            } else {
                zzjxVar.zzj(i, zzfi.zzm(bArr, iZzj, i5));
            }
            return iZzj + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw zzhp.zzc();
            }
            zzjxVar.zzj(i, Integer.valueOf(zzb(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        zzjx zzjxVarZzf = zzjx.zzf();
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iZzj2 = zzj(bArr, i2, zzevVar);
            int i8 = zzevVar.zza;
            if (i8 == i6) {
                i7 = i8;
                i2 = iZzj2;
                break;
            }
            i7 = i8;
            i2 = zzi(i8, bArr, iZzj2, i3, zzjxVarZzf, zzevVar);
        }
        if (i2 > i3 || i7 != i6) {
            throw zzhp.zzg();
        }
        zzjxVar.zzj(i, zzjxVarZzf);
        return i2;
    }

    static int zzj(byte[] bArr, int i, zzev zzevVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zzk(b, bArr, i2, zzevVar);
        }
        zzevVar.zza = b;
        return i2;
    }

    static int zzk(int i, byte[] bArr, int i2, zzev zzevVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            zzevVar.zza = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            zzevVar.zza = i5 | (b2 << Ascii.SO);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzevVar.zza = i7 | (b3 << Ascii.NAK);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzevVar.zza = i9 | (b4 << Ascii.FS);
            return i10;
        }
        while (true) {
            int i11 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzevVar.zza = i9 | ((b4 & 127) << 28);
                return i11;
            }
            i10 = i11;
        }
    }

    static int zzl(int i, byte[] bArr, int i2, int i3, zzhm zzhmVar, zzev zzevVar) {
        zzhg zzhgVar = (zzhg) zzhmVar;
        int iZzj = zzj(bArr, i2, zzevVar);
        zzhgVar.zzg(zzevVar.zza);
        while (iZzj < i3) {
            int iZzj2 = zzj(bArr, iZzj, zzevVar);
            if (i != zzevVar.zza) {
                break;
            }
            iZzj = zzj(bArr, iZzj2, zzevVar);
            zzhgVar.zzg(zzevVar.zza);
        }
        return iZzj;
    }

    static int zzm(byte[] bArr, int i, zzev zzevVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zzevVar.zzb = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            b = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b & 127)) << i4;
            i3++;
        }
        zzevVar.zzb = j2;
        return i3;
    }

    static int zzn(Object obj, zzjc zzjcVar, byte[] bArr, int i, int i2, int i3, zzev zzevVar) throws IOException {
        int iZzc = ((zzis) zzjcVar).zzc(obj, bArr, i, i2, i3, zzevVar);
        zzevVar.zzc = obj;
        return iZzc;
    }

    static int zzo(Object obj, zzjc zzjcVar, byte[] bArr, int i, int i2, zzev zzevVar) throws IOException {
        int iZzk = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iZzk = zzk(i3, bArr, iZzk, zzevVar);
            i3 = zzevVar.zza;
        }
        int i4 = iZzk;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzhp.zzj();
        }
        int i5 = i3 + i4;
        zzjcVar.zzi(obj, bArr, i4, i5, zzevVar);
        zzevVar.zzc = obj;
        return i5;
    }

    static long zzq(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    static int zzp(int i, byte[] bArr, int i2, int i3, zzev zzevVar) throws zzhp {
        if ((i >>> 3) == 0) {
            throw zzhp.zzc();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return zzm(bArr, i2, zzevVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return zzj(bArr, i2, zzevVar) + zzevVar.zza;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw zzhp.zzc();
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = zzj(bArr, i2, zzevVar);
            i6 = zzevVar.zza;
            if (i6 == i5) {
                break;
            }
            i2 = zzp(i6, bArr, i2, i3, zzevVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw zzhp.zzg();
        }
        return i2;
    }
}
