package com.google.android.recaptcha.internal;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class zzjx {
    private static final zzjx zza = new zzjx(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzjx() {
        this(0, new int[8], new Object[8], true);
    }

    static zzjx zze(zzjx zzjxVar, zzjx zzjxVar2) {
        int i = zzjxVar.zzb + zzjxVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzjxVar.zzc, i);
        System.arraycopy(zzjxVar2.zzc, 0, iArrCopyOf, zzjxVar.zzb, zzjxVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzjxVar.zzd, i);
        System.arraycopy(zzjxVar2.zzd, 0, objArrCopyOf, zzjxVar.zzb, zzjxVar2.zzb);
        return new zzjx(i, iArrCopyOf, objArrCopyOf, true);
    }

    private final void zzm(int i) {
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
        if (obj == null || !(obj instanceof zzjx)) {
            return false;
        }
        zzjx zzjxVar = (zzjx) obj;
        int i = this.zzb;
        if (i == zzjxVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzjxVar.zzc;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzjxVar.zzd;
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
        int iZzz;
        int iZzy;
        int iZzy2;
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
                    iZzy2 = zzft.zzy(i5 << 3) + 8;
                } else if (i6 == 2) {
                    int iZzd = ((zzfi) this.zzd[i3]).zzd();
                    iZzy2 = zzft.zzy(i5 << 3) + zzft.zzy(iZzd) + iZzd;
                } else if (i6 == 3) {
                    iZzz = ((zzjx) this.zzd[i3]).zza();
                    int iZzy3 = zzft.zzy(i5 << 3);
                    iZzy = iZzy3 + iZzy3;
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(zzhp.zza());
                    }
                    iZzy2 = zzft.zzy(i5 << 3) + 4;
                }
                i2 += iZzy2;
            } else {
                iZzz = zzft.zzz(((Long) this.zzd[i3]).longValue());
                iZzy = zzft.zzy(i5 << 3);
            }
            iZzy2 = iZzz + iZzy;
            i2 += iZzy2;
        }
        this.zze = i2;
        return i2;
    }

    public final int zzb() {
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int iZzy = 0;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            int i3 = this.zzc[i2];
            int iZzd = ((zzfi) this.zzd[i2]).zzd();
            int iZzy2 = zzft.zzy(iZzd);
            int iZzy3 = zzft.zzy(16);
            int iZzy4 = zzft.zzy(i3 >>> 3);
            int iZzy5 = zzft.zzy(8);
            iZzy += iZzy5 + iZzy5 + iZzy3 + iZzy4 + zzft.zzy(24) + iZzy2 + iZzd;
        }
        this.zze = iZzy;
        return iZzy;
    }

    final zzjx zzd(zzjx zzjxVar) {
        if (zzjxVar.equals(zza)) {
            return this;
        }
        zzg();
        int i = this.zzb + zzjxVar.zzb;
        zzm(i);
        System.arraycopy(zzjxVar.zzc, 0, this.zzc, this.zzb, zzjxVar.zzb);
        System.arraycopy(zzjxVar.zzd, 0, this.zzd, this.zzb, zzjxVar.zzb);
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
            zzir.zzb(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }

    final void zzj(int i, Object obj) {
        zzg();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i2 = this.zzb;
        iArr[i2] = i;
        this.zzd[i2] = obj;
        this.zzb = i2 + 1;
    }

    final void zzk(zzko zzkoVar) throws IOException {
        for (int i = 0; i < this.zzb; i++) {
            zzkoVar.zzw(this.zzc[i] >>> 3, this.zzd[i]);
        }
    }

    public final void zzl(zzko zzkoVar) throws IOException {
        if (this.zzb != 0) {
            for (int i = 0; i < this.zzb; i++) {
                int i2 = this.zzc[i];
                Object obj = this.zzd[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    zzkoVar.zzt(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    zzkoVar.zzm(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    zzkoVar.zzd(i4, (zzfi) obj);
                } else if (i3 == 3) {
                    zzkoVar.zzF(i4);
                    ((zzjx) obj).zzl(zzkoVar);
                    zzkoVar.zzh(i4);
                } else {
                    if (i3 != 5) {
                        throw new RuntimeException(zzhp.zza());
                    }
                    zzkoVar.zzk(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    static zzjx zzf() {
        return new zzjx(0, new int[8], new Object[8], true);
    }

    public static zzjx zzc() {
        return zza;
    }

    private zzjx(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }
}
