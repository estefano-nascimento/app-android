package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
final class zzch implements Comparable {
    private final byte[] zza;

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        zzch zzchVar = (zzch) obj;
        int length = this.zza.length;
        int length2 = zzchVar.zza.length;
        if (length != length2) {
            return length - length2;
        }
        int i = 0;
        while (true) {
            byte[] bArr = this.zza;
            if (i >= bArr.length) {
                return 0;
            }
            byte b = bArr[i];
            byte b2 = zzchVar.zza[i];
            if (b != b2) {
                return b - b2;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzch) {
            return Arrays.equals(this.zza, ((zzch) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zza);
    }

    public final String toString() {
        return zzvj.zza(this.zza);
    }
}
