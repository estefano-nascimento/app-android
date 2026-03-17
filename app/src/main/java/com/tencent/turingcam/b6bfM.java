package com.tencent.turingcam;

import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public class b6bfM implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TUmP8 c;

    public b6bfM(TUmP8 tUmP8, Context context, boolean z, int i) {
        this.c = tUmP8;
        this.a = context;
        this.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r8 = this;
            com.tencent.turingcam.TUmP8 r0 = r8.c
            android.content.Context r1 = r8.a
            int r2 = r8.b
            com.tencent.turingcam.sUvea r3 = r0.d
            java.lang.String r3 = "403"
            java.lang.String r3 = com.tencent.turingcam.sUvea.b(r1, r3)
            r4 = 1
            boolean r5 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L1f
            if (r5 == 0) goto L16
            goto L1f
        L16:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L1f
            boolean r3 = r3.booleanValue()     // Catch: java.lang.Throwable -> L1f
            goto L20
        L1f:
            r3 = r4
        L20:
            r5 = 0
        L21:
            com.tencent.turingcam.k7FCJ r6 = r0.a
            int r6 = r6.v
            if (r5 >= r6) goto L39
            com.tencent.turingcam.vzMV2 r6 = r0.a(r1, r4, r3, r2)
            r0.a(r6, r4)
            int r6 = r6.c
            if (r6 == 0) goto L39
            r7 = -30014(0xffffffffffff8ac2, float:NaN)
            if (r6 == r7) goto L39
            int r5 = r5 + 1
            goto L21
        L39:
            if (r3 == 0) goto L44
            com.tencent.turingcam.sUvea r2 = r0.d
            java.lang.String r3 = "403"
            java.lang.String r5 = "false"
            r2.a(r1, r3, r5, r4)
        L44:
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r1 = r0.g
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r2 = r0.g     // Catch: java.lang.Throwable -> L55
            java.lang.Boolean r3 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L55
            r2.set(r3)     // Catch: java.lang.Throwable -> L55
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r0 = r0.g     // Catch: java.lang.Throwable -> L55
            r0.notifyAll()     // Catch: java.lang.Throwable -> L55
            monitor-exit(r1)
            return
        L55:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.turingcam.b6bfM.run():void");
    }
}
