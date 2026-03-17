package com.tencent.turingcam;

import android.content.Context;
import android.media.MediaDrm;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.google.android.recaptcha.RecaptchaDefinitions;
import java.util.UUID;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public class TUmP8 {
    public static final String i = IJMwu.a(IJMwu.c1);
    public static final String j = IJMwu.a(IJMwu.d1);
    public static final String k = IJMwu.a(IJMwu.e1);
    public static final TUmP8 l = new TUmP8();
    public static final long m = TimeUnit.MINUTES.toMillis(30);
    public static final int[] n = {0, 15, 30, 90, PsExtractor.VIDEO_STREAM_MASK, SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS, 600, 1200, 2400, 3200, 4800, 7200};
    public k7FCJ a;
    public Handler b;
    public sUvea d;
    public boolean c = false;
    public final Object e = new Object();
    public final AtomicReference<vzMV2> f = new AtomicReference<>(null);
    public final AtomicReference<Boolean> g = new AtomicReference<>(Boolean.FALSE);
    public final AtomicReference<FutureTask<F2BEC>> h = new AtomicReference<>(null);

    public class spXPg extends Handler {
        public Context a;

        public spXPg(Looper looper, Context context) {
            super(looper);
            this.a = context;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                TUmP8.this.a(this.a, true, 3);
                return;
            }
            if (i == 2) {
                TUmP8.this.a(TUmP8.this.a(this.a, true, false, ((Integer) message.obj).intValue()), false);
                synchronized (TUmP8.this.g) {
                    TUmP8.this.g.set(Boolean.FALSE);
                    TUmP8.this.g.notifyAll();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:476:0x0236, code lost:
    
        if (r33.getPackageManager().getApplicationInfo(r33.getPackageName(), 128).metaData.containsKey(com.tencent.turingcam.TUmP8.j) != false) goto L479;
     */
    /* JADX WARN: Removed duplicated region for block: B:510:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:604:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:607:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:639:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:653:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:662:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:668:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:681:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:689:0x06ec  */
    /* JADX WARN: Removed duplicated region for block: B:692:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:703:0x0836  */
    /* JADX WARN: Removed duplicated region for block: B:707:0x0852 A[LOOP:3: B:705:0x084c->B:707:0x0852, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:710:0x08ac  */
    /* JADX WARN: Removed duplicated region for block: B:711:0x08b1  */
    /* JADX WARN: Removed duplicated region for block: B:718:0x08d0  */
    /* JADX WARN: Removed duplicated region for block: B:720:0x08d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.turingcam.vzMV2 b(android.content.Context r33, boolean r34, int r35) {
        /*
            Method dump skipped, instruction units count: 2762
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.turingcam.TUmP8.b(android.content.Context, boolean, int):com.tencent.turingcam.vzMV2");
    }

    /* JADX WARN: Removed duplicated region for block: B:214:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.tencent.turingcam.TUmP8 r13) {
        /*
            Method dump skipped, instruction units count: 484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.turingcam.TUmP8.a(com.tencent.turingcam.TUmP8):void");
    }

    public vzMV2 a(Context context) {
        vzMV2 vzmv2;
        vzMV2 vzmv2A;
        synchronized (this.f) {
            vzmv2 = this.f.get();
            if (vzmv2 == null) {
                sUvea suvea = this.d;
                if (suvea != null) {
                    vzmv2A = suvea.a(context);
                } else {
                    vzmv2A = vzMV2.a(1);
                }
                vzmv2 = vzmv2A;
                this.f.set(vzmv2);
            }
        }
        return vzmv2;
    }

    public final void a(vzMV2 vzmv2, boolean z) {
        synchronized (this.f) {
            if (!z) {
                if (vzmv2.c != 0) {
                    return;
                }
                this.f.set(vzmv2);
                return;
            }
            this.f.set(vzmv2);
            return;
        }
    }

    public final void a() {
        synchronized (this.g) {
            if (this.g.get().booleanValue()) {
                return;
            }
            this.g.set(Boolean.TRUE);
            this.b.sendMessageDelayed(Message.obtain(this.b, 2, 3), 0L);
        }
    }

    public final vzMV2 a(Context context, boolean z, int i2) {
        vzMV2 vzmv2A;
        vzMV2 vzmv2A2 = a(context);
        if (this.a == null) {
            return vzMV2.a(-10002);
        }
        int iA = a(vzmv2A2);
        if (iA == 1) {
            return vzmv2A2;
        }
        if (iA != 2) {
            if (iA == 3) {
                a();
            }
            return vzmv2A2;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            a();
            return vzMV2.a(-10008);
        }
        synchronized (this.e) {
            vzmv2A = a(context);
            if (vzmv2A == vzmv2A2 || a(vzmv2A) != 1) {
                synchronized (this.g) {
                    if (!this.g.get().booleanValue()) {
                        this.g.set(Boolean.TRUE);
                        this.b.post(new b6bfM(this, context, true, i2));
                    }
                    try {
                        this.g.wait(z ? this.a.t : RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT);
                    } catch (InterruptedException unused) {
                    }
                }
                vzmv2A = a(context);
                if (vzmv2A == vzmv2A2) {
                    vzmv2A = vzMV2.a(-10004);
                }
            }
        }
        return vzmv2A;
    }

    public final int a(vzMV2 vzmv2) {
        Context context;
        long jLongValue;
        Context context2;
        if (this.a.q || vzmv2.c != 0 || TextUtils.isEmpty(vzmv2.a)) {
            return 2;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (jCurrentTimeMillis >= vzmv2.b) {
            return 3;
        }
        synchronized (arWPM.class) {
            context = arWPM.a;
        }
        try {
            jLongValue = Long.valueOf(sUvea.b(context, "107")).longValue();
        } catch (Throwable unused) {
            jLongValue = 0;
        }
        sUvea suvea = this.d;
        synchronized (arWPM.class) {
            context2 = arWPM.a;
        }
        return Math.abs(jCurrentTimeMillis - suvea.a(context2, "108")) >= jLongValue ? 3 : 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:199:0x00b4, code lost:
    
        if (r19 != false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x00e2, code lost:
    
        if (java.lang.Math.abs(java.lang.System.currentTimeMillis() - r8.longValue()) < com.tencent.turingcam.TUmP8.m) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x00ea, code lost:
    
        return com.tencent.turingcam.vzMV2.a(-10011);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.turingcam.vzMV2 a(android.content.Context r17, boolean r18, boolean r19, int r20) {
        /*
            Method dump skipped, instruction units count: 654
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.turingcam.TUmP8.a(android.content.Context, boolean, boolean, int):com.tencent.turingcam.vzMV2");
    }

    public static String a(long j2, long j3) {
        MediaDrm mediaDrm;
        try {
            UUID uuid = new UUID(j2, j3);
            mediaDrm = new MediaDrm(uuid);
            try {
                byte[] propertyByteArray = mediaDrm.getPropertyByteArray("deviceUniqueId");
                if (propertyByteArray.length == 0) {
                    try {
                        if (Build.VERSION.SDK_INT >= 28) {
                            mediaDrm.release();
                        } else {
                            mediaDrm.release();
                        }
                    } catch (Throwable unused) {
                    }
                    return null;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(uuid);
                sb.append(Global.COLON);
                sb.append(L32b7.a(propertyByteArray));
                String string = sb.toString();
                try {
                    if (Build.VERSION.SDK_INT >= 28) {
                        mediaDrm.release();
                    } else {
                        mediaDrm.release();
                    }
                } catch (Throwable unused2) {
                }
                return string;
            } catch (Throwable unused3) {
                try {
                    if (Build.VERSION.SDK_INT >= 28) {
                        if (mediaDrm != null) {
                            mediaDrm.release();
                        }
                    } else if (mediaDrm != null) {
                        mediaDrm.release();
                    }
                } catch (Throwable unused4) {
                }
                return null;
            }
        } catch (Throwable unused5) {
            mediaDrm = null;
        }
    }
}
