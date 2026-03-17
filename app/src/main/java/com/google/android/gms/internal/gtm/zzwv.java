package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes9.dex */
final class zzwv implements zzwh {
    private final zzwk zza;
    private final String zzb;
    private final Object[] zzc;
    private final int zzd;

    zzwv(zzwk zzwkVar, String str, Object[] objArr) {
        this.zza = zzwkVar;
        this.zzb = str;
        this.zzc = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.zzd = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 1;
        int i3 = 13;
        while (true) {
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 < 55296) {
                this.zzd = i | (cCharAt2 << i3);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i2++;
            }
        }
    }

    final Object[] zze() {
        return this.zzc;
    }

    final String zzd() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.gtm.zzwh
    public final int zzc() {
        return (this.zzd & 1) == 1 ? 1 : 2;
    }

    @Override // com.google.android.gms.internal.gtm.zzwh
    public final boolean zzb() {
        return (this.zzd & 2) == 2;
    }

    @Override // com.google.android.gms.internal.gtm.zzwh
    public final zzwk zza() {
        return this.zza;
    }
}
