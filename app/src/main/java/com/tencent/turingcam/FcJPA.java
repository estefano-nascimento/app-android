package com.tencent.turingcam;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes10.dex */
public class FcJPA {
    public static String a(byte[] bArr) {
        byte[] bArrDigest;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            bArrDigest = messageDigest.digest();
        } catch (NoSuchAlgorithmException unused) {
            bArrDigest = null;
        }
        return L32b7.a(bArrDigest);
    }
}
