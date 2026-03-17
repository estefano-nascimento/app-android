package com.tencent.turingcam;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.View;
import com.dynatrace.android.agent.Global;
import com.google.android.recaptcha.RecaptchaDefinitions;
import com.tencent.turingcam.Gc2mM;
import com.tencent.turingcam.YunKQ;
import com.tencent.turingcam.spXPg;
import com.tencent.turingcam.view.TuringPreviewDisplay;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class OTVRM {
    public static final String j = cPR64.b("3spd2H8hHma4H18EjYTzWg==");
    public static final String k = cPR64.b("DSv7X69YcoK1PCJvm8ce5osrHNM=");
    public static final String l = cPR64.b("PRCBC9ulqKi8tK1vJSfQ3CVEfaa9uZL8xNsqSA==");
    public static final String m = cPR64.b("ZhC44TH2gipmEmDqkN11sw==");
    public static final String n = cPR64.b("GPJOXui0b6GBvil8JLG3bY/zgr9DbLPt");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f241o = cPR64.b("53GWiqTfPF5HGxYjWLrd0U4Oll+oAajp");
    public static final String p = cPR64.b("tnBzhxxR/b+gYqxoICYmA1lN0tEjYYXvb1msZQ==");
    public static final String q = cPR64.b("W31u13O9REtolI1/zQ62pl5cse0Shhs4WEu3fuJwapA=");
    public static final String r = cPR64.b("WsIxLAQ7292izcD9D2+F/C1r56ivVsc57/Qy2Wr+k/4=");
    public static final String s = cPR64.b("o/iwVRB+2t0oXTAhYo0k6w==");
    public static final String t = cPR64.b("KcCXRJxp6EimxG2q");
    public static final String u = cPR64.b("a2FVQCISY/nIQ4G7CuAwVA==");
    public static final String v = cPR64.b("afZBwBKcjnW/Ud571mrZNg==");
    public static final /* synthetic */ int w = 0;
    public String a;
    public z5VDt b;
    public WeakReference<Camera> c;
    public B9LVG d;
    public kwCJn e;
    public WeakReference<View> f;
    public boolean g;
    public TuringFaceBuilder h;
    public long i;

    public interface B9LVG {
    }

    public class ShGzN implements YunKQ.spXPg {
        public final /* synthetic */ Camera a;

        public ShGzN(Camera camera) {
            this.a = camera;
        }

        @Override // com.tencent.turingcam.YunKQ.spXPg
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            OTVRM.a(OTVRM.this, this.a, surfaceTexture, null);
            if (OTVRM.this.d != null) {
                ((vqARY) OTVRM.this.d).a.onPreviewAvailable();
            }
        }

        @Override // com.tencent.turingcam.YunKQ.spXPg
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            if (OTVRM.this.d == null) {
                return false;
            }
            ((vqARY) OTVRM.this.d).a.onPreviewDestroyed();
            return false;
        }
    }

    public class SkEpO implements SurfaceHolder.Callback {
        public final /* synthetic */ Camera a;

        public SkEpO(Camera camera) {
            this.a = camera;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            OTVRM.a(OTVRM.this, this.a, null, surfaceHolder);
            if (OTVRM.this.d != null) {
                ((vqARY) OTVRM.this.d).a.onPreviewAvailable();
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (OTVRM.this.d != null) {
                ((vqARY) OTVRM.this.d).a.onPreviewDestroyed();
            }
        }
    }

    public static class kwCJn {
        public String a;
        public int b = 0;
        public EQsUZ c;
        public List<String> d;
        public Map<String, String> e;
        public byte[] f;

        public kwCJn() {
            EQsUZ eQsUZ = new EQsUZ();
            this.c = eQsUZ;
            eQsUZ.a = new ArrayList<>();
            this.c.b = new HashMap();
        }
    }

    public class wmqhz implements Runnable {
        public final /* synthetic */ TuringPreviewDisplay a;
        public final /* synthetic */ View b;

        public wmqhz(OTVRM otvrm, TuringPreviewDisplay turingPreviewDisplay, View view) {
            this.a = turingPreviewDisplay;
            this.b = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.addView(this.b, -1, -1);
        }
    }

    public /* synthetic */ OTVRM(spXPg spxpg) {
        this();
    }

    public OTVRM() {
        this.g = false;
        this.i = 0L;
    }

    public static void a(OTVRM otvrm, String str) {
        BijG2.b().a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        WeakReference<Camera> weakReference = otvrm.c;
        Camera camera = weakReference != null ? weakReference.get() : null;
        Gc2mM.spXPg spxpgB = Gc2mM.a().b();
        String str2 = spxpgB.a == 0 ? spxpgB.b : "";
        CvowV cvowV = new CvowV();
        cvowV.a = "";
        cvowV.b = new ArrayList<>();
        cvowV.c = Gc2mM.a().a(str);
        cvowV.e = otvrm.a();
        cvowV.f = str2;
        HashMap map = new HashMap();
        cvowV.d = map;
        HashMap map2 = new HashMap();
        if (camera != null) {
            Camera.Parameters parameters = camera.getParameters();
            StringBuilder sb = new StringBuilder();
            G1g37.a(parameters, q, G1g37.a(parameters, p, G1g37.a(parameters, f241o, G1g37.a(parameters, n, G1g37.a(parameters, m, G1g37.a(parameters, l, G1g37.a(parameters, k, sb, Global.SEMICOLON), Global.SEMICOLON), Global.SEMICOLON), Global.SEMICOLON), Global.SEMICOLON), Global.SEMICOLON), Global.SEMICOLON).append(parameters.get(r));
            map2.put(j, sb.toString());
        }
        map.putAll(map2);
        cvowV.g = 2;
        if (!TextUtils.isEmpty(str)) {
            cvowV.d.put("token", str);
        }
        sWkeo swkeoA = new s5pTT().a(cvowV);
        B9LVG b9lvg = otvrm.d;
        if (b9lvg != null) {
            ((vqARY) b9lvg).a.onFinish(0L, swkeoA.a);
        }
        BijG2.b().a("upload_code", 0L);
        BijG2.b().a("upload_cost", System.currentTimeMillis() - jCurrentTimeMillis);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x002c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(com.tencent.turingcam.OTVRM r10, java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.turingcam.OTVRM.b(com.tencent.turingcam.OTVRM, java.lang.String):void");
    }

    public class spXPg implements YaDRx {
        public spXPg() {
        }

        @Override // com.tencent.turingcam.YaDRx
        public void a(Message message) {
            int i = message.what;
            if (i == 3) {
                OTVRM.a(OTVRM.this, (spXPg.C0266spXPg) message.obj);
                return;
            }
            if (i == 4) {
                OTVRM.a(OTVRM.this);
                return;
            }
            if (i == 5) {
                Object obj = message.obj;
                OTVRM.a(OTVRM.this, obj != null ? (String) obj : "");
            } else if (i == 6) {
                OTVRM.b(OTVRM.this, (String) message.obj);
            }
        }

        @Override // com.tencent.turingcam.YaDRx
        public void a(Throwable th) {
            if (OTVRM.this.d != null) {
                ((vqARY) OTVRM.this.d).a.onException(th);
            }
        }
    }

    public static boolean a(OTVRM otvrm, Camera camera, SurfaceTexture surfaceTexture, SurfaceHolder surfaceHolder) {
        if (camera != null) {
            try {
                if (surfaceTexture != null) {
                    camera.setPreviewTexture(surfaceTexture);
                } else if (surfaceHolder != null) {
                    camera.setPreviewDisplay(surfaceHolder);
                }
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public int a(TuringFaceBuilder turingFaceBuilder) {
        if (!this.g) {
            this.h = turingFaceBuilder;
            z5VDt z5vdt = new z5VDt();
            this.b = z5vdt;
            this.a = z5vdt.a(new spXPg());
            long jCurrentTimeMillis = System.currentTimeMillis();
            BijG2.b().a(this.h.getContext());
            this.g = true;
            BijG2.b().a("init_cost", System.currentTimeMillis() - jCurrentTimeMillis);
            BijG2.b().a("init_code", 0L);
        }
        return Gc2mM.a().a(this.h);
    }

    public void a(Camera camera, String str) {
        if (camera != null) {
            this.c = new WeakReference<>(camera);
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 5;
        messageObtain.obj = str;
        this.b.a(this.a, messageObtain);
    }

    public void a(String str) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 6;
        messageObtain.obj = str;
        this.b.a(this.a, messageObtain);
    }

    public void a(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        spXPg.C0266spXPg c0266spXPg = new spXPg.C0266spXPg();
        c0266spXPg.a = System.currentTimeMillis();
        c0266spXPg.b = bArr;
        Message messageObtain = Message.obtain();
        messageObtain.obj = c0266spXPg;
        messageObtain.what = 3;
        this.b.a(this.a, messageObtain);
    }

    public void a(Camera camera, TuringPreviewDisplay turingPreviewDisplay) {
        View view;
        this.h.isHardwareAcceleration();
        TuringFaceBuilder turingFaceBuilder = this.h;
        if (turingFaceBuilder != null && turingFaceBuilder.isHardwareAcceleration() && n6fHX.a()) {
            YunKQ yunKQ = new YunKQ(turingPreviewDisplay.getContext(), null);
            yunKQ.a(new ShGzN(camera));
            view = yunKQ;
        } else {
            tbHx2 tbhx2 = new tbHx2(turingPreviewDisplay.getContext(), null);
            tbhx2.getHolder().addCallback(new SkEpO(camera));
            view = tbhx2;
        }
        this.f = new WeakReference<>(view);
        turingPreviewDisplay.post(new wmqhz(this, turingPreviewDisplay, view));
    }

    public static void a(OTVRM otvrm, spXPg.C0266spXPg c0266spXPg) {
        kwCJn kwcjn = otvrm.e;
        if (kwcjn != null) {
            int i = kwcjn.b;
            if (i == 6 || i == 2 || i == 3) {
                otvrm.i = System.currentTimeMillis();
                otvrm.e.b = 3;
                otvrm.b.a(otvrm.a, 4);
                otvrm.b.a(otvrm.a, 4, RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT);
                Camera camera = otvrm.c.get();
                if (camera == null) {
                    B9LVG b9lvg = otvrm.d;
                    if (b9lvg != null) {
                        ((vqARY) b9lvg).a.onFinishFrameCheck(-301001L, null);
                    }
                    BijG2.b().a("process_code", -301001L);
                    return;
                }
                kwCJn kwcjn2 = otvrm.e;
                EQsUZ eQsUZ = kwcjn2.c;
                Iterator<String> it = kwcjn2.d.iterator();
                while (it.hasNext()) {
                    com.tencent.turingcam.spXPg spxpgA = X7aJM.a(it.next());
                    if (spxpgA != null && spxpgA.a(c0266spXPg, camera, eQsUZ)) {
                        it.remove();
                    }
                }
                if (otvrm.e.d.isEmpty()) {
                    otvrm.b.a(otvrm.a, 4);
                    otvrm.e.b = 4;
                    BijG2.b().a("process_code", 0L);
                    BijG2.b().a("process_cost", System.currentTimeMillis() - otvrm.i);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    XnM3A xnM3A = new XnM3A();
                    xnM3A.a = otvrm.e.a;
                    ArrayList<uAnWx> arrayList = new ArrayList<>();
                    xnM3A.b = arrayList;
                    arrayList.addAll(otvrm.e.c.a);
                    xnM3A.c = otvrm.e.f;
                    xnM3A.d = otvrm.a();
                    sWkeo swkeoA = new s5pTT().a(xnM3A);
                    B9LVG b9lvg2 = otvrm.d;
                    if (b9lvg2 != null) {
                        ((vqARY) b9lvg2).a.onFinishFrameCheck(0L, swkeoA.a);
                    }
                    BijG2.b().a("upload_code", 0L);
                    BijG2.b().a("upload_cost", System.currentTimeMillis() - jCurrentTimeMillis);
                }
            }
        }
    }

    public static void a(OTVRM otvrm) {
        otvrm.e.b = 4;
        B9LVG b9lvg = otvrm.d;
        if (b9lvg != null) {
            ((vqARY) b9lvg).a.onFinish(-301005L, null);
        }
    }

    private VV8k1 a() {
        VV8k1 vV8k1 = new VV8k1();
        vV8k1.a = 2;
        vV8k1.c = Gc2mM.c;
        vV8k1.b = Build.BRAND;
        vV8k1.d = Build.VERSION.RELEASE;
        vV8k1.e = "2.1.4";
        vV8k1.g = "29858C7933CBECF2";
        vV8k1.f = "108158";
        vV8k1.h = this.h.getContext().getPackageName();
        vV8k1.i = String.valueOf(this.h.getChannel() != 0 ? this.h.getChannel() : 108098);
        return vV8k1;
    }

    public static class Bi3eT {
        public static final OTVRM a = new OTVRM(null);
    }

    public void a(B9LVG b9lvg) {
        this.d = b9lvg;
    }
}
