package br.com.topaz.n;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private final SecretKey a;

    public byte[] b(byte[] bArr) {
        return a(1, bArr);
    }

    public byte[] a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return new byte[0];
        }
        try {
            return a(2, bArr);
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    private byte[] a(int i, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
        cipher.init(i, this.a, new IvParameterSpec(new byte[16]));
        return cipher.doFinal(bArr);
    }

    public a(byte[] bArr) {
        this.a = new SecretKeySpec(bArr.length > 16 ? Arrays.copyOf(bArr, 16) : bArr, "AES");
    }
}
