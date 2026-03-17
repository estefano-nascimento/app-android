package com.tencent.turingcam;

import java.io.UnsupportedEncodingException;
import java.security.KeyFactory;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes10.dex */
public class kC0XR {
    public final ZIDl7 a = new ZIDl7();
    public flIYu b = null;

    public final void a() {
        byte[] bArrDoFinal;
        int i = L32b7.a;
        SecureRandom secureRandom = new SecureRandom();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < 16; i2++) {
            sb.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(secureRandom.nextInt(62)));
        }
        String string = sb.toString();
        ZIDl7 zIDl7 = this.a;
        try {
            if (zIDl7.a == null) {
                try {
                    zIDl7.a = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(jnpyH.a("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDAlziWKDUmUdkDq9r6lYrmX6/hlSZWpCVyPTFzaTBy/X4Jrv9/nOFq/43QR5NSvXTHjYwI5phviybZBHDaXVv5OYrxyjEAj6koZEVz65ZV7Oy6vSaTsyq9HVogzU2Vm14qUfiZbEMMttNMc6As8kZtzqWsuaTrC6+ObA3AJS9r0QIDAQAB", 0)));
                } catch (Exception unused) {
                }
            }
            ZIDl7 zIDl72 = this.a;
            byte[] bArrA = L32b7.a(string);
            try {
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(1, zIDl72.a);
                bArrDoFinal = cipher.doFinal(bArrA);
            } catch (Exception unused2) {
                bArrDoFinal = null;
            }
            pZZwF pzzwf = new pZZwF(128);
            pzzwf.b = "UTF-8";
            pzzwf.a(1, 0);
            if (bArrDoFinal != null) {
                pzzwf.a(bArrDoFinal, 1);
            }
            pzzwf.a("test_keyid", 2);
            flIYu fliyu = new flIYu(1, pzzwf.a(), string, null, 0);
            synchronized (this) {
                this.b = fliyu;
            }
        } catch (UnsupportedEncodingException unused3) {
        }
    }
}
