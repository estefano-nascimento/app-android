package com.tencent.turingcam;

import android.security.keystore.KeyGenParameterSpec;
import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Date;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes10.dex */
public abstract class tLlmS {

    public static class spXPg extends tLlmS {
        public KeyGenParameterSpec.Builder a;

        public spXPg(String str, int i) {
            this.a = null;
            this.a = new KeyGenParameterSpec.Builder(str, i);
        }

        @Override // com.tencent.turingcam.tLlmS
        public AlgorithmParameterSpec a() {
            return this.a.build();
        }

        @Override // com.tencent.turingcam.tLlmS
        public tLlmS b(String... strArr) {
            this.a.setSignaturePaddings(strArr);
            return this;
        }

        @Override // com.tencent.turingcam.tLlmS
        public tLlmS a(String... strArr) {
            this.a.setDigests(strArr);
            return this;
        }
    }

    public abstract tLlmS a(String... strArr);

    public abstract AlgorithmParameterSpec a();

    public abstract tLlmS b(String... strArr);

    public static tLlmS a(String str, int i) {
        return new spXPg(str, i);
    }

    public static class ShGzN extends tLlmS {
        public final String a;
        public int b;
        public String[] c;
        public String[] d;

        public ShGzN(String str, int i) {
            if (str == null) {
                throw new NullPointerException("keystoreAlias == null");
            }
            if (str.isEmpty()) {
                throw new IllegalArgumentException("keystoreAlias must not be empty");
            }
            this.a = str;
            this.b = i;
        }

        @Override // com.tencent.turingcam.tLlmS
        public AlgorithmParameterSpec a() throws ClassNotFoundException {
            Class<?> cls = Class.forName("android.security.keystore.KeyGenParameterSpec");
            Class<?> cls2 = Integer.TYPE;
            Class<?> cls3 = Boolean.TYPE;
            return (AlgorithmParameterSpec) cls.getConstructor(String.class, cls2, AlgorithmParameterSpec.class, X500Principal.class, BigInteger.class, Date.class, Date.class, Date.class, Date.class, Date.class, cls2, String[].class, String[].class, String[].class, String[].class, cls3, cls3, cls2).newInstance(this.a, -1, null, null, null, null, null, null, null, null, Integer.valueOf(this.b), this.c, null, this.d, null, Boolean.TRUE, Boolean.FALSE, -1);
        }

        @Override // com.tencent.turingcam.tLlmS
        public tLlmS b(String... strArr) {
            if (strArr.length > 0) {
                strArr = (String[]) strArr.clone();
            }
            this.d = strArr;
            return this;
        }

        @Override // com.tencent.turingcam.tLlmS
        public tLlmS a(String... strArr) {
            if (strArr.length > 0) {
                strArr = (String[]) strArr.clone();
            }
            this.c = strArr;
            return this;
        }
    }
}
