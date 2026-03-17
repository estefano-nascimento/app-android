package com.tencent.turingface.sdk.mfa_pri;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.tencent.turingcam.LJPko;
import com.tencent.turingcam.RYhXO;
import com.tencent.turingcam.Ww1Z6;
import com.tencent.turingcam.arWPM;
import com.tencent.turingcam.kC0XR;
import com.tencent.turingface.sdk.mfa_pri.kWj12;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public class B9LVG {
    public static final Ww1Z6<B9LVG> c = new spXPg();
    public ShGzN a = null;
    public final AtomicBoolean b = new AtomicBoolean(false);

    public class spXPg extends Ww1Z6<B9LVG> {
        @Override // com.tencent.turingcam.Ww1Z6
        public B9LVG a() {
            return new B9LVG();
        }
    }

    public static class ShGzN extends Handler {
        public final kC0XR a;
        public int b;
        public int c;
        public final LJPko d;
        public final wmqhz e;
        public final int f;
        public final RYhXO g;

        public class spXPg implements RYhXO {
            @Override // com.tencent.turingcam.RYhXO
            public boolean a(y8N3A y8n3a) {
                return !y8n3a.a();
            }
        }

        public ShGzN(Looper looper, wmqhz wmqhzVar, kC0XR kc0xr, int i) {
            super(looper);
            this.b = 1;
            this.c = 1;
            this.g = new spXPg();
            this.e = wmqhzVar;
            LJPko lJPko = new LJPko();
            this.d = lJPko;
            lJPko.f = 90;
            this.a = kc0xr;
            this.f = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:196:0x00a4  */
        /* JADX WARN: Removed duplicated region for block: B:271:0x01ab A[PHI: r8
          0x01ab: PHI (r8v3 com.tencent.turingcam.flIYu) = (r8v2 com.tencent.turingcam.flIYu), (r8v2 com.tencent.turingcam.flIYu), (r8v5 com.tencent.turingcam.flIYu) binds: [B:251:0x0170, B:253:0x0173, B:269:0x01a8] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:292:0x01dc  */
        /* JADX WARN: Removed duplicated region for block: B:306:0x0209  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.tencent.turingface.sdk.mfa_pri.y8N3A a(android.content.Context r18, com.tencent.turingface.sdk.mfa_pri.kWj12 r19) {
            /*
                Method dump skipped, instruction units count: 583
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.turingface.sdk.mfa_pri.B9LVG.ShGzN.a(android.content.Context, com.tencent.turingface.sdk.mfa_pri.kWj12):com.tencent.turingface.sdk.mfa_pri.y8N3A");
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws IOException {
            Context context;
            Context context2;
            int i = message.what;
            if (i == 1) {
                synchronized (arWPM.class) {
                    context = arWPM.a;
                }
                if (TextUtils.isEmpty(SWw7W.a(context))) {
                    a(context);
                    return;
                }
                return;
            }
            if (i == 2) {
                kWj12 kwj12 = (kWj12) message.obj;
                kWj12.ShGzN shGzN = kwj12.c;
                synchronized (arWPM.class) {
                    context2 = arWPM.a;
                }
                if (TextUtils.isEmpty(SWw7W.a(context2))) {
                    y8N3A y8n3aA = a(context2);
                    if (y8n3aA.a != 0) {
                        ((kwCJn) shGzN).a(y8n3aA);
                        return;
                    }
                }
                y8N3A y8n3aA2 = a(context2, kwj12);
                RYhXO rYhXO = kwj12.g;
                int i2 = 0;
                if (rYhXO == null) {
                    rYhXO = this.g;
                }
                while (i2 < this.f && rYhXO.a(y8n3aA2)) {
                    i2++;
                    y8n3aA2 = a(context2, kwj12);
                }
                ((kwCJn) kwj12.c).a(y8n3aA2);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:296:0x00fe, code lost:
        
            if (r8 != null) goto L297;
         */
        /* JADX WARN: Removed duplicated region for block: B:307:0x011e  */
        /* JADX WARN: Removed duplicated region for block: B:315:0x0142  */
        /* JADX WARN: Removed duplicated region for block: B:319:0x016a A[Catch: all -> 0x01af, TryCatch #12 {all -> 0x01af, blocks: (B:317:0x0160, B:319:0x016a, B:320:0x0171), top: B:477:0x0160 }] */
        /* JADX WARN: Removed duplicated region for block: B:324:0x018e A[Catch: all -> 0x01aa, TryCatch #8 {all -> 0x01aa, blocks: (B:322:0x0184, B:324:0x018e, B:325:0x0195), top: B:471:0x0184 }] */
        /* JADX WARN: Removed duplicated region for block: B:330:0x01b5  */
        /* JADX WARN: Removed duplicated region for block: B:333:0x01bd  */
        /* JADX WARN: Removed duplicated region for block: B:336:0x01c5  */
        /* JADX WARN: Removed duplicated region for block: B:339:0x01d7  */
        /* JADX WARN: Removed duplicated region for block: B:342:0x01e3  */
        /* JADX WARN: Removed duplicated region for block: B:345:0x01eb  */
        /* JADX WARN: Removed duplicated region for block: B:352:0x022b  */
        /* JADX WARN: Removed duplicated region for block: B:358:0x0274 A[Catch: all -> 0x027e, LOOP:0: B:490:0x026e->B:358:0x0274, LOOP_END, TRY_LEAVE, TryCatch #22 {all -> 0x027e, blocks: (B:356:0x026e, B:358:0x0274), top: B:490:0x026e, outer: #20 }] */
        /* JADX WARN: Removed duplicated region for block: B:388:0x02b2  */
        /* JADX WARN: Removed duplicated region for block: B:392:0x02c2  */
        /* JADX WARN: Removed duplicated region for block: B:393:0x02c4 A[Catch: Exception -> 0x037a, TryCatch #16 {Exception -> 0x037a, blocks: (B:390:0x02ba, B:393:0x02c4, B:395:0x02d2, B:396:0x02d7, B:398:0x02df, B:399:0x02e4, B:401:0x02ec, B:403:0x02f1, B:405:0x02f9, B:407:0x0301, B:409:0x0309, B:411:0x0317, B:413:0x031f, B:414:0x032e, B:415:0x0332, B:417:0x033a, B:418:0x033e, B:420:0x0346, B:422:0x0351, B:424:0x035b, B:426:0x035e, B:428:0x0362, B:430:0x0368, B:431:0x036c, B:433:0x0374), top: B:483:0x02ba }] */
        /* JADX WARN: Removed duplicated region for block: B:438:0x0380  */
        /* JADX WARN: Removed duplicated region for block: B:463:0x0126 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:469:0x039c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:502:0x0278 A[EDGE_INSN: B:502:0x0278->B:360:0x0278 BREAK  A[LOOP:0: B:490:0x026e->B:358:0x0274], SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.tencent.turingface.sdk.mfa_pri.y8N3A a(android.content.Context r16) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 971
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.turingface.sdk.mfa_pri.B9LVG.ShGzN.a(android.content.Context):com.tencent.turingface.sdk.mfa_pri.y8N3A");
        }
    }
}
