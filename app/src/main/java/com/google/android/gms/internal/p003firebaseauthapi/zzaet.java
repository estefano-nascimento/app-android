package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.common.base.Ascii;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class zzaet {
    static int zza(byte[] bArr, int i, zzaes zzaesVar) throws zzags {
        int iZzj = zzj(bArr, i, zzaesVar);
        int i2 = zzaesVar.zza;
        if (i2 < 0) {
            throw zzags.zzf();
        }
        if (i2 > bArr.length - iZzj) {
            throw zzags.zzj();
        }
        if (i2 == 0) {
            zzaesVar.zzc = zzaff.zzb;
            return iZzj;
        }
        zzaesVar.zzc = zzaff.zzn(bArr, iZzj, i2);
        return iZzj + i2;
    }

    static int zzb(byte[] bArr, int i) {
        byte b = bArr[i];
        return ((bArr[i + 3] & 255) << 24) | ((bArr[i + 1] & 255) << 8) | (b & 255) | ((bArr[i + 2] & 255) << 16);
    }

    static int zzc(zzaib zzaibVar, byte[] bArr, int i, int i2, int i3, zzaes zzaesVar) throws IOException {
        Object objZze = zzaibVar.zze();
        int iZzn = zzn(objZze, zzaibVar, bArr, i, i2, i3, zzaesVar);
        zzaibVar.zzf(objZze);
        zzaesVar.zzc = objZze;
        return iZzn;
    }

    static int zzd(zzaib zzaibVar, byte[] bArr, int i, int i2, zzaes zzaesVar) throws IOException {
        Object objZze = zzaibVar.zze();
        int iZzo = zzo(objZze, zzaibVar, bArr, i, i2, zzaesVar);
        zzaibVar.zzf(objZze);
        zzaesVar.zzc = objZze;
        return iZzo;
    }

    static int zze(zzaib zzaibVar, int i, byte[] bArr, int i2, int i3, zzagp zzagpVar, zzaes zzaesVar) throws IOException {
        int iZzd = zzd(zzaibVar, bArr, i2, i3, zzaesVar);
        zzagpVar.add(zzaesVar.zzc);
        while (iZzd < i3) {
            int iZzj = zzj(bArr, iZzd, zzaesVar);
            if (i != zzaesVar.zza) {
                break;
            }
            iZzd = zzd(zzaibVar, bArr, iZzj, i3, zzaesVar);
            zzagpVar.add(zzaesVar.zzc);
        }
        return iZzd;
    }

    static int zzf(byte[] bArr, int i, zzagp zzagpVar, zzaes zzaesVar) throws IOException {
        zzagl zzaglVar = (zzagl) zzagpVar;
        int iZzj = zzj(bArr, i, zzaesVar);
        int i2 = zzaesVar.zza + iZzj;
        while (iZzj < i2) {
            iZzj = zzj(bArr, iZzj, zzaesVar);
            zzaglVar.zzf(zzaesVar.zza);
        }
        if (iZzj == i2) {
            return iZzj;
        }
        throw zzags.zzj();
    }

    static int zzg(byte[] bArr, int i, zzaes zzaesVar) throws zzags {
        int iZzj = zzj(bArr, i, zzaesVar);
        int i2 = zzaesVar.zza;
        if (i2 < 0) {
            throw zzags.zzf();
        }
        if (i2 == 0) {
            zzaesVar.zzc = "";
            return iZzj;
        }
        zzaesVar.zzc = new String(bArr, iZzj, i2, zzagq.zzb);
        return iZzj + i2;
    }

    static int zzh(byte[] bArr, int i, zzaes zzaesVar) throws zzags {
        int iZzj = zzj(bArr, i, zzaesVar);
        int i2 = zzaesVar.zza;
        if (i2 < 0) {
            throw zzags.zzf();
        }
        if (i2 == 0) {
            zzaesVar.zzc = "";
            return iZzj;
        }
        zzaesVar.zzc = zzajh.zzd(bArr, iZzj, i2);
        return iZzj + i2;
    }

    static int zzi(int i, byte[] bArr, int i2, int i3, zzait zzaitVar, zzaes zzaesVar) throws zzags {
        if ((i >>> 3) == 0) {
            throw zzags.zzc();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iZzm = zzm(bArr, i2, zzaesVar);
            zzaitVar.zzj(i, Long.valueOf(zzaesVar.zzb));
            return iZzm;
        }
        if (i4 == 1) {
            zzaitVar.zzj(i, Long.valueOf(zzp(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iZzj = zzj(bArr, i2, zzaesVar);
            int i5 = zzaesVar.zza;
            if (i5 < 0) {
                throw zzags.zzf();
            }
            if (i5 > bArr.length - iZzj) {
                throw zzags.zzj();
            }
            if (i5 == 0) {
                zzaitVar.zzj(i, zzaff.zzb);
            } else {
                zzaitVar.zzj(i, zzaff.zzn(bArr, iZzj, i5));
            }
            return iZzj + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw zzags.zzc();
            }
            zzaitVar.zzj(i, Integer.valueOf(zzb(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        zzait zzaitVarZzf = zzait.zzf();
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iZzj2 = zzj(bArr, i2, zzaesVar);
            int i8 = zzaesVar.zza;
            if (i8 == i6) {
                i7 = i8;
                i2 = iZzj2;
                break;
            }
            i7 = i8;
            i2 = zzi(i8, bArr, iZzj2, i3, zzaitVarZzf, zzaesVar);
        }
        if (i2 > i3 || i7 != i6) {
            throw zzags.zzg();
        }
        zzaitVar.zzj(i, zzaitVarZzf);
        return i2;
    }

    static int zzj(byte[] bArr, int i, zzaes zzaesVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zzk(b, bArr, i2, zzaesVar);
        }
        zzaesVar.zza = b;
        return i2;
    }

    static int zzk(int i, byte[] bArr, int i2, zzaes zzaesVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            zzaesVar.zza = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            zzaesVar.zza = i5 | (b2 << Ascii.SO);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzaesVar.zza = i7 | (b3 << Ascii.NAK);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzaesVar.zza = i9 | (b4 << Ascii.FS);
            return i10;
        }
        while (true) {
            int i11 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzaesVar.zza = i9 | ((b4 & 127) << 28);
                return i11;
            }
            i10 = i11;
        }
    }

    static int zzl(int i, byte[] bArr, int i2, int i3, zzagp zzagpVar, zzaes zzaesVar) {
        zzagl zzaglVar = (zzagl) zzagpVar;
        int iZzj = zzj(bArr, i2, zzaesVar);
        zzaglVar.zzf(zzaesVar.zza);
        while (iZzj < i3) {
            int iZzj2 = zzj(bArr, iZzj, zzaesVar);
            if (i != zzaesVar.zza) {
                break;
            }
            iZzj = zzj(bArr, iZzj2, zzaesVar);
            zzaglVar.zzf(zzaesVar.zza);
        }
        return iZzj;
    }

    static int zzm(byte[] bArr, int i, zzaes zzaesVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zzaesVar.zzb = j;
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
        zzaesVar.zzb = j2;
        return i3;
    }

    static int zzn(Object obj, zzaib zzaibVar, byte[] bArr, int i, int i2, int i3, zzaes zzaesVar) throws IOException {
        int iZzc = ((zzahs) zzaibVar).zzc(obj, bArr, i, i2, i3, zzaesVar);
        zzaesVar.zzc = obj;
        return iZzc;
    }

    static int zzo(Object obj, zzaib zzaibVar, byte[] bArr, int i, int i2, zzaes zzaesVar) throws IOException {
        int iZzk = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iZzk = zzk(i3, bArr, iZzk, zzaesVar);
            i3 = zzaesVar.zza;
        }
        int i4 = iZzk;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzags.zzj();
        }
        int i5 = i3 + i4;
        zzaibVar.zzi(obj, bArr, i4, i5, zzaesVar);
        zzaesVar.zzc = obj;
        return i5;
    }

    static long zzp(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }
}
