package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes5.dex */
final class zzja implements zzim {
    private final zzip zza;
    private final String zzb;
    private final Object[] zzc;
    private final int zzd;

    zzja(zzip zzipVar, String str, Object[] objArr) {
        this.zza = zzipVar;
        this.zzb = str;
        this.zzc = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.zzd = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.zzd = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3++;
            }
        }
    }

    final Object[] zze() {
        return this.zzc;
    }

    final String zzd() {
        return this.zzb;
    }

    @Override // com.google.android.recaptcha.internal.zzim
    public final int zzc() {
        return (this.zzd & 1) != 0 ? 1 : 2;
    }

    @Override // com.google.android.recaptcha.internal.zzim
    public final boolean zzb() {
        return (this.zzd & 2) == 2;
    }

    @Override // com.google.android.recaptcha.internal.zzim
    public final zzip zza() {
        return this.zza;
    }
}
