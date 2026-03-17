package com.google.android.gms.internal.p003firebaseauthapi;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class zzait {
    private static final zzait zza = new zzait(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzait() {
        this(0, new int[8], new Object[8], true);
    }

    static zzait zze(zzait zzaitVar, zzait zzaitVar2) {
        int i = zzaitVar.zzb + zzaitVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzaitVar.zzc, i);
        System.arraycopy(zzaitVar2.zzc, 0, iArrCopyOf, zzaitVar.zzb, zzaitVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzaitVar.zzd, i);
        System.arraycopy(zzaitVar2.zzd, 0, objArrCopyOf, zzaitVar.zzb, zzaitVar2.zzb);
        return new zzait(i, iArrCopyOf, objArrCopyOf, true);
    }

    private final void zzl(int i) {
        int[] iArr = this.zzc;
        if (i > iArr.length) {
            int i2 = this.zzb;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i);
            this.zzd = Arrays.copyOf(this.zzd, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzait)) {
            return false;
        }
        zzait zzaitVar = (zzait) obj;
        int i = this.zzb;
        if (i == zzaitVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzaitVar.zzc;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzaitVar.zzd;
                    int i3 = this.zzb;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                }
                if (iArr[i2] != iArr2[i2]) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzb;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i2 = 17;
        for (int i3 = 0; i3 < i; i3++) {
            i2 = (i2 * 31) + iArr[i3];
        }
        Object[] objArr = this.zzd;
        int i4 = this.zzb;
        for (int i5 = 0; i5 < i4; i5++) {
            iHashCode = (iHashCode * 31) + objArr[i5].hashCode();
        }
        return ((((i + 527) * 31) + i2) * 31) + iHashCode;
    }

    public final int zza() {
        int iZzB;
        int iZzA;
        int iZzA2;
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.zzd[i3]).longValue();
                    iZzA2 = zzafs.zzA(i5 << 3) + 8;
                } else if (i6 == 2) {
                    zzaff zzaffVar = (zzaff) this.zzd[i3];
                    int i7 = zzafs.zzf;
                    int iZzd = zzaffVar.zzd();
                    iZzA2 = zzafs.zzA(i5 << 3) + zzafs.zzA(iZzd) + iZzd;
                } else if (i6 == 3) {
                    int i8 = zzafs.zzf;
                    iZzB = ((zzait) this.zzd[i3]).zza();
                    int iZzA3 = zzafs.zzA(i5 << 3);
                    iZzA = iZzA3 + iZzA3;
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(zzags.zza());
                    }
                    ((Integer) this.zzd[i3]).intValue();
                    iZzA2 = zzafs.zzA(i5 << 3) + 4;
                }
                i2 += iZzA2;
            } else {
                iZzB = zzafs.zzB(((Long) this.zzd[i3]).longValue());
                iZzA = zzafs.zzA(i5 << 3);
            }
            iZzA2 = iZzB + iZzA;
            i2 += iZzA2;
        }
        this.zze = i2;
        return i2;
    }

    public final int zzb() {
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int iZzA = 0;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            int i3 = this.zzc[i2];
            zzaff zzaffVar = (zzaff) this.zzd[i2];
            int i4 = zzafs.zzf;
            int iZzd = zzaffVar.zzd();
            int iZzA2 = zzafs.zzA(iZzd);
            int iZzA3 = zzafs.zzA(16);
            int iZzA4 = zzafs.zzA(i3 >>> 3);
            int iZzA5 = zzafs.zzA(8);
            iZzA += iZzA5 + iZzA5 + iZzA3 + iZzA4 + zzafs.zzA(24) + iZzA2 + iZzd;
        }
        this.zze = iZzA;
        return iZzA;
    }

    final zzait zzd(zzait zzaitVar) {
        if (zzaitVar.equals(zza)) {
            return this;
        }
        zzg();
        int i = this.zzb + zzaitVar.zzb;
        zzl(i);
        System.arraycopy(zzaitVar.zzc, 0, this.zzc, this.zzb, zzaitVar.zzb);
        System.arraycopy(zzaitVar.zzd, 0, this.zzd, this.zzb, zzaitVar.zzb);
        this.zzb = i;
        return this;
    }

    final void zzg() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    final void zzi(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzahr.zzb(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }

    final void zzj(int i, Object obj) {
        zzg();
        zzl(this.zzb + 1);
        int[] iArr = this.zzc;
        int i2 = this.zzb;
        iArr[i2] = i;
        this.zzd[i2] = obj;
        this.zzb = i2 + 1;
    }

    public final void zzk(zzaft zzaftVar) throws IOException {
        if (this.zzb != 0) {
            for (int i = 0; i < this.zzb; i++) {
                int i2 = this.zzc[i];
                Object obj = this.zzd[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    zzaftVar.zzt(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    zzaftVar.zzm(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    zzaftVar.zzd(i4, (zzaff) obj);
                } else if (i3 == 3) {
                    zzaftVar.zzE(i4);
                    ((zzait) obj).zzk(zzaftVar);
                    zzaftVar.zzh(i4);
                } else {
                    if (i3 != 5) {
                        throw new RuntimeException(zzags.zza());
                    }
                    zzaftVar.zzk(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    static zzait zzf() {
        return new zzait(0, new int[8], new Object[8], true);
    }

    public static zzait zzc() {
        return zza;
    }

    private zzait(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }
}
