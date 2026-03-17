package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes5.dex */
final class zzk extends zzj {
    private final char zza;

    public final String toString() {
        int i = this.zza;
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i2 = 0; i2 < 4; i2++) {
            cArr[5 - i2] = "0123456789ABCDEF".charAt(i & 15);
            i >>= 4;
        }
        return "CharMatcher.is('" + String.copyValueOf(cArr) + "')";
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzn
    public final boolean zza(char c) {
        return c == this.zza;
    }

    zzk(char c) {
        this.zza = c;
    }
}
