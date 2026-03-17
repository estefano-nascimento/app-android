package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes9.dex */
public final class zzvj {
    public static String zza(byte[] bArr) {
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length + length);
        for (byte b : bArr) {
            sb.append("0123456789abcdef".charAt((b & 255) >> 4));
            sb.append("0123456789abcdef".charAt(b & Ascii.SI));
        }
        return sb.toString();
    }
}
