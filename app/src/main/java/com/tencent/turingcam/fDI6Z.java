package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public class fDI6Z {
    public static <T extends FP21m> T a(byte[] bArr, T t, boolean z) {
        if (bArr == null || t == null) {
            return null;
        }
        if (z) {
            try {
                t = (T) t.a();
            } catch (Exception unused) {
                return null;
            }
        }
        tfWT8 tfwt8 = new tfWT8(bArr);
        tfwt8.b = "UTF-8";
        t.a(tfwt8);
        return t;
    }
}
