package com.tencent.turingface.sdk.mfa_pri;

/* JADX INFO: loaded from: classes10.dex */
public class z5VDt {
    public static final z5VDt a = new z5VDt();

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.turingcam.jfo8q a(int r9, byte[] r10, int r11, int r12, com.tencent.turingcam.RYhXO r13) {
        /*
            r8 = this;
            com.tencent.turingcam.Ww1Z6<com.tencent.turingface.sdk.mfa_pri.B9LVG> r0 = com.tencent.turingface.sdk.mfa_pri.B9LVG.c
            java.lang.Object r0 = r0.b()
            com.tencent.turingface.sdk.mfa_pri.B9LVG r0 = (com.tencent.turingface.sdk.mfa_pri.B9LVG) r0
            monitor-enter(r0)
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L95
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.b     // Catch: java.lang.Throwable -> L92
            boolean r1 = r1.get()     // Catch: java.lang.Throwable -> L92
            if (r1 == 0) goto L8a
            java.lang.Object r1 = new java.lang.Object     // Catch: java.lang.Throwable -> L92
            r1.<init>()     // Catch: java.lang.Throwable -> L92
            java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference     // Catch: java.lang.Throwable -> L92
            r2.<init>()     // Catch: java.lang.Throwable -> L92
            java.util.concurrent.atomic.AtomicBoolean r3 = new java.util.concurrent.atomic.AtomicBoolean     // Catch: java.lang.Throwable -> L92
            r4 = 0
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L92
            com.tencent.turingface.sdk.mfa_pri.y8N3A$spXPg r5 = new com.tencent.turingface.sdk.mfa_pri.y8N3A$spXPg     // Catch: java.lang.Throwable -> L92
            r5.<init>()     // Catch: java.lang.Throwable -> L92
            r6 = -4
            r5.a = r6     // Catch: java.lang.Throwable -> L92
            com.tencent.turingface.sdk.mfa_pri.y8N3A r6 = new com.tencent.turingface.sdk.mfa_pri.y8N3A     // Catch: java.lang.Throwable -> L92
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L92
            r2.set(r6)     // Catch: java.lang.Throwable -> L92
            com.tencent.turingface.sdk.mfa_pri.kwCJn r5 = new com.tencent.turingface.sdk.mfa_pri.kwCJn     // Catch: java.lang.Throwable -> L92
            r5.<init>(r3, r2, r1)     // Catch: java.lang.Throwable -> L92
            com.tencent.turingface.sdk.mfa_pri.B9LVG$ShGzN r6 = r0.a     // Catch: java.lang.Throwable -> L92
            com.tencent.turingface.sdk.mfa_pri.kWj12$spXPg r7 = new com.tencent.turingface.sdk.mfa_pri.kWj12$spXPg     // Catch: java.lang.Throwable -> L92
            r7.<init>(r11, r12, r9)     // Catch: java.lang.Throwable -> L92
            r9 = 0
            r7.d = r9     // Catch: java.lang.Throwable -> L92
            r7.e = r10     // Catch: java.lang.Throwable -> L92
            r7.f = r9     // Catch: java.lang.Throwable -> L92
            r7.a = r5     // Catch: java.lang.Throwable -> L92
            r7.h = r13     // Catch: java.lang.Throwable -> L92
            com.tencent.turingface.sdk.mfa_pri.kWj12 r9 = new com.tencent.turingface.sdk.mfa_pri.kWj12     // Catch: java.lang.Throwable -> L92
            r9.<init>(r7)     // Catch: java.lang.Throwable -> L92
            r10 = 2
            android.os.Message r9 = android.os.Message.obtain(r6, r10, r9)     // Catch: java.lang.Throwable -> L92
            r9.sendToTarget()     // Catch: java.lang.Throwable -> L92
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L92
            r9 = 200000(0x30d40, double:9.8813E-319)
            r1.wait(r9)     // Catch: java.lang.Throwable -> L5e java.lang.InterruptedException -> L61
            goto L61
        L5e:
            r9 = move-exception
            monitor-exit(r1)
            throw r9     // Catch: java.lang.Throwable -> L92
        L61:
            monitor-exit(r1)
            r9 = 1
            r3.set(r9)     // Catch: java.lang.Throwable -> L92
            java.lang.Object r9 = r2.get()     // Catch: java.lang.Throwable -> L92
            com.tencent.turingface.sdk.mfa_pri.y8N3A r9 = (com.tencent.turingface.sdk.mfa_pri.y8N3A) r9     // Catch: java.lang.Throwable -> L92
            monitor-exit(r0)
            monitor-exit(r0)
            int r10 = r9.a
            if (r10 == 0) goto L82
            int r11 = r9.b
            int r9 = r9.c
            com.tencent.turingcam.jfo8q r12 = new com.tencent.turingcam.jfo8q
            r13 = 40000(0x9c40, float:5.6052E-41)
            int r10 = r10 - r13
            byte[] r13 = com.tencent.turingcam.jfo8q.e
            r12.<init>(r10, r13, r11, r9)
            goto L89
        L82:
            byte[] r9 = r9.d
            com.tencent.turingcam.jfo8q r12 = new com.tencent.turingcam.jfo8q
            r12.<init>(r4, r9, r4, r4)
        L89:
            return r12
        L8a:
            java.lang.RuntimeException r9 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L92
            java.lang.String r10 = "Must call after initialized"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L92
            throw r9     // Catch: java.lang.Throwable -> L92
        L92:
            r9 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L95
            throw r9     // Catch: java.lang.Throwable -> L95
        L95:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.turingface.sdk.mfa_pri.z5VDt.a(int, byte[], int, int, com.tencent.turingcam.RYhXO):com.tencent.turingcam.jfo8q");
    }
}
