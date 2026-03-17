package br.com.topaz.n;

import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private String a;

    public void c(String str) {
        this.a = str;
    }

    public String a(byte[] bArr, String str, byte[] bArr2) {
        return a(bArr, new SecretKeySpec(str.getBytes(), "AES/CBC/PKCS7Padding"), new IvParameterSpec(bArr2));
    }

    public String a(String str) throws a {
        SecretKeySpec secretKeySpec = new SecretKeySpec(a(32).getBytes(), "AES/ECB/PKCS7Padding");
        String strA = a(str, secretKeySpec);
        try {
            String strA2 = a(new String(Base64.encode(secretKeySpec.getEncoded(), 2)), this.a);
            byte[] bytes = strA.getBytes();
            byte[] bytes2 = strA2.getBytes();
            int length = bytes2.length + bytes.length;
            byte[] bArr = new byte[length];
            int i = 0;
            while (i < length) {
                bArr[i] = i < bytes2.length ? bytes2[i] : bytes[i - bytes2.length];
                i++;
            }
            return Base64.encodeToString(bArr, 2);
        } catch (Exception e) {
            throw new a(e);
        }
    }

    private PublicKey b(String str) {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 2)));
    }

    private String a(byte[] bArr, SecretKey secretKey, IvParameterSpec ivParameterSpec) throws a {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(2, secretKey, ivParameterSpec);
            return new String(cipher.doFinal(bArr), StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new a(e);
        }
    }

    private String a(String str, SecretKey secretKey) throws a {
        try {
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS7Padding");
            cipher.init(1, secretKey);
            return Base64.encodeToString(cipher.doFinal(str.getBytes("UTF-8")), 2);
        } catch (Exception e) {
            throw new a(e);
        }
    }

    private String a(String str, String str2) {
        byte[] bArrDoFinal;
        PublicKey publicKeyB = b(str2);
        try {
            Cipher cipher = Cipher.getInstance("RSA");
            cipher.init(1, publicKeyB);
            bArrDoFinal = cipher.doFinal(str.getBytes());
        } catch (Exception e) {
            e.printStackTrace();
            bArrDoFinal = null;
        }
        return Base64.encodeToString(bArrDoFinal, 0);
    }

    public class a extends Exception {
        public a(Exception exc) {
        }
    }

    private String a(int i) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        while (sb.length() < i) {
            sb.append(Integer.toHexString(random.nextInt()));
        }
        return sb.toString().substring(0, i);
    }
}
