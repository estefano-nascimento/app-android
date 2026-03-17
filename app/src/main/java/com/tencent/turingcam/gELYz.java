package com.tencent.turingcam;

import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public class gELYz {
    public static final String[] a;
    public static volatile Pattern[] b;

    static {
        int[] iArr = IJMwu.f239o;
        IJMwu.a(iArr);
        int[] iArr2 = IJMwu.p;
        IJMwu.a(iArr2);
        int[] iArr3 = IJMwu.q;
        IJMwu.a(iArr3);
        int[] iArr4 = IJMwu.r;
        IJMwu.a(iArr4);
        int[] iArr5 = IJMwu.s;
        IJMwu.a(iArr5);
        int[] iArr6 = IJMwu.t;
        IJMwu.a(iArr6);
        int[] iArr7 = IJMwu.u;
        IJMwu.a(iArr7);
        int[] iArr8 = IJMwu.v;
        IJMwu.a(iArr8);
        IJMwu.a(IJMwu.w);
        int[] iArr9 = IJMwu.f240x;
        IJMwu.a(iArr9);
        IJMwu.a(IJMwu.y);
        IJMwu.a(IJMwu.z);
        IJMwu.a(IJMwu.A);
        IJMwu.a(IJMwu.B);
        IJMwu.a(IJMwu.C);
        IJMwu.a(IJMwu.D);
        int[] iArr10 = IJMwu.E;
        IJMwu.a(iArr10);
        int[] iArr11 = IJMwu.F;
        IJMwu.a(iArr11);
        int[] iArr12 = IJMwu.G;
        IJMwu.a(iArr12);
        int[] iArr13 = IJMwu.H;
        IJMwu.a(iArr13);
        int[] iArr14 = IJMwu.I;
        IJMwu.a(iArr14);
        a = new String[]{IJMwu.a(iArr), IJMwu.a(iArr2), IJMwu.a(iArr3), IJMwu.a(iArr4), IJMwu.a(iArr5), IJMwu.a(iArr6), IJMwu.a(iArr7), IJMwu.a(iArr8), IJMwu.a(iArr9), IJMwu.a(iArr10), IJMwu.a(iArr11), IJMwu.a(iArr12), IJMwu.a(iArr13), IJMwu.a(iArr14)};
        b = null;
    }

    public static Pattern[] a() {
        synchronized (gELYz.class) {
            if (b != null) {
                return b;
            }
            String[] strArr = a;
            b = new Pattern[strArr.length];
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < b.length; i++) {
                try {
                    arrayList.add(Pattern.compile(strArr[i]));
                } catch (Throwable unused) {
                }
            }
            Pattern[] patternArr = (Pattern[]) arrayList.toArray(new Pattern[0]);
            b = patternArr;
            return patternArr;
        }
    }
}
