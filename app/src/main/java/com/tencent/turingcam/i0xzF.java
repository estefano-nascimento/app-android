package com.tencent.turingcam;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class i0xzF {
    public static FP21m a(FP21m fP21m, byte[] bArr) {
        byte[] bArrA;
        byte[] bArrB;
        Object objA;
        if (bArr == null || bArr.length == 0 || (bArrA = WevD9.a(bArr, WevD9.a())) == null || bArrA.length == 0 || (bArrB = Amfcp.b(bArrA)) == null || bArrB.length == 0) {
            return fP21m;
        }
        qK8iQ qk8iq = new qK8iQ();
        new HashMap();
        HashMap map = new HashMap();
        qk8iq.a = (short) 3;
        qk8iq.d = 3;
        if (bArrB.length < 4) {
            throw new IllegalArgumentException("decode package must include size head");
        }
        try {
            tfWT8 tfwt8 = new tfWT8(bArrB, 4);
            tfwt8.b = "UTF-8";
            qk8iq.a(tfwt8);
            tfwt8.a = ByteBuffer.wrap(qk8iq.g);
            if (V7ps4.a == null) {
                HashMap<String, byte[]> map2 = new HashMap<>();
                V7ps4.a = map2;
                map2.put("", new byte[0]);
            }
            HashMap mapA = tfwt8.a((Map) V7ps4.a, 0, false);
            try {
                if (!mapA.containsKey("resp")) {
                    objA = null;
                } else if (map.containsKey("resp")) {
                    objA = map.get("resp");
                } else {
                    byte[] bArr2 = (byte[]) mapA.get("resp");
                    try {
                        tfWT8 tfwt82 = new tfWT8();
                        tfwt82.a = ByteBuffer.wrap(bArr2);
                        tfwt82.b = "UTF-8";
                        objA = tfwt82.a(fP21m, 0, true);
                        if (objA != null) {
                            map.put("resp", objA);
                        }
                    } catch (Exception e) {
                        throw new Exception(e);
                    }
                }
                return (FP21m) objA;
            } catch (Throwable unused) {
                return fP21m;
            }
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }
}
