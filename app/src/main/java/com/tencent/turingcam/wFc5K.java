package com.tencent.turingcam;

import android.util.Base64;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;

/* JADX INFO: loaded from: classes10.dex */
public class wFc5K {
    public static final PublicKey a;

    static {
        PublicKey publicKeyGeneratePublic;
        try {
            publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCFr3LBMWnDCYHN5YFtp7pY0R2BdUwhKTet50LTCyGQKFNksA3HDw2X6abDJ66qM2ZX7Xr39NwAGjrbbA0NDu9E3mIaV1aRO1iQwVEMGMzQZOWLR1yJRGGXwYwp48gAqVBRulN+ZwwscCG4MGzaZUouFFaDukyFPrJx+8OubHGDewIDAQAB".getBytes(), 0)));
        } catch (Exception unused) {
            publicKeyGeneratePublic = null;
        }
        a = publicKeyGeneratePublic;
    }

    public static boolean a(String str, String str2) {
        PublicKey publicKey = a;
        if (publicKey == null) {
            return false;
        }
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(publicKey.getEncoded()));
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initVerify(publicKeyGeneratePublic);
            signature.update(str.getBytes());
            return signature.verify(Base64.decode(str2.getBytes(), 0));
        } catch (Throwable unused) {
            return false;
        }
    }
}
