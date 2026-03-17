package com.facetec.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.hardware.Camera;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import br.com.topaz.heartbeat.OFDOCR;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.facetec.sdk.ai;
import com.facetec.sdk.by;
import com.facetec.sdk.oh;
import com.google.android.play.core.integrity.model.IntegrityErrorCode;
import com.google.android.play.core.integrity.model.StandardIntegrityErrorCode;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.logging.type.LogSeverity;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class aj extends ai implements Camera.AutoFocusCallback, Camera.ErrorCallback {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int J;
    private static char[] K;
    private static long L;
    private static /* synthetic */ boolean M;
    private static int N;
    private static final int P = 0;
    private static final byte[] R = null;
    private final WeakReference<bf> q;
    private final Handler t;
    private int v;
    private SurfaceHolder w;

    /* JADX INFO: renamed from: x */
    private boolean f127x;
    private final j y;
    private a s = new a();
    private boolean r = false;
    private Camera p = null;
    private boolean u = false;
    ao n = null;
    private boolean A = false;
    boolean m = false;
    private boolean C = false;
    private boolean z = false;
    private final Handler B = new Handler(Looper.getMainLooper());
    private String D = "";
    private long E = -1;
    private boolean F = false;
    private final AtomicBoolean I = new AtomicBoolean(false);
    private final Camera.AutoFocusMoveCallback H = new Camera.AutoFocusMoveCallback() { // from class: com.facetec.sdk.aj$$ExternalSyntheticLambda10
        @Override // android.hardware.Camera.AutoFocusMoveCallback
        public final void onAutoFocusMoving(boolean z, Camera camera) throws Throwable {
            this.f$0.b(z, camera);
        }
    };
    private final Camera.AutoFocusCallback G = new Camera.AutoFocusCallback() { // from class: com.facetec.sdk.aj$$ExternalSyntheticLambda11
        @Override // android.hardware.Camera.AutoFocusCallback
        public final void onAutoFocus(boolean z, Camera camera) throws Throwable {
            this.f$0.c(z, camera);
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:20:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0023 -> B:23:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(byte r6, int r7, byte r8) {
        /*
            int r8 = r8 * 3
            int r7 = 106 - r7
            byte[] r0 = com.facetec.sdk.aj.$$a
            int r6 = r6 * 2
            int r6 = 4 - r6
            int r1 = 1 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L17
            r3 = r7
            r4 = r2
            r7 = r6
            goto L2c
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            r4 = r0[r6]
            int r3 = r3 + 1
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r6 = r6 + r3
            int r7 = r7 + 1
            r3 = r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.aj.$$c(byte, int, byte):java.lang.String");
    }

    static {
        init$0();
        n();
        N = 0;
        J = 1;
        k();
        M = true;
    }

    static void init$0() {
        $$a = new byte[]{Ascii.DC2, -21, 82, 106};
        $$b = 105;
    }

    static void k() {
        K = new char[]{1250, 25103, 51506, 12379, 40766, 1690, 28045, 54444, 13279, 39600, '\'', 28435, 54835, 15698, 42105, 927, 27764, 2717, 41400, 22727, 63446, 28173, 1299, 48181};
        L = 1999702651196672764L;
    }

    private boolean t() {
        String str = this.D;
        return str == "continuous-picture" || str == "continuous-video";
    }

    public /* synthetic */ void y() {
        this.z = false;
    }

    @Override // com.facetec.sdk.ai
    final void a() {
    }

    @Override // com.facetec.sdk.ai
    public final View b() {
        return this.y;
    }

    @Override // com.facetec.sdk.ai
    final void e() {
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public void onAutoFocus(boolean z, Camera camera) {
    }

    static /* synthetic */ boolean b(aj ajVar) {
        ajVar.f127x = false;
        return false;
    }

    private aj(Activity activity) {
        this.q = new WeakReference<>((bf) activity);
        HandlerThread handlerThread = new HandlerThread("CameraHandlerThread");
        handlerThread.start();
        this.t = new Handler(handlerThread.getLooper());
        this.y = new j(activity);
    }

    static aj b(Activity activity) {
        aj ajVar = new aj(activity);
        ajVar.y.getHolder().addCallback(ajVar.s);
        ajVar.f127x = true;
        return ajVar;
    }

    private static void Q(char c, int i, int i2, Object[] objArr) throws Throwable {
        hh hhVar = new hh();
        long[] jArr = new long[i2];
        hhVar.e = 0;
        while (hhVar.e < i2) {
            int i3 = hhVar.e;
            try {
                Object[] objArr2 = {Integer.valueOf(K[i + i3])};
                Object objD = al.d(-719238807);
                if (objD == null) {
                    byte b = (byte) 0;
                    byte b2 = (byte) (b + 1);
                    objD = al.c((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 45149), (-16775066) - Color.rgb(0, 0, 0), 24 - (Process.myTid() >> 22), 1926116241, false, $$c(b, b2, (byte) (b2 - 1)), new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i3), Long.valueOf(L), Integer.valueOf(c)};
                Object objD2 = al.d(671690243);
                if (objD2 == null) {
                    byte b3 = (byte) 0;
                    objD2 = al.c((char) (ViewConfiguration.getPressedStateDuration() >> 16), 1834 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (ViewConfiguration.getWindowTouchSlop() >> 8) + 24, -1880730373, false, $$c(b3, b3, b3), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i3] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {hhVar, hhVar};
                Object objD3 = al.d(898558648);
                if (objD3 == null) {
                    char cResolveSize = (char) View.resolveSize(0, 0);
                    int fadingEdgeLength = ViewConfiguration.getFadingEdgeLength();
                    float scrollFriction = ViewConfiguration.getScrollFriction();
                    byte length = (byte) $$a.length;
                    objD3 = al.c(cResolveSize, 2341 - (fadingEdgeLength >> 16), 25 - (scrollFriction > 0.0f ? 1 : (scrollFriction == 0.0f ? 0 : -1)), -1839099840, false, $$c((byte) 0, length, (byte) (length - 4)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr = new char[i2];
        hhVar.e = 0;
        while (hhVar.e < i2) {
            cArr[hhVar.e] = (char) jArr[hhVar.e];
            Object[] objArr5 = {hhVar, hhVar};
            Object objD4 = al.d(898558648);
            if (objD4 == null) {
                char cArgb = (char) Color.argb(0, 0, 0, 0);
                int iLastIndexOf = TextUtils.lastIndexOf("", '0');
                float length2 = PointF.length(0.0f, 0.0f);
                byte length3 = (byte) $$a.length;
                objD4 = al.c(cArgb, iLastIndexOf + 2342, (length2 > 0.0f ? 1 : (length2 == 0.0f ? 0 : -1)) + 24, -1839099840, false, $$c((byte) 0, length3, (byte) (length3 - 4)), new Class[]{Object.class, Object.class});
            }
            ((Method) objD4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr);
    }

    @Override // com.facetec.sdk.ai
    void c() {
        if (ai.a) {
            a(true);
            a(false);
        }
    }

    public /* synthetic */ void b(byte[] bArr, Camera camera) throws Throwable {
        try {
            Object[] objArr = {bArr, Integer.valueOf(this.n.b), Integer.valueOf(this.n.c), false};
            Object objD = al.d(-524626503);
            if (objD == null) {
                objD = al.c((char) (5486 - View.resolveSizeAndState(0, 0, 0)), View.combineMeasuredStates(0, 0), 24 - (ViewConfiguration.getTouchSlop() >> 8), 1196797761, false, null, new Class[]{byte[].class, Integer.TYPE, Integer.TYPE, Boolean.TYPE});
            }
            a(((Constructor) objD).newInstance(objArr));
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    @Override // com.facetec.sdk.ai
    final void d(boolean z, final ViewGroup viewGroup) {
        if (z) {
            this.u = true;
        }
        if (this.z) {
            return;
        }
        if (this.C) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.facetec.sdk.aj$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f$0.a(viewGroup);
                }
            }, s());
            return;
        }
        c(viewGroup);
    }

    public /* synthetic */ void a(ViewGroup viewGroup) throws Throwable {
        if (s() > 0) {
            return;
        }
        c(viewGroup);
    }

    @Override // com.facetec.sdk.ai
    public final void c(boolean z) {
        o();
    }

    final class a implements SurfaceHolder.Callback {
        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        a() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            aj.this.w = surfaceHolder;
            aj.c(aj.this);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            aj.this.o();
            bl blVar = (bl) aj.this.q.get();
            if (blVar == null || !blVar.G || surfaceHolder == null || surfaceHolder.getSurface() == null) {
                return;
            }
            surfaceHolder.removeCallback(this);
            surfaceHolder.getSurface().release();
            aj.b(aj.this);
        }
    }

    public /* synthetic */ void w() {
        try {
            p();
        } catch (Exception e) {
            n.b(e);
            ay.c(e.getMessage());
            a(e.getMessage());
        }
    }

    final void l() {
        if (this.f127x) {
            return;
        }
        this.y.getHolder().addCallback(this.s);
        this.f127x = true;
    }

    public void o() {
        synchronized (this) {
            Camera camera = this.p;
            if (camera != null) {
                try {
                    try {
                        camera.cancelAutoFocus();
                        a(true);
                        this.p.setPreviewCallback(null);
                        this.p.release();
                    } catch (Exception e) {
                        ay.c(e.getMessage());
                    }
                    this.p = null;
                } catch (Throwable th) {
                    this.p = null;
                    throw th;
                }
            }
            Handler handler = this.t;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        }
    }

    @Override // com.facetec.sdk.ai
    final void d(boolean z) {
        Camera camera = this.p;
        if (camera == null) {
            return;
        }
        Camera.Parameters parameters = camera.getParameters();
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        if (supportedFlashModes != null && supportedFlashModes.size() > 0) {
            if (z && supportedFlashModes.contains("torch")) {
                parameters.setFlashMode("torch");
            } else if (!z && supportedFlashModes.contains("off")) {
                parameters.setFlashMode("off");
            }
        }
        this.p.setParameters(parameters);
        a(false);
    }

    @Override // com.facetec.sdk.ai
    final void d(ViewGroup viewGroup) {
        if (this.q.get() == null || this.p == null || !this.A) {
            return;
        }
        this.z = true;
        this.B.removeCallbacksAndMessages(null);
        this.B.postDelayed(new Runnable() { // from class: com.facetec.sdk.aj$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.y();
            }
        }, 6000L);
        final Rect rectD = d(ai.f, ai.g, viewGroup);
        this.t.post(new Runnable() { // from class: com.facetec.sdk.aj$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.a(rectD);
            }
        });
    }

    public /* synthetic */ void a(Rect rect) throws Throwable {
        try {
            q();
            d(rect);
        } catch (Exception unused) {
            q();
        }
    }

    private long s() throws Throwable {
        if (this.E == -1) {
            return 0L;
        }
        try {
            Object[] objArr = new Object[1];
            Q((char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 26770), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1, 16 - (ViewConfiguration.getScrollBarSize() >> 8), objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            Object[] objArr2 = new Object[1];
            Q((char) ((-1) - Process.getGidForName("")), ExpandableListView.getPackedPositionChild(0L) + 17, TextUtils.getOffsetBefore("", 0) + 8, objArr2);
            long jLongValue = (((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue() / 1000000) - this.E;
            if (jLongValue < 8000) {
                return 8000 - jLongValue;
            }
            return 0L;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private void c(ViewGroup viewGroup) throws Throwable {
        if (this.p == null || this.r) {
            return;
        }
        d(d(ai.f, ai.g, viewGroup));
    }

    private void d(Rect rect) throws Throwable {
        if (this.r || this.p == null || !this.A) {
            return;
        }
        this.r = true;
        try {
            Object[] objArr = new Object[1];
            Q((char) (26770 - (ViewConfiguration.getLongPressTimeout() >> 16)), (-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 16 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            Object[] objArr2 = new Object[1];
            Q((char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), ExpandableListView.getPackedPositionChild(0L) + 17, (ViewConfiguration.getTouchSlop() >> 8) + 8, objArr2);
            this.E = ((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue() / 1000000;
            try {
                this.p.cancelAutoFocus();
                Camera.Parameters parameters = this.p.getParameters();
                if (parameters.getSupportedFocusModes().contains(TtmlNode.TEXT_EMPHASIS_AUTO)) {
                    parameters.setFocusMode(TtmlNode.TEXT_EMPHASIS_AUTO);
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Camera.Area(rect, 1000));
                if (parameters.getMaxNumFocusAreas() > 0) {
                    parameters.setFocusAreas(arrayList);
                }
                this.p.setParameters(parameters);
                a(false);
                this.p.autoFocus(this.G);
            } catch (Exception e) {
                e.getMessage();
                q();
                r();
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    private static int e(int i) {
        int iRound = Math.round(150.0f);
        return Math.abs(i) + iRound > 1000 ? i > 0 ? 1000 - iRound : iRound - 1000 : i - iRound;
    }

    private static Rect d(float f, float f2, ViewGroup viewGroup) {
        int iE = e(Float.valueOf(((f / viewGroup.getWidth()) * 2000.0f) - 1000.0f).intValue());
        int iE2 = e(Float.valueOf(((f2 / viewGroup.getHeight()) * 2000.0f) - 1000.0f).intValue());
        return new Rect(iE, iE2, iE + 300, iE2 + 300);
    }

    private void q() {
        this.r = false;
        Camera camera = this.p;
        if (camera == null) {
            return;
        }
        try {
            camera.cancelAutoFocus();
        } catch (Exception unused) {
        }
    }

    private void r() {
        if (this.p == null || this.D.isEmpty()) {
            return;
        }
        try {
            Camera.Parameters parameters = this.p.getParameters();
            parameters.setFocusMode(this.D);
            if (parameters.getMaxNumFocusAreas() > 0) {
                parameters.setFocusAreas(null);
            }
            if (parameters.getMaxNumMeteringAreas() > 0) {
                parameters.setMeteringAreas(null);
            }
            this.p.setParameters(parameters);
            a(false);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public /* synthetic */ void b(boolean z, Camera camera) throws Throwable {
        this.C = !z;
        this.r = z;
        try {
            Object[] objArr = new Object[1];
            Q((char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 26770), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1, (ViewConfiguration.getTapTimeout() >> 16) + 16, objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            Object[] objArr2 = new Object[1];
            Q((char) TextUtils.indexOf("", "", 0, 0), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 16, 9 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), objArr2);
            this.E = ((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue() / 1000000;
            boolean z2 = this.C;
            if (this.u && z2) {
                cq.m(true);
                this.u = false;
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    public /* synthetic */ void c(boolean z, Camera camera) throws Throwable {
        this.C = z;
        try {
            Object[] objArr = new Object[1];
            Q((char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 26770), Drawable.resolveOpacity(0, 0), TextUtils.indexOf((CharSequence) "", '0', 0) + 17, objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            Object[] objArr2 = new Object[1];
            Q((char) View.MeasureSpec.makeMeasureSpec(0, 0), Color.rgb(0, 0, 0) + 16777232, 8 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr2);
            this.E = ((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue() / 1000000;
            q();
            if (t()) {
                r();
            }
            if (this.u && z) {
                cq.m(true);
                this.u = false;
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    /* JADX INFO: renamed from: c */
    public void d(StackTraceElement[] stackTraceElementArr) {
        int i = N;
        boolean z = true;
        int i2 = ((i | 89) << 1) - (i ^ 89);
        int i3 = i2 % 128;
        J = i3;
        int i4 = 2;
        if (i2 % 2 != 0 ? stackTraceElementArr.length < 4 : stackTraceElementArr.length < 5) {
            N = ((i3 & 105) + (i3 | 105)) % 128;
            return;
        }
        if (Objects.equals(stackTraceElementArr[2].getClassName(), Method.class.getName())) {
            int i5 = J;
            int i6 = ((i5 | 81) << 1) - (i5 ^ 81);
            int i7 = i6 % 128;
            N = i7;
            i4 = i6 % 2 != 0 ? 69 : 3;
            J = ((i7 ^ 113) + ((i7 & 113) << 1)) % 128;
        }
        String name = ((Package) Objects.requireNonNull(getClass().getPackage())).getName();
        int i8 = N;
        J = ((i8 ^ 123) + ((i8 & 123) << 1)) % 128;
        while (true) {
            if (i4 >= stackTraceElementArr.length) {
                break;
            }
            int i9 = N;
            J = ((i9 & 107) + (i9 | 107)) % 128;
            String className = stackTraceElementArr[i4].getClassName();
            if (className.startsWith(name)) {
                i4++;
            } else if (!className.startsWith("android.")) {
                int i10 = (J + 19) % 128;
                N = i10;
                J = ((i10 ^ 25) + ((i10 & 25) << 1)) % 128;
            } else {
                z = false;
            }
        }
        by.a(by.a.e, z);
        int i11 = J;
        N = ((i11 & 55) + (i11 | 55)) % 128;
    }

    @Override // com.facetec.sdk.ai
    final void c(Camera.PictureCallback pictureCallback) {
        a(false);
        this.f126o = false;
        this.p.takePicture(null, null, pictureCallback);
    }

    private static Camera b(Camera.CameraInfo cameraInfo) {
        int i = 0;
        try {
            Camera.getCameraInfo(0, cameraInfo);
        } catch (RuntimeException unused) {
            i = 1;
        }
        return Camera.open(i);
    }

    private static Camera d(Context context, Camera.CameraInfo cameraInfo) throws Exception {
        int i;
        try {
            Camera.getCameraInfo(1, cameraInfo);
            i = 1;
        } catch (RuntimeException unused) {
            i = 0;
            Camera.getCameraInfo(0, cameraInfo);
        }
        bc.a("CLOT");
        bc.a("CLFFT");
        if (cameraInfo.facing == 1) {
            t.c(context, c.OPEN_FRONT_CAMERA1, (String) null, (Throwable) null);
            Camera cameraOpen = Camera.open(i);
            bc.c("CLOT");
            return cameraOpen;
        }
        throw new av("Front facing camera not available");
    }

    private void p() throws Exception {
        int i;
        float f;
        int i2;
        String str;
        Camera.Size next;
        synchronized (this) {
            bf bfVar = this.q.get();
            if (bfVar == null) {
                return;
            }
            this.m = false;
            this.u = false;
            this.r = false;
            if (this.p != null) {
                return;
            }
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            if (d || bd.h) {
                this.p = b(cameraInfo);
            } else {
                this.p = d(bfVar, cameraInfo);
            }
            this.p.setErrorCallback(this);
            if (!a) {
                List<Camera.Size> supportedPreviewSizes = this.p.getParameters().getSupportedPreviewSizes();
                boolean z = false;
                for (int i3 = 0; i3 < supportedPreviewSizes.size(); i3++) {
                    for (int i4 = 0; i4 < supportedPreviewSizes.size(); i4++) {
                        if (i3 != i4 && supportedPreviewSizes.get(i3).width == supportedPreviewSizes.get(i4).width && supportedPreviewSizes.get(i3).height == supportedPreviewSizes.get(i4).height) {
                            z = true;
                        }
                    }
                }
                by.a(by.a.c, supportedPreviewSizes.size() < 2 || z);
            }
            if (d || bd.h) {
                this.n = e(this.p);
            } else {
                if (!bd.e) {
                    this.n = a(this.p);
                } else {
                    this.n = br.b(this.p);
                }
                if (!M && (b.c != this.n.c || b.b != this.n.b)) {
                    throw new AssertionError();
                }
            }
            int rotation = bfVar.getWindowManager().getDefaultDisplay().getRotation();
            if (rotation != 0) {
                i = rotation != 1 ? rotation != 2 ? rotation != 3 ? 0 : 270 : 180 : 90;
            }
            int i5 = (cameraInfo.orientation + i) % SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS;
            this.v = i5;
            int i6 = (360 - i5) % SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS;
            if (ai.d || bd.h) {
                i6 = ((cameraInfo.orientation - i) + SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS) % SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS;
                if (ay.d(ai.c.C0223c.h)) {
                    this.v = (this.v + 180) % SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS;
                }
            }
            j = this.v;
            this.p.setDisplayOrientation(i6);
            Camera.Parameters parameters = this.p.getParameters();
            if (i6 == 90 || i6 == 270) {
                f = this.n.b;
                i2 = this.n.c;
            } else {
                f = this.n.c;
                i2 = this.n.b;
            }
            float f2 = f / i2;
            if (d && !bd.h && bd.g) {
                List<Camera.Size> supportedPictureSizes = parameters.getSupportedPictureSizes();
                Collections.sort(supportedPictureSizes, new Comparator() { // from class: com.facetec.sdk.aj$$ExternalSyntheticLambda5
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return aj.e((Camera.Size) obj, (Camera.Size) obj2);
                    }
                });
                Iterator<Camera.Size> it = supportedPictureSizes.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        float f3 = next.width;
                        if (f3 / next.height == f2 && f3 <= 4096.0f) {
                            break;
                        }
                    } else {
                        next = supportedPictureSizes.get(0);
                        break;
                    }
                }
                c cVar = c.ID_SCAN_BACK_CAMERA_TAKEPHOTO_API_RESOLUTION;
                StringBuilder sb = new StringBuilder();
                sb.append(next.width);
                sb.append("x");
                sb.append(next.height);
                t.c(bfVar, cVar, sb.toString(), (Throwable) null);
                parameters.setPictureSize(next.width, next.height);
                ai.l = new ao(next.width, next.height);
                if (cameraInfo.canDisableShutterSound) {
                    this.p.enableShutterSound(false);
                }
                parameters.setPictureSize(next.width, next.height);
            }
            parameters.setPreviewSize(this.n.b, this.n.c);
            parameters.setPreviewFormat(17);
            parameters.setAutoExposureLock(false);
            parameters.setAutoWhiteBalanceLock(false);
            List<String> supportedFocusModes = this.p.getParameters().getSupportedFocusModes();
            if (ai.d && supportedFocusModes.contains("continuous-picture")) {
                str = "continuous-picture";
            } else if (supportedFocusModes.contains("continuous-video")) {
                str = "continuous-video";
            } else if (supportedFocusModes.contains(TtmlNode.TEXT_EMPHASIS_AUTO)) {
                str = TtmlNode.TEXT_EMPHASIS_AUTO;
            } else {
                str = supportedFocusModes.contains("macro") ? "macro" : null;
            }
            if (str != null) {
                this.D = str;
                parameters.setFocusMode(str);
                if (a && t()) {
                    this.p.setAutoFocusMoveCallback(this.H);
                }
            }
            if (parameters.getMaxNumFocusAreas() > 0) {
                parameters.setFocusAreas(null);
            }
            if (parameters.getMaxNumMeteringAreas() > 0) {
                parameters.setMeteringAreas(null);
            }
            bfVar.runOnUiThread(new Runnable() { // from class: com.facetec.sdk.aj$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.v();
                }
            });
            int i7 = this.n.c;
            int i8 = this.n.b;
            bc.a("CLCPT");
            if (!a) {
                if (ay.d(ai.c.C0223c.d)) {
                    List<String> supportedColorEffects = parameters.getSupportedColorEffects();
                    if (supportedColorEffects != null && supportedColorEffects.contains("none")) {
                        parameters.setColorEffect("none");
                    }
                    List<String> supportedSceneModes = parameters.getSupportedSceneModes();
                    if (supportedSceneModes != null && supportedSceneModes.contains("steadyphoto")) {
                        parameters.setSceneMode("steadyphoto");
                    }
                }
                if (!this.F && bj.c()) {
                    this.F = true;
                    k.d = b(parameters);
                }
            }
            this.p.setParameters(parameters);
            this.p.setPreviewDisplay(this.w);
            a(false);
            this.A = true;
            bc.c("CLCPT");
            if (!Build.MANUFACTURER.contains("OnePlus")) {
                try {
                    this.p.autoFocus(this);
                } catch (Exception unused) {
                }
            }
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.facetec.sdk.aj$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.x();
                }
            }, 1000L);
        }
    }

    public /* synthetic */ void v() {
        this.y.setAspectRatio(this.n.c, this.n.b);
    }

    public /* synthetic */ void x() {
        if (this.z) {
            this.m = true;
            return;
        }
        q();
        r();
        this.m = true;
    }

    @Override // com.facetec.sdk.ai
    final void d() {
        this.I.set(true);
    }

    public static /* synthetic */ int e(Camera.Size size, Camera.Size size2) {
        return (size2.width * size2.height) - (size.width * size.height);
    }

    static ao e(Context context) throws Exception {
        ao aoVarA;
        synchronized (aj.class) {
            Camera cameraD = d(context, new Camera.CameraInfo());
            aoVarA = a(cameraD);
            cameraD.stopPreview();
            cameraD.release();
        }
        return aoVarA;
    }

    private static ao a(Camera camera) {
        Camera.Size preferredPreviewSizeForVideo;
        synchronized (aj.class) {
            if (ay.d(ai.c.C0223c.c) && (preferredPreviewSizeForVideo = camera.getParameters().getPreferredPreviewSizeForVideo()) != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(preferredPreviewSizeForVideo.width);
                sb.append("x");
                sb.append(preferredPreviewSizeForVideo.height);
                k.f = sb.toString();
                return new ao(preferredPreviewSizeForVideo.width, preferredPreviewSizeForVideo.height);
            }
            float[] fArr = {1.7f, 1.6f, 1.5f, 1.4f, 1.3f};
            ArrayList arrayList = new ArrayList();
            List<Camera.Size> supportedPreviewSizes = camera.getParameters().getSupportedPreviewSizes();
            Collections.sort(supportedPreviewSizes, new Comparator() { // from class: com.facetec.sdk.aj$$ExternalSyntheticLambda12
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return aj.b((Camera.Size) obj, (Camera.Size) obj2);
                }
            });
            StringBuilder sb2 = new StringBuilder();
            sb2.append(supportedPreviewSizes.get(0).width);
            sb2.append("x");
            sb2.append(supportedPreviewSizes.get(0).height);
            ai.c = sb2.toString();
            k.a(supportedPreviewSizes);
            for (int i = 0; i < 5; i++) {
                float f = fArr[i];
                for (Camera.Size size : supportedPreviewSizes) {
                    float f2 = size.width;
                    float f3 = f2 / size.height;
                    if (f3 >= f && f3 <= 1.9f && f2 >= 640.0f && f2 <= 1920.0f) {
                        arrayList.add(size);
                    }
                }
                if (arrayList.size() > 0) {
                    break;
                }
            }
            Camera.Size size2 = (Camera.Size) arrayList.get(0);
            List<Camera.Size> supportedVideoSizes = camera.getParameters().getSupportedVideoSizes();
            if (supportedVideoSizes != null && !supportedVideoSizes.contains(size2)) {
                k.h = true;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(((Camera.Size) arrayList.get(0)).width);
            sb3.append("x");
            sb3.append(((Camera.Size) arrayList.get(0)).height);
            k.f = sb3.toString();
            return new ao(((Camera.Size) arrayList.get(0)).width, ((Camera.Size) arrayList.get(0)).height);
        }
    }

    public static /* synthetic */ int b(Camera.Size size, Camera.Size size2) {
        return (size2.width * size2.height) - (size.width * size.height);
    }

    static ao m() throws Exception {
        ao aoVarE;
        synchronized (aj.class) {
            Camera cameraB = b(new Camera.CameraInfo());
            aoVarE = e(cameraB);
            cameraB.stopPreview();
            cameraB.release();
        }
        return aoVarE;
    }

    private static ao e(Camera camera) throws Exception {
        ao aoVar;
        synchronized (aj.class) {
            ArrayList arrayList = new ArrayList();
            List<Camera.Size> supportedPreviewSizes = camera.getParameters().getSupportedPreviewSizes();
            float fJ = j();
            Collections.sort(supportedPreviewSizes, new Comparator() { // from class: com.facetec.sdk.aj$$ExternalSyntheticLambda8
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return aj.a((Camera.Size) obj, (Camera.Size) obj2);
                }
            });
            StringBuilder sb = new StringBuilder();
            sb.append(supportedPreviewSizes.get(0).width);
            sb.append("x");
            sb.append(supportedPreviewSizes.get(0).height);
            ai.c = sb.toString();
            for (Camera.Size size : supportedPreviewSizes) {
                float f = size.width;
                if (f / size.height == fJ && f <= 1920.0f) {
                    arrayList.add(size);
                }
            }
            aoVar = new ao(((Camera.Size) arrayList.get(0)).width, ((Camera.Size) arrayList.get(0)).height);
        }
        return aoVar;
    }

    public static /* synthetic */ int a(Camera.Size size, Camera.Size size2) {
        return (size2.width * size2.height) - (size.width * size.height);
    }

    @Override // android.hardware.Camera.ErrorCallback
    public void onError(int i, Camera camera) {
        if (i == 100) {
            try {
                o();
                p();
                return;
            } catch (Exception e) {
                n.b(e);
                StringBuilder sb = new StringBuilder("Legacy camera error during cleanup and setup camera: ");
                sb.append(e.getMessage());
                a(sb.toString());
                return;
            }
        }
        bl blVar = (bl) this.q.get();
        if (((Boolean) bl.d(new Object[]{blVar}, oh.a.c(), 57224317, -57224293, oh.a.c(), oh.a.c(), oh.a.c())).booleanValue() && i == 2) {
            t.c(blVar, c.CAMERA_EVICTED_CONTEXT_SWITCH, (String) null, (Throwable) null);
            return;
        }
        try {
            throw new RuntimeException("Legacy camera error: ".concat(String.valueOf(i)));
        } catch (Exception e2) {
            n.b(e2);
            a("Legacy camera error with code: ".concat(String.valueOf(i)));
        }
    }

    private void a(String str) {
        bf bfVar = this.q.get();
        if (bfVar != null) {
            t.c(bfVar, c.CAMERA_LEGACY_ERROR, "CameraLegacy error: ".concat(String.valueOf(str)), (Throwable) null);
            bfVar.b(str);
        }
    }

    private static JSONObject b(Camera.Parameters parameters) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("SupportedVideoSizes", e(parameters.getSupportedVideoSizes()));
            jSONObject.put("SupportedPreviewSizes", e(parameters.getSupportedPreviewSizes()));
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private static String e(List<Camera.Size> list) {
        if (list == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Camera.Size size : list) {
            sb.append(size.width);
            sb.append("x");
            sb.append(size.height);
            Object[] objArr = new Object[1];
            O((short) 1019, (short) (P | 688), R[47], objArr);
            sb.append((String) objArr[0]);
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    static /* synthetic */ void c(final aj ajVar) {
        ajVar.t.post(new Runnable() { // from class: com.facetec.sdk.aj$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.w();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0021 -> B:23:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void O(short r6, short r7, short r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.facetec.sdk.aj.R
            int r7 = 703 - r7
            int r6 = 1393 - r6
            int r8 = r8 + 44
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L11
            r3 = r8
            r4 = r2
            r8 = r6
            goto L28
        L11:
            r3 = r2
        L12:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L21:
            r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L28:
            int r6 = r6 + r3
            int r8 = r8 + 1
            r3 = r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.aj.O(short, short, short, java.lang.Object[]):void");
    }

    static void n() {
        byte[] bArr = new byte[1405];
        System.arraycopy("CVËr\u0004û\u0005û\u0001\u0005ú\u0001\u0006ù\u0001\u0007ø\u0001\b÷\u0005û\u0001\tö\fô\u0001\nõ\u0001\u000bô\u0001\fó\ró\u0001\u0004ÿü\u0005ÿü\u0001\u0004\u0000û\u0001\u0004\u0001ú\u0001\u0004\u0002ù\u0001\u0004\u0003ø\u0001\u0004\u0004÷\fô\u0001\u0004\u0005ö\u0001\u0004\u0006õ\u0001\u0004\u0007ô\u0005û\u0001\u0005ú\u0001\u0004\bó\u0005û\u0005ÿü\u0001\u0005þü\u0005û\u0005ÿü\u0001\u0005ÿû\u0001\u0005\u0000ú\u0005û\u0001\u0005ú\u0005û\u0001\u0005\u0001ù\u0001\u0005\u0002ø\u0005û\u0001\u0005ú\u0001\u0005\u0003÷\u0005û\ró\u0001\u0005þü\u0005û\ró\u0001\u0005ÿû\u0001\u0005\u0000ú\u0005\u0003ø\u0001\u0005\u0004ö\u0001\u0005\u0005õ\u0001\u0005\u0006ô\u0001\u0005\u0007ó\u0001\u0006ýü\u0001\u0006þû\u0005\u0004÷\u0001\u0006ÿú\u0001\u0006\u0000ù\u0001\u0006\u0001ø\u0005\u0005ö\u0001\u0006\u0002÷\u0001\u0005\u0000ú\u0005\u0006õ\u0005\u0007ô\u0001\u0006\u0003ö\u0005\bó\u0006þü\u0005\u0007ô\u0001\u0006\u0004õ\u0006ÿû\u0006\u0000ú\u0001\u0006\u0004õ\u0006\u0001ù\u0001\u0005\u0000ú\u0001\u0006\u0005ô\u0006\u0002ø\u0006\u0003÷\u0006\u0004ö\u0001\u0006\u0006ó\u0006þü\u0001\u0007üü\u0001\u0007ýû\u0001\u0007þú\u0001\u0007þú\u0001\u0006\u0005ô\u0006\u0002ø\u0006\u0005õ\u0006\u0006ô\u0006\u0007ó\u0001\u0006\u0006ó\u0006þü\u0001\u0007ÿù\u0001\u0007\u0000ø\u0001\u0007\u0001÷\u0001\u0007\u0001÷\u0001\u0007\u0002ö\u0007þû\u0001\u0007\u0003õ\u0007ÿú\u0001\u0007\u0003õ\u0001\u0007\u0004ô\u0005ÿü\u0001\u0007\u0005ó\ró\u0001\u0007\u0005ó\u0001\bûü\u0007\u0000ù\u0001\büû\u0007\u0001ø\u0001\bü÷\u0015ëÍ>õ\rùÇ%!þ÷\u0005ùýüý\u000b÷\u0015ëÍ>õ\rùÇ\u001b%\u0006ñ\u0002þ\rë\u000b\tðê\u0017\u0005\u0006â\u000b\u000b\tð\rö\u000eýúûÊ:ù\u0011ò\u0013ê\u0011óÉ\u0015\u001e\fø\rï\u0001û\u0001à\"ó\u0011óü\u0012ò\u000fÜ\"ó\u0011óü\u0012Ì\u001e\u000b\u0000öÿ\u0002\b\rö\u000eýúûÊ:ù\u0011ò\u0013ê\u0011óÉ\u0015\u001e\fø\rïÃ,\"ó\u0011óü\u0012Ì\u001e\u000b\u0000öÿ\u0002\b\u0001í\u0011\u0002Ü\"ó\u0011óü\u0012÷\u0015ëÍ>õ\rùÇDó\u0001È$\u0013\u0001ÿ\ró\tõ\u0002þ\u000f÷\u0015ëÍ>õ\rùÇ%!þ÷\u0005ùÛ3ô\u0003ø\u0001\r÷\u0015ëÍ>õ\rùÇ&\u0014\ný\bê\u0001\nùþ\u000fÙ\u0018\u000e\u0000î\u0006þ\u000f\u0000õ\tö÷\u0015ëÍ>õ\rùÇ\u00173ë\u0002\u000b\u0004õ\u0006ÿ\u0004û\u0005û\u0001\u0005ú\u0001\u0006ù\u0001\u0007ø\u0001\b÷\u0001\tö\u0001\nõ\u0001\u000bô\u0001\fó\u0001\u0004ÿü\u0001\u0004\u0000û\u0001\u0004\u0001ú\u0007\u0003ö\u0001\u0004\u0002ù\u0001\u0004\u0003ø\u0005û\u0001\u0004\u0004÷\u0001\u0004\u0005ö\u0001\u0004\u0006õ\u0007\u0004õ\u0001\u0004\u0007ô\u0001\u0004\bó\u0001\u0005þü\u0001\u0005ÿû\u0007\u0006ó\u0001\u0005\u0000ú\u0001\u0005\u0001ù\u0001\u0005\u0002ø\u0001\u0005\u0003÷\u0001\u0005\u0004ö\u0005û\u0001\u0005\u0005õ\u0005ÿü\u0001\u0005\u0006ô\u0001\u0005\u0007ó\u0001\u0006ýü\u0001\u0006þû\u0001\u0006ÿú\u0001\u0006\u0000ù\büü\u0001\u0006\u0001ø\u0001\u0006\u0002÷\u0005\u0007ô\u0001\u0006\u0003ö\u0001\tö\u0001\u0006\u0004õ\u0001\u0006\u0005ô\u0001\u0006\u0006ó\u0007\u0006ó\u0001\u0007üü\u0001\u0007ýû\u0001\u0007þú\u0001\u0007ÿù\u0007\u0006ó\u0001\u0007üü\u0001\u0007\u0000ø\u0001\u0007\u0001÷\u0001\u0007\u0002ö\u0001\u0006\u0006ó\u0007\u0006ó\u0001\u0005\u0000ú\u0005\u0004÷\u0001\u0007\u0003õ\u0005û\u0001\u0007\u0004ô\u0001\u0007\u0005ó\u0001\bûü\u0001\tö\u0001\büû\u0001\býú\u0001\bþù\u0007\u0006ó\u0001\u0005\u0000ú\u0005\u0004÷\u0001\u0007\u0003õ\u0005û\u0001\u0007\u0004ô\u0001\u0007\u0005ó\u0001\bþù\u0005û\u0005ÿü\u0001\bÿø\u0001\b\u0000÷\u0005\bó\u0005\bó\u0006\u0000ú\u0001\b\u0001ö\u0006\u0001ù\u0001\u0005\u0004ö\u0006\u0001ù\u0001\u0005\u0004ö\u0005\u0006õ\u0005\u0007ô\u0001\b÷\u0006\u0001ù\u0001\u0005\u0004ö\u0001\b\u0002õ\býû\bþú\bÿù\u0006\u0007ó\u0001\b\u0003ô\u0006þü\u0001\b\u0004ó\u0001\túü\u0001\tûû\u0001\tûû\u0001\tüú\b\u0000ø\b\u0001÷\u0001\týù\u0006þü\u0001\tþø\u0001\tÿ÷\u0001\t\u0000ö\u0001\t\u0001õ\u0005û\u0001\u0005ú\b\u0003õ\u0001\t\u0002ô\u0001\t\u0003ó\u0001\nùü\u0001\b\u0002õ\b\u0004ô\u0006\u0003÷\bÿù\u0006\u0007ó\u0001\b\u0003ô\u0005\bó\u0006\u0007ó\u0001\núû\u0001\nûú\u0001\nüù\u0001\t\u0001õ\u0001\u0006ÿú\u0001\u0006\u0000ù\b\u0005ó\tûü\u0001\nýø\u0001\u0006\u0002÷\u0005\u0007ô\b\u0003õ\u0001\u0006\u0003ö\u0001\tüú\tüû\u0006\u0004ö\u0001\týù\u0005\bó\u0006\u0007ó\u0001\nþ÷\u0001\nÿö\u0001\n\u0000õ\u0001\n\u0000õ\u0001\b\u0002õ\týú\u0006\u0005õ\bþú\bÿù\u0006\u0007ó\u0001\b\u0003ô\u0006þü\u0001\n\u0001ô\u0001\n\u0002ó\u0001\u000bøü\u0001\t\u0001õ\u0006\u0001ù\b\u0003õ\u0001\u0005\u0004ö\u0001\u000bùû\tþù\u0001\u000búú\tÿø\u0001\u000búú\u0001\u000bûù\t\u0000÷\u0001\u000büø\t\u0001ö\u0001\u000büø\u0001\u000bý÷\u0005ÿü\u0001\u000bþö\ró\u0001\u000bþö\u0001\u000bÿõ\t\u0002õ\u0001\u000b\u0000ô\u0007\u0000ù\u0001\u000b\u0000ô\u0001\u000b\u0001ó\t\u0003ô\u0001\f÷ü\t\u0004ó\u0001\f÷ü\u0001\føû\núü\u0001\fùú\nûû\u0001\fù÷\u0015ëÍGÿõ\u0003Â5\fÿõ\u0012ý\u0000ó\t\u0006º3\u0013ûþüúË\u00133ûþüúß-\u0000ýùü\rþ\u000fÍ-öï\u0012\u000f÷\u0015ëÍ>õ\rùÇ&\u0014\nóü\u0003\u0012ý\u0000ó\t\u0006à\u0014\nóü\u0003þ\u000fß!í\u0002\bé\u001eï\u0002\u0002".getBytes("ISO-8859-1"), 0, bArr, 0, 1405);
        R = bArr;
        P = 14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:617:0x03c4 A[Catch: all -> 0x0691, TryCatch #7 {all -> 0x0691, blocks: (B:602:0x03a2, B:687:0x0651, B:615:0x03be, B:617:0x03c4, B:618:0x03c5, B:621:0x03cf, B:622:0x03ed, B:623:0x03f1, B:626:0x040e, B:631:0x0433, B:632:0x0449, B:637:0x046f, B:638:0x0483, B:667:0x059a, B:639:0x0487, B:643:0x04a2, B:644:0x04b4, B:645:0x04c9, B:647:0x04f4, B:652:0x0519, B:656:0x0535, B:659:0x054d, B:660:0x0557, B:661:0x056b, B:666:0x0590, B:668:0x059f, B:669:0x05b3, B:674:0x05d8, B:675:0x05e7, B:676:0x05e8, B:681:0x060d, B:686:0x0631, B:688:0x0656, B:693:0x067a), top: B:787:0x03cf }] */
    /* JADX WARN: Removed duplicated region for block: B:618:0x03c5 A[Catch: all -> 0x0691, TryCatch #7 {all -> 0x0691, blocks: (B:602:0x03a2, B:687:0x0651, B:615:0x03be, B:617:0x03c4, B:618:0x03c5, B:621:0x03cf, B:622:0x03ed, B:623:0x03f1, B:626:0x040e, B:631:0x0433, B:632:0x0449, B:637:0x046f, B:638:0x0483, B:667:0x059a, B:639:0x0487, B:643:0x04a2, B:644:0x04b4, B:645:0x04c9, B:647:0x04f4, B:652:0x0519, B:656:0x0535, B:659:0x054d, B:660:0x0557, B:661:0x056b, B:666:0x0590, B:668:0x059f, B:669:0x05b3, B:674:0x05d8, B:675:0x05e7, B:676:0x05e8, B:681:0x060d, B:686:0x0631, B:688:0x0656, B:693:0x067a), top: B:787:0x03cf }] */
    /* JADX WARN: Removed duplicated region for block: B:752:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:756:0x07a8  */
    /* JADX WARN: Removed duplicated region for block: B:761:0x07b3  */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v52 */
    /* JADX WARN: Type inference failed for: r14v56 */
    /* JADX WARN: Type inference failed for: r4v124 */
    /* JADX WARN: Type inference failed for: r4v125 */
    /* JADX WARN: Type inference failed for: r4v126 */
    /* JADX WARN: Type inference failed for: r4v127 */
    /* JADX WARN: Type inference failed for: r4v38, types: [int] */
    /* JADX WARN: Type inference failed for: r4v64, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v91, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v92, types: [int] */
    /* JADX WARN: Type inference failed for: r4v95, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v47 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.lang.Object r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2190
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.aj.a(java.lang.Object):void");
    }

    @Override // com.facetec.sdk.ai
    void a(boolean z) {
        Object[] objArr;
        int i;
        Object string;
        Object obj;
        Class<?> cls;
        Object[] objArr2;
        dr drVar = new dr(this, z ? 1 : 0);
        short s = (short) 1389;
        byte[] bArr = R;
        Object[] objArr3 = new Object[1];
        O(s, (short) (s & 990), bArr[8], objArr3);
        char c = 0;
        String str = (String) objArr3[0];
        short s2 = (short) 1019;
        int i2 = P;
        Object[] objArr4 = new Object[1];
        O(s2, (short) (i2 | 688), bArr[47], objArr4);
        try {
            Object[] objArr5 = {(String) objArr4[0]};
            short s3 = (short) (i2 | 673);
            char c2 = 378;
            Object[] objArr6 = new Object[1];
            O(s2, s3, bArr[378], objArr6);
            Class<?> cls2 = Class.forName((String) objArr6[0]);
            Object[] objArr7 = new Object[1];
            O((short) 1004, (short) 698, bArr[1322], objArr7);
            String str2 = (String) objArr7[0];
            Object[] objArr8 = new Object[1];
            O(s2, s3, bArr[378], objArr8);
            Object[] objArr9 = (Object[]) cls2.getMethod(str2, Class.forName((String) objArr8[0])).invoke(str, objArr5);
            int[] iArr = new int[objArr9.length];
            int i3 = 0;
            while (i3 < objArr9.length) {
                Object[] objArr10 = new Object[1];
                objArr10[c] = objArr9[i3];
                short s4 = (short) 1000;
                int i4 = P;
                short s5 = (short) (i4 | 672);
                byte[] bArr2 = R;
                Object[] objArr11 = new Object[1];
                O(s4, s5, bArr2[c2], objArr11);
                Class<?> cls3 = Class.forName((String) objArr11[c]);
                Object[] objArr12 = objArr9;
                Object[] objArr13 = new Object[1];
                O((short) 984, (short) 696, (byte) 74, objArr13);
                String str3 = (String) objArr13[0];
                Object[] objArr14 = new Object[1];
                O(s2, (short) (i4 | 673), bArr2[378], objArr14);
                Object objInvoke = cls3.getMethod(str3, Class.forName((String) objArr14[0])).invoke(null, objArr10);
                Object[] objArr15 = new Object[1];
                O(s4, s5, bArr2[378], objArr15);
                Class<?> cls4 = Class.forName((String) objArr15[0]);
                Object[] objArr16 = new Object[1];
                O((short) 978, (short) 695, (byte) (-bArr2[493]), objArr16);
                iArr[i3] = ((Integer) cls4.getMethod((String) objArr16[0], null).invoke(objInvoke, null)).intValue();
                i3++;
                objArr9 = objArr12;
                c = 0;
                c2 = 378;
            }
            int i5 = 0;
            while (true) {
                int i6 = i5 + 1;
                try {
                } catch (Throwable th) {
                    th = th;
                }
                switch (drVar.e(iArr[i5])) {
                    case OFDOCR.OFDOCR_ERROR_FB_FAILURE_CLASSIFY /* -51 */:
                        i5 = 106;
                        break;
                    case OFDOCR.OFDOCR_ERROR_FB_FAILURE_DOWNLOAD_MODEL /* -50 */:
                        drVar.e(30);
                        if (drVar.e == 19) {
                            i6 = 14;
                        } else {
                            i5 = 12;
                        }
                        break;
                    case OFDOCR.OFDOCR_ERROR_SEND_OCRDATA_FAILURE /* -49 */:
                        i5 = 101;
                        break;
                    case OFDOCR.OFDOCR_ERROR_TEXT_DETECTOR_FAILURE /* -48 */:
                        drVar.e(30);
                        if (drVar.e == 0) {
                            i5 = 34;
                        } else {
                            i6 = 24;
                        }
                        break;
                    case -47:
                        i5 = 96;
                        break;
                    case OFDOCR.OFDOCR_ERROR_DISABLED /* -46 */:
                        drVar.e(30);
                        i5 = drVar.e == 9 ? 19 : 6;
                        break;
                    case -45:
                        i5 = 66;
                        break;
                    case -44:
                        i5 = 95;
                        break;
                    case -43:
                        drVar.e(12);
                        if (drVar.e == 0) {
                            i6 = 94;
                        }
                        break;
                    case -42:
                        i5 = 1;
                        break;
                    case -41:
                        i5 = 84;
                        break;
                    case -40:
                        drVar.e(12);
                        if (drVar.e == 0) {
                            i6 = 83;
                        }
                        break;
                    case -39:
                        drVar.b = 1;
                        drVar.e(2);
                        drVar.e(13);
                        N = drVar.e;
                        break;
                    case -38:
                        drVar.b = J;
                        drVar.e(6);
                        break;
                    case -37:
                        i5 = 16;
                        break;
                    case -36:
                        i5 = 75;
                        break;
                    case -35:
                        drVar.b = 4;
                        drVar.e(2);
                        drVar.e(3);
                        Context context = (Context) drVar.g;
                        drVar.e(3);
                        c cVar = (c) drVar.g;
                        drVar.e(3);
                        String str4 = (String) drVar.g;
                        drVar.e(3);
                        t.c(context, cVar, str4, (Throwable) drVar.g);
                        break;
                    case -34:
                        drVar.b = 1;
                        drVar.e(2);
                        drVar.e(3);
                        string = drVar.g.toString();
                        drVar.j = string;
                        drVar.e(4);
                        break;
                    case -33:
                        drVar.b = 2;
                        drVar.e(2);
                        drVar.e(3);
                        Object obj2 = drVar.g;
                        drVar.e(3);
                        try {
                            Object[] objArr17 = {drVar.g};
                            byte[] bArr3 = R;
                            Object[] objArr18 = new Object[1];
                            O((short) 849, (short) 680, bArr3[378], objArr18);
                            Class<?> cls5 = Class.forName((String) objArr18[0]);
                            Object[] objArr19 = new Object[1];
                            O((short) LogSeverity.EMERGENCY_VALUE, (short) 697, bArr3[1327], objArr19);
                            String str5 = (String) objArr19[0];
                            Object[] objArr20 = new Object[1];
                            O(s2, (short) (P | 673), bArr3[378], objArr20);
                            string = cls5.getMethod(str5, Class.forName((String) objArr20[0])).invoke(obj2, objArr17);
                            drVar.j = string;
                            drVar.e(4);
                        } catch (Throwable th2) {
                            Throwable cause = th2.getCause();
                            if (cause == null) {
                                throw th2;
                            }
                            throw cause;
                        }
                        break;
                    case -32:
                        try {
                            drVar.b = 1;
                            drVar.e(2);
                            drVar.e(3);
                            obj = drVar.g;
                            short s6 = (short) 827;
                            short s7 = (short) 684;
                            try {
                                byte[] bArr4 = R;
                                Object[] objArr21 = new Object[1];
                                O(s6, s7, bArr4[378], objArr21);
                                cls = Class.forName((String) objArr21[0]);
                                objArr2 = new Object[1];
                                O((short) 809, (short) 693, (byte) (bArr4[429] + 1), objArr2);
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            objArr = new Object[1];
                            O((short) 795, (short) 684, R[378], objArr);
                            if (Class.forName((String) objArr[0]).isInstance(th)) {
                            }
                            throw th;
                        }
                        try {
                            string = cls.getMethod((String) objArr2[0], null).invoke(obj, null);
                            drVar.j = string;
                            drVar.e(4);
                        } catch (Throwable th5) {
                            th = th5;
                            Throwable cause2 = th.getCause();
                            if (cause2 == null) {
                                throw th;
                            }
                            throw cause2;
                        }
                        break;
                    case -31:
                        drVar.b = 1;
                        drVar.e(2);
                        drVar.e(3);
                        try {
                            Object[] objArr22 = {drVar.g};
                            byte[] bArr5 = R;
                            Object[] objArr23 = new Object[1];
                            O((short) 849, (short) 680, bArr5[378], objArr23);
                            Class<?> cls6 = Class.forName((String) objArr23[0]);
                            Object[] objArr24 = new Object[1];
                            O(s2, (short) (P | 673), bArr5[378], objArr24);
                            string = cls6.getDeclaredConstructor(Class.forName((String) objArr24[0])).newInstance(objArr22);
                            drVar.j = string;
                            drVar.e(4);
                        } catch (Throwable th6) {
                            Throwable cause3 = th6.getCause();
                            if (cause3 == null) {
                                throw th6;
                            }
                            throw cause3;
                        }
                        break;
                    case -30:
                        string = "EXCEPTION: startPreview failed -- ";
                        drVar.j = string;
                        drVar.e(4);
                        break;
                    case -29:
                        string = c.STARTPREVIEW_EXCEPTION;
                        drVar.j = string;
                        drVar.e(4);
                        break;
                    case -28:
                        drVar.b = 1;
                        drVar.e(2);
                        drVar.e(3);
                        string = drVar.g;
                        drVar.j = string;
                        drVar.e(4);
                        break;
                    case -27:
                        drVar.b = 1;
                        drVar.e(2);
                        drVar.e(3);
                        Object obj3 = drVar.g;
                        short s8 = (short) 873;
                        short s9 = (short) 680;
                        try {
                            byte[] bArr6 = R;
                            Object[] objArr25 = new Object[1];
                            O(s8, s9, bArr6[378], objArr25);
                            Class<?> cls7 = Class.forName((String) objArr25[0]);
                            Object[] objArr26 = new Object[1];
                            O((short) 851, (short) LogSeverity.ALERT_VALUE, (byte) (bArr6[429] + 1), objArr26);
                            string = cls7.getMethod((String) objArr26[0], null).invoke(obj3, null);
                            drVar.j = string;
                            drVar.e(4);
                        } catch (Throwable th7) {
                            Throwable cause4 = th7.getCause();
                            if (cause4 == null) {
                                throw th7;
                            }
                            throw cause4;
                        }
                        break;
                    case -26:
                        try {
                            drVar.b = 1;
                            drVar.e(2);
                            drVar.e(3);
                            string = ((aj) drVar.g).q;
                            drVar.j = string;
                            drVar.e(4);
                        } catch (Throwable th8) {
                            th = th8;
                            objArr = new Object[1];
                            O((short) 795, (short) 684, R[378], objArr);
                            if (Class.forName((String) objArr[0]).isInstance(th) || i5 < 34 || i5 >= 49) {
                                throw th;
                            }
                            drVar.j = th;
                            drVar.e(35);
                            i5 = 49;
                        }
                        break;
                    case -25:
                        drVar.b = 1;
                        drVar.e(2);
                        drVar.e(3);
                        Object obj4 = drVar.g;
                        short s10 = (short) 971;
                        short s11 = (short) 680;
                        try {
                            byte[] bArr7 = R;
                            Object[] objArr27 = new Object[1];
                            O(s10, s11, bArr7[1327], objArr27);
                            Class<?> cls8 = Class.forName((String) objArr27[0]);
                            try {
                                Object[] objArr28 = new Object[1];
                                O((short) 884, (short) 691, bArr7[1322], objArr28);
                                cls8.getMethod((String) objArr28[0], null).invoke(obj4, null);
                            } catch (Throwable th9) {
                                th = th9;
                                Throwable cause5 = th.getCause();
                                if (cause5 == null) {
                                    throw th;
                                }
                                throw cause5;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                        }
                        break;
                    case -24:
                        drVar.b = 2;
                        drVar.e(2);
                        drVar.e(3);
                        Object obj5 = drVar.g;
                        drVar.e(3);
                        try {
                            Object[] objArr29 = {drVar.g};
                            byte[] bArr8 = R;
                            Object[] objArr30 = new Object[1];
                            O((short) 971, (short) 680, bArr8[1327], objArr30);
                            Class<?> cls9 = Class.forName((String) objArr30[0]);
                            Object[] objArr31 = new Object[1];
                            O((short) 939, (short) 685, bArr8[1322], objArr31);
                            String str6 = (String) objArr31[0];
                            short s12 = (short) 922;
                            Object[] objArr32 = new Object[1];
                            O(s12, (short) (s12 & 3836), bArr8[1327], objArr32);
                            cls9.getMethod(str6, Class.forName((String) objArr32[0])).invoke(obj5, objArr29);
                        } catch (Throwable th11) {
                            Throwable cause6 = th11.getCause();
                            if (cause6 == null) {
                                throw th11;
                            }
                            throw cause6;
                        }
                        break;
                    case -23:
                        drVar.b = 1;
                        drVar.e(2);
                        drVar.e(3);
                        final aj ajVar = (aj) drVar.g;
                        drVar.j = new Camera.PreviewCallback() { // from class: com.facetec.sdk.aj$$ExternalSyntheticLambda9
                            @Override // android.hardware.Camera.PreviewCallback
                            public final void onPreviewFrame(byte[] bArr9, Camera camera) throws Throwable {
                                this.f$0.b(bArr9, camera);
                            }
                        };
                        drVar.e(4);
                        break;
                    case SpaySdk.ERROR_SERVER_NO_RESPONSE /* -22 */:
                        return;
                    case SpaySdk.ERROR_NO_NETWORK /* -21 */:
                        drVar.b = 2;
                        drVar.e(2);
                        drVar.e(3);
                        ai aiVar = (ai) drVar.g;
                        drVar.e(13);
                        aiVar.f126o = drVar.e != 0;
                        break;
                    case -20:
                        drVar.b = 2;
                        drVar.e(2);
                        drVar.e(3);
                        aj ajVar2 = (aj) drVar.g;
                        drVar.e(13);
                        ajVar2.A = drVar.e != 0;
                        break;
                    case StandardIntegrityErrorCode.INTEGRITY_TOKEN_PROVIDER_INVALID /* -19 */:
                        drVar.b = 1;
                        drVar.e(2);
                        drVar.e(3);
                        Object obj6 = drVar.g;
                        short s13 = (short) 971;
                        short s14 = (short) 680;
                        try {
                            byte[] bArr9 = R;
                            Object[] objArr33 = new Object[1];
                            O(s13, s14, bArr9[1327], objArr33);
                            Class<?> cls10 = Class.forName((String) objArr33[0]);
                            short s15 = (short) 949;
                            Object[] objArr34 = new Object[1];
                            O(s15, (short) (s15 & 3838), bArr9[1322], objArr34);
                            cls10.getMethod((String) objArr34[0], null).invoke(obj6, null);
                        } catch (Throwable th12) {
                            Throwable cause7 = th12.getCause();
                            if (cause7 == null) {
                                throw th12;
                            }
                            throw cause7;
                        }
                        break;
                    case StandardIntegrityErrorCode.CLIENT_TRANSIENT_ERROR /* -18 */:
                        i5 = 102;
                        break;
                    case -17:
                        i5 = 104;
                        break;
                    case -16:
                        drVar.e(12);
                        if (drVar.e == 0) {
                            i = 23;
                            i5 = i;
                        }
                        break;
                    case -15:
                        i5 = 73;
                        break;
                    case -14:
                        i5 = 20;
                        break;
                    case IntegrityErrorCode.NONCE_IS_NOT_BASE64 /* -13 */:
                        break;
                    case -12:
                        drVar.e(11);
                        if (drVar.e == 0) {
                            i = 18;
                            i5 = i;
                        }
                        break;
                    case -11:
                        i5 = 70;
                        break;
                    case -10:
                        i5 = 85;
                        break;
                    case -9:
                        i5 = 107;
                        break;
                    case -8:
                        i5 = 109;
                        break;
                    case -7:
                        drVar.e(7);
                        i5 = drVar.e != 0 ? i6 : 11;
                        break;
                    case -6:
                        drVar.b = 1;
                        drVar.e(2);
                        drVar.e(3);
                        drVar.b = ((aj) drVar.g).A ? 1 : 0;
                        drVar.e(6);
                        break;
                    case -5:
                        i5 = 97;
                        break;
                    case -4:
                        i5 = 99;
                        break;
                    case -3:
                        drVar.e(5);
                        if (drVar.e == 0) {
                            i5 = 5;
                        }
                        break;
                    case -2:
                        drVar.b = 1;
                        drVar.e(2);
                        drVar.e(3);
                        drVar.j = ((aj) drVar.g).p;
                        drVar.e(4);
                        break;
                    case -1:
                        i5 = 63;
                        break;
                    default:
                        break;
                }
            }
            throw th;
        } catch (Throwable th13) {
            Throwable cause8 = th13.getCause();
            if (cause8 == null) {
                throw th13;
            }
            throw cause8;
        }
    }
}
