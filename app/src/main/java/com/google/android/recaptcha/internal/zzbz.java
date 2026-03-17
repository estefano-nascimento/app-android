package com.google.android.recaptcha.internal;

import kotlin.UInt;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class zzbz {
    public static String zza(zzca zzcaVar, String str, byte b) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append((char) UInt.m1971constructorimpl(UInt.m1971constructorimpl(str.charAt(i)) ^ UInt.m1971constructorimpl(b)));
        }
        return sb.toString();
    }

    public static void zzb(zzca zzcaVar, int i, int i2) throws zzs {
        if (i != i2) {
            throw new zzs(4, 24, null);
        }
    }
}
