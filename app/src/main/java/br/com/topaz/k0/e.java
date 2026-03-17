package br.com.topaz.k0;

import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes2.dex */
public class e {

    public enum a {
        SHA256,
        MD5
    }

    public static String b(String str, a aVar) throws NoSuchAlgorithmException, IOException {
        byte[] bArrA = a(str, aVar);
        String string = "";
        for (byte b : bArrA) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append(Integer.toString((b & 255) + 256, 16).substring(1));
            string = sb.toString();
        }
        return string;
    }

    private static byte[] a(String str, a aVar) throws NoSuchAlgorithmException, IOException {
        int i;
        FileInputStream fileInputStream = new FileInputStream(str);
        byte[] bArr = new byte[1024];
        MessageDigest messageDigest = MessageDigest.getInstance(aVar.equals(a.SHA256) ? "SHA-256" : "MD5");
        do {
            i = fileInputStream.read(bArr);
            if (i > 0) {
                messageDigest.update(bArr, 0, i);
            }
        } while (i != -1);
        fileInputStream.close();
        return messageDigest.digest();
    }

    public static String a(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArr);
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : messageDigest.digest()) {
                stringBuffer.append(Integer.toString((b & 255) + 256, 16).substring(1));
            }
            return stringBuffer.toString();
        } catch (Exception unused) {
            return null;
        }
    }
}
