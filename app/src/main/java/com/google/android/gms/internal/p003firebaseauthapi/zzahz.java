package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
final class zzahz implements zzahm {
    private final zzahp zza;
    private final String zzb;
    private final Object[] zzc;
    private final int zzd;

    zzahz(zzahp zzahpVar, String str, Object[] objArr) {
        this.zza = zzahpVar;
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

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahm
    public final int zzc() {
        return (this.zzd & 1) == 1 ? 1 : 2;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahm
    public final boolean zzb() {
        return (this.zzd & 2) == 2;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahm
    public final zzahp zza() {
        return this.zza;
    }
}
