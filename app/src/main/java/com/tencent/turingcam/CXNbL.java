package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public class CXNbL {
    public static final UMDtK<OViPc> a = new UMDtK<>(3);
    public static final UMDtK<OViPc> b = new UMDtK<>(3);
    public static final OViPc[] c = new OViPc[0];
    public static long d = 0;
    public static final A0y4R e = new spXPg();

    public class spXPg implements A0y4R {
        public void a(OViPc oViPc) {
            int i = oViPc.b;
            if (i == 2 || i == 3) {
                UMDtK<OViPc> uMDtK = CXNbL.b;
                synchronized (uMDtK) {
                    uMDtK.a(oViPc);
                }
                return;
            }
            e7l68 e7l68Var = oViPc.c;
            if (e7l68Var != null) {
                long jAbs = Math.abs(e7l68Var.a - CXNbL.d);
                CXNbL.d = System.currentTimeMillis();
                if (jAbs < 1000) {
                    return;
                }
                UMDtK<OViPc> uMDtK2 = CXNbL.a;
                synchronized (uMDtK2) {
                    uMDtK2.a(oViPc);
                }
            }
        }
    }
}
