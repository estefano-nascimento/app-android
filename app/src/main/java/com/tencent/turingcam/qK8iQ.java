package com.tencent.turingcam;

import com.google.common.base.Ascii;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class qK8iQ extends FP21m {
    public static byte[] k = null;
    public static Map<String, String> l = null;
    public static final /* synthetic */ boolean m = true;
    public byte[] g;
    public Map<String, String> i;
    public Map<String, String> j;
    public short a = 0;
    public byte b = 0;
    public int c = 0;
    public int d = 0;
    public String e = null;
    public String f = null;
    public int h = 0;

    @Override // com.tencent.turingcam.FP21m
    public final void a(pZZwF pzzwf) {
        pzzwf.a(this.a, 1);
        pzzwf.a(this.b, 2);
        pzzwf.a(this.c, 3);
        pzzwf.a(this.d, 4);
        pzzwf.a(this.e, 5);
        pzzwf.a(this.f, 6);
        pzzwf.a(this.g, 7);
        pzzwf.a(this.h, 8);
        pzzwf.a((Map) this.i, 9);
        pzzwf.a((Map) this.j, 10);
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            if (m) {
                return null;
            }
            throw new AssertionError();
        }
    }

    public final boolean equals(Object obj) {
        qK8iQ qk8iq = (qK8iQ) obj;
        Integer num = 1;
        return BfUKf.a(1, (int) qk8iq.a) && BfUKf.a(1, (int) qk8iq.b) && BfUKf.a(1, qk8iq.c) && BfUKf.a(1, qk8iq.d) && num.equals(qk8iq.e) && num.equals(qk8iq.f) && num.equals(qk8iq.g) && BfUKf.a(1, qk8iq.h) && num.equals(qk8iq.i) && num.equals(qk8iq.j);
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(tfWT8 tfwt8) {
        String str;
        try {
            this.a = tfwt8.a(this.a, 1, true);
            this.b = tfwt8.a(this.b, 2, true);
            this.c = tfwt8.a(this.c, 3, true);
            this.d = tfwt8.a(this.d, 4, true);
            this.e = tfwt8.b(5, true);
            this.f = tfwt8.b(6, true);
            if (k == null) {
                k = new byte[]{0};
            }
            this.g = tfwt8.a(7, true);
            this.h = tfwt8.a(this.h, 8, true);
            if (l == null) {
                HashMap map = new HashMap();
                l = map;
                map.put("", "");
            }
            this.i = (Map) tfwt8.a(l, 9, true);
            if (l == null) {
                HashMap map2 = new HashMap();
                l = map2;
                map2.put("", "");
            }
            this.j = (Map) tfwt8.a(l, 10, true);
        } catch (Exception e) {
            e.printStackTrace();
            PrintStream printStream = System.out;
            StringBuilder sbA = yMdp8.a("RequestPacket decode error ");
            byte[] bArr = this.g;
            if (bArr == null || bArr.length == 0) {
                str = null;
            } else {
                char[] cArr = new char[bArr.length * 2];
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    int i2 = i * 2;
                    char[] cArr2 = LmseU.a;
                    cArr[i2 + 1] = cArr2[b & Ascii.SI];
                    cArr[i2] = cArr2[((byte) (b >>> 4)) & Ascii.SI];
                }
                str = new String(cArr);
            }
            sbA.append(str);
            printStream.println(sbA.toString());
            throw new RuntimeException(e);
        }
    }
}
