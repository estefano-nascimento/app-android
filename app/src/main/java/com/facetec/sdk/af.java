package com.facetec.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import android.text.TextUtils;
import android.util.Range;
import android.util.Size;
import android.util.TypedValue;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import androidx.core.app.ActivityCompat;
import com.facetec.sdk.ai;
import com.facetec.sdk.ak;
import com.facetec.sdk.by;
import com.google.android.play.core.integrity.model.IntegrityErrorCode;
import com.google.android.play.core.integrity.model.StandardIntegrityErrorCode;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class af extends ai {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static Boolean Q;
    private static Boolean R;
    private static Surface S;
    private static /* synthetic */ boolean T;
    private static int U;
    private static int V;
    private static final byte[] X = null;
    private static final int Y = 0;
    private CameraCaptureSession A;
    private int B;
    private CameraDevice C;
    private HandlerThread D;
    private Handler G;
    private Object H;
    private CaptureRequest.Builder I;
    private final TextureView.SurfaceTextureListener W;
    private final WeakReference<bf> p;
    private final ao v;

    /* JADX INFO: renamed from: x */
    private String f125x;
    private final h y;
    private CameraCharacteristics z;
    private final ee w = new ee() { // from class: com.facetec.sdk.af$$ExternalSyntheticLambda3
        @Override // com.facetec.sdk.ee
        public final void oia(Object obj) throws Throwable {
            this.f$0.e(obj);
        }
    };
    private final Semaphore u = new Semaphore(1);
    private boolean E = false;
    private boolean F = false;
    private boolean L = false;
    boolean m = false;
    int n = 0;
    int q = 0;
    int t = 0;
    private boolean K = false;
    int s = 0;
    private boolean M = false;
    private boolean J = false;
    private boolean N = false;
    private CameraCaptureSession.StateCallback P = new CameraCaptureSession.StateCallback() { // from class: com.facetec.sdk.af.1
        AnonymousClass1() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public final void onConfigured(CameraCaptureSession cameraCaptureSession) throws Throwable {
            bc.c("CTCCST");
            af.e(af.this, cameraCaptureSession);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            af.b(af.this, c.CAMERA_CONFIGURE_FAILED_DEFAULT, "");
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public final void onReady(CameraCaptureSession cameraCaptureSession) {
            super.onReady(cameraCaptureSession);
            af.e(af.this);
            if (!af.this.J || af.this.I == null || af.this.A == null) {
                return;
            }
            af.c(af.this);
            try {
                af.this.A.setRepeatingRequest(af.this.I.build(), af.this.r, null);
            } catch (Exception unused) {
            }
        }
    };
    CameraCaptureSession.CaptureCallback r = new CameraCaptureSession.CaptureCallback() { // from class: com.facetec.sdk.af.2
        AnonymousClass2() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
            if (!af.this.m) {
                af.this.m = true;
            }
            if (af.this.t > 1) {
                af afVar = af.this;
                c cVar = c.CAMERA_CAPTURE_FAILED_DEFAULT;
                StringBuilder sb = new StringBuilder("Capture Complete After No Data Consec. Fails:  ");
                sb.append(af.this.q);
                af.b(afVar, cVar, sb.toString());
            }
            af.this.q = 0;
            af.this.t = 0;
            af.this.s = 0;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
            if (captureFailure.getReason() == 1) {
                return;
            }
            if (af.this.n == 0) {
                if (!af.this.m && !captureFailure.wasImageCaptured()) {
                    af.b(af.this, c.CAMERA_CAPTURE_FAILED_DEFAULT, "Fallback To Legacy Camera");
                    af.b(af.this, c.CAMERA_CAPTURE_FAILED_ATTEMPT_FALLBACK, ai.g());
                }
            } else if (af.this.t == 1 && !captureFailure.wasImageCaptured()) {
                af afVar = af.this;
                c cVar = c.CAMERA_CAPTURE_FAILED_DEFAULT;
                StringBuilder sb = new StringBuilder("Detected No Data Consec. Fails:  ");
                sb.append(af.this.t + 1);
                sb.append(" | Consec. Fails:  ");
                sb.append(af.this.q + 1);
                sb.append(" | Captured: ");
                sb.append(captureFailure.wasImageCaptured());
                af.b(afVar, cVar, sb.toString());
            } else if (af.this.q == 20) {
                af afVar2 = af.this;
                c cVar2 = c.CAMERA_CAPTURE_FAILED_DEFAULT;
                StringBuilder sb2 = new StringBuilder("Camera Capture Hang Detected -- Consec. Fails:  ");
                sb2.append(af.this.q + 1);
                sb2.append(" | Captured: ");
                sb2.append(captureFailure.wasImageCaptured());
                af.b(afVar2, cVar2, sb2.toString());
            }
            if (!captureFailure.wasImageCaptured()) {
                af.this.t++;
            }
            af.this.n++;
            af.this.q++;
            k.e = Math.max(af.this.q, k.e);
            k.i = Math.max(af.this.t, k.i);
        }
    };
    private final CameraDevice.StateCallback O = new CameraDevice.StateCallback() { // from class: com.facetec.sdk.af.3
        AnonymousClass3() {
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onOpened(CameraDevice cameraDevice) throws Throwable {
            bc.c("CTOT");
            af.c(af.this, cameraDevice);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onDisconnected(CameraDevice cameraDevice) {
            af.e(af.this, cameraDevice);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onError(CameraDevice cameraDevice, int i) {
            af.a(af.this, cameraDevice, i);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onClosed(CameraDevice cameraDevice) throws Throwable {
            af.g(af.this);
        }
    };

    static {
        init$0();
        m();
        V = 0;
        U = 1;
        T = true;
        S = null;
        R = null;
        Q = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void aa(short r5, byte r6, short r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = com.facetec.sdk.af.$$a
            int r7 = r7 + 97
            int r6 = r6 * 4
            int r6 = 4 - r6
            int r5 = r5 * 3
            int r1 = 1 - r5
            byte[] r1 = new byte[r1]
            r2 = 0
            int r5 = 0 - r5
            if (r0 != 0) goto L17
            r4 = r7
            r3 = r2
            r7 = r5
            goto L29
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r5) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L25:
            int r3 = r3 + 1
            r4 = r0[r6]
        L29:
            int r7 = r7 + r4
            int r6 = r6 + 1
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.af.aa(short, byte, short, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{87, -7, 5, -116};
        $$b = 4;
    }

    @Override // com.facetec.sdk.ai
    final void a(boolean z) {
    }

    @Override // com.facetec.sdk.ai
    public final View b() {
        return this.y;
    }

    @Override // com.facetec.sdk.ai
    final void c(Camera.PictureCallback pictureCallback) {
    }

    @Override // com.facetec.sdk.ai
    final void d(ViewGroup viewGroup) {
    }

    @Override // com.facetec.sdk.ai
    final void d(boolean z) {
    }

    @Override // com.facetec.sdk.ai
    final void d(boolean z, ViewGroup viewGroup) {
    }

    static /* synthetic */ boolean c(af afVar) {
        afVar.J = false;
        return false;
    }

    static /* synthetic */ boolean e(af afVar) {
        afVar.N = true;
        return true;
    }

    af(Activity activity) throws Throwable {
        AnonymousClass5 anonymousClass5 = new TextureView.SurfaceTextureListener() { // from class: com.facetec.sdk.af.5
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            AnonymousClass5() {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                af.b(af.this, i, i2);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                af.this.c(i, i2);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                try {
                    af.this.b(false);
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            }
        };
        this.W = anonymousClass5;
        this.p = new WeakReference<>((bf) activity);
        if (!bd.h) {
            this.v = h();
        } else {
            this.v = f();
        }
        h hVar = new h(activity);
        this.y = hVar;
        HandlerThread handlerThread = new HandlerThread("CameraBackground");
        this.D = handlerThread;
        handlerThread.start();
        this.G = new Handler(this.D.getLooper());
        if (hVar.isAvailable()) {
            b(activity, hVar.getWidth(), hVar.getHeight());
        } else {
            hVar.setSurfaceTextureListener(anonymousClass5);
        }
    }

    public static /* synthetic */ int d(Size size, Size size2) {
        return Integer.compare(size.getHeight() * size.getWidth(), size2.getHeight() * size2.getWidth());
    }

    private void b(Activity activity) throws Throwable {
        a(activity, f(activity));
    }

    private void e(Activity activity) throws Throwable {
        a(activity, g(activity));
    }

    private void a(Activity activity, b bVar) throws Throwable {
        if (bVar != null) {
            String str = bVar.c;
            CameraCharacteristics cameraCharacteristics = bVar.a;
            StreamConfigurationMap streamConfigurationMap = bVar.b;
            int iIntValue = ((Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
            this.B = iIntValue;
            j = iIntValue;
            activity.getWindowManager().getDefaultDisplay().getSize(new Point());
            activity.getWindowManager().getDefaultDisplay().getRealSize(new Point());
            if (dp.a((Context) activity).getConfiguration().orientation == 2) {
                this.y.setAspectRatio(this.v.b, this.v.c);
            } else {
                this.y.setAspectRatio(this.v.c, this.v.b);
            }
            a(activity, streamConfigurationMap);
            this.f125x = str;
            this.z = cameraCharacteristics;
            return;
        }
        throw new ak(ak.e.FRONT_FACING_NOT_FOUND);
    }

    static final class b {
        CameraCharacteristics a;
        StreamConfigurationMap b;
        String c;
        boolean e = false;

        b() {
        }
    }

    private static b g(Context context) throws ak {
        return a(context, 1);
    }

    private static b f(Context context) throws ak {
        return a(context, 0);
    }

    private static CameraManager j(Context context) {
        return (CameraManager) context.getApplicationContext().getSystemService("camera");
    }

    private static b a(Context context, int i) throws ak {
        CameraCharacteristics cameraCharacteristics;
        Integer num;
        StreamConfigurationMap streamConfigurationMap;
        CameraManager cameraManagerJ = j(context);
        try {
            String[] cameraIdList = cameraManagerJ.getCameraIdList();
            CameraAccessException e = null;
            for (String str : cameraIdList) {
                try {
                    cameraCharacteristics = cameraManagerJ.getCameraCharacteristics(str);
                    num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                } catch (CameraAccessException e2) {
                    e = e2;
                    e.getMessage();
                }
                if ((num == null || num.intValue() == i || (Build.MODEL.equals("Lenovo YT3-850F") && cameraIdList.length == 1)) && (streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) != null) {
                    Integer num2 = (Integer) cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
                    b bVar = new b();
                    bVar.c = str;
                    bVar.a = cameraCharacteristics;
                    bVar.b = streamConfigurationMap;
                    if (num2.intValue() != 2) {
                        bVar.e = true;
                    }
                    return bVar;
                }
            }
            if (e == null) {
                return null;
            }
            throw new ak(ak.e.ACCESS_ERROR, e);
        } catch (CameraAccessException e3) {
            throw new ak(e3);
        }
    }

    static boolean e(Context context) throws ak {
        synchronized (af.class) {
            if (R == null) {
                b bVarF = f(context);
                if (bVarF == null) {
                    return false;
                }
                R = Boolean.valueOf(bVarF.e);
            }
            return R.booleanValue();
        }
    }

    static boolean d(Context context) throws ak {
        synchronized (af.class) {
            if (Q == null) {
                b bVarG = g(context);
                if (bVarG == null) {
                    return false;
                }
                Q = Boolean.valueOf(bVarG.e);
            }
            return Q.booleanValue();
        }
    }

    private void b(Activity activity, int i, int i2) throws Throwable {
        if (this.F) {
            return;
        }
        if (ActivityCompat.checkSelfPermission(activity, "android.permission.CAMERA") != 0) {
            throw new ak(ak.e.PERMISSION_DENIED);
        }
        try {
            if (!bd.h) {
                b(activity);
            } else {
                e(activity);
            }
            c(i, i2);
            CameraManager cameraManagerJ = j(activity);
            if (cameraManagerJ == null) {
                throw new ak(ak.e.PERMISSION_DENIED);
            }
            try {
                if (!this.u.tryAcquire(2500L, TimeUnit.MILLISECONDS)) {
                    throw new ak(ak.e.OPEN_TIMEOUT);
                }
                bc.a("CTOT");
                bc.a("CTFFT");
                try {
                    t.c(activity, c.OPEN_FRONT_CAMERA2, (String) null, (Throwable) null);
                    cameraManagerJ.openCamera(this.f125x, this.O, (Handler) null);
                } catch (Exception e) {
                    this.u.release();
                    throw new ak(ak.e.UNKNOWN, e.getMessage());
                }
            } catch (InterruptedException e2) {
                n.b(e2);
                throw new ak(ak.e.LOCK_OPEN_TIMEOUT, e2);
            }
        } catch (CameraAccessException e3) {
            throw new ak(ak.e.UNKNOWN, e3.getMessage());
        }
    }

    public void b(boolean z) throws ak {
        boolean zTryAcquire;
        try {
            zTryAcquire = this.u.tryAcquire(z ? 1L : 10L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            n.b(e);
            zTryAcquire = false;
        }
        try {
            try {
                CameraCaptureSession cameraCaptureSession = this.A;
                if (cameraCaptureSession != null) {
                    cameraCaptureSession.close();
                    this.A = null;
                }
                CameraDevice cameraDevice = this.C;
                if (cameraDevice != null) {
                    cameraDevice.close();
                    this.C = null;
                }
            } catch (Exception e2) {
                throw new ak(ak.e.CLOSE_ERROR, e2);
            }
        } finally {
            if (zTryAcquire) {
                this.u.release();
            }
        }
    }

    @Override // com.facetec.sdk.ai
    final void a() throws Throwable {
        if (this.M) {
            if (this.K) {
                n();
                return;
            }
            CameraDevice cameraDevice = this.C;
            if (cameraDevice != null) {
                c(cameraDevice);
            } else {
                d(as.au);
            }
        }
    }

    private void n() throws Throwable {
        if (this.M) {
            int i = this.s;
            if (i > 0) {
                d(as.ao);
                return;
            }
            this.M = false;
            this.s = i + 1;
            if (this.y.isAvailable()) {
                try {
                    bf bfVar = this.p.get();
                    if (bfVar != null) {
                        b(bfVar, this.y.getWidth(), this.y.getHeight());
                        return;
                    }
                    return;
                } catch (ak unused) {
                    d(as.ar);
                    return;
                }
            }
            d(as.aw);
        }
    }

    private void d(String str) {
        bf bfVar = this.p.get();
        if (bfVar != null) {
            bfVar.b("Camera2 device error: UNRECOVERABLE");
            c cVar = c.CAMERA2_ERROR;
            StringBuilder sb = new StringBuilder("Camera2 device error: UNRECOVERABLE | ");
            sb.append(str);
            sb.append(" | ");
            sb.append(g());
            t.c(bfVar, cVar, sb.toString(), (Throwable) null);
        }
    }

    private void c(CameraDevice cameraDevice) {
        this.u.release();
        cameraDevice.close();
        this.C = null;
    }

    /* JADX INFO: renamed from: com.facetec.sdk.af$1 */
    final class AnonymousClass1 extends CameraCaptureSession.StateCallback {
        AnonymousClass1() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public final void onConfigured(CameraCaptureSession cameraCaptureSession) throws Throwable {
            bc.c("CTCCST");
            af.e(af.this, cameraCaptureSession);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            af.b(af.this, c.CAMERA_CONFIGURE_FAILED_DEFAULT, "");
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public final void onReady(CameraCaptureSession cameraCaptureSession) {
            super.onReady(cameraCaptureSession);
            af.e(af.this);
            if (!af.this.J || af.this.I == null || af.this.A == null) {
                return;
            }
            af.c(af.this);
            try {
                af.this.A.setRepeatingRequest(af.this.I.build(), af.this.r, null);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.af$2 */
    final class AnonymousClass2 extends CameraCaptureSession.CaptureCallback {
        AnonymousClass2() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
            if (!af.this.m) {
                af.this.m = true;
            }
            if (af.this.t > 1) {
                af afVar = af.this;
                c cVar = c.CAMERA_CAPTURE_FAILED_DEFAULT;
                StringBuilder sb = new StringBuilder("Capture Complete After No Data Consec. Fails:  ");
                sb.append(af.this.q);
                af.b(afVar, cVar, sb.toString());
            }
            af.this.q = 0;
            af.this.t = 0;
            af.this.s = 0;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
            if (captureFailure.getReason() == 1) {
                return;
            }
            if (af.this.n == 0) {
                if (!af.this.m && !captureFailure.wasImageCaptured()) {
                    af.b(af.this, c.CAMERA_CAPTURE_FAILED_DEFAULT, "Fallback To Legacy Camera");
                    af.b(af.this, c.CAMERA_CAPTURE_FAILED_ATTEMPT_FALLBACK, ai.g());
                }
            } else if (af.this.t == 1 && !captureFailure.wasImageCaptured()) {
                af afVar = af.this;
                c cVar = c.CAMERA_CAPTURE_FAILED_DEFAULT;
                StringBuilder sb = new StringBuilder("Detected No Data Consec. Fails:  ");
                sb.append(af.this.t + 1);
                sb.append(" | Consec. Fails:  ");
                sb.append(af.this.q + 1);
                sb.append(" | Captured: ");
                sb.append(captureFailure.wasImageCaptured());
                af.b(afVar, cVar, sb.toString());
            } else if (af.this.q == 20) {
                af afVar2 = af.this;
                c cVar2 = c.CAMERA_CAPTURE_FAILED_DEFAULT;
                StringBuilder sb2 = new StringBuilder("Camera Capture Hang Detected -- Consec. Fails:  ");
                sb2.append(af.this.q + 1);
                sb2.append(" | Captured: ");
                sb2.append(captureFailure.wasImageCaptured());
                af.b(afVar2, cVar2, sb2.toString());
            }
            if (!captureFailure.wasImageCaptured()) {
                af.this.t++;
            }
            af.this.n++;
            af.this.q++;
            k.e = Math.max(af.this.q, k.e);
            k.i = Math.max(af.this.t, k.i);
        }
    }

    private boolean c(CameraCharacteristics.Key<int[]> key, int i) {
        int[] iArr = (int[]) this.z.get(key);
        if (iArr != null) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public void c(int i, int i2) {
        bf bfVar = this.p.get();
        if (this.y == null || bfVar == null) {
            return;
        }
        int rotation = bfVar.getWindowManager().getDefaultDisplay().getRotation();
        Matrix matrix = new Matrix();
        float f = i;
        float f2 = i2;
        RectF rectF = new RectF(0.0f, 0.0f, f, f2);
        RectF rectF2 = new RectF(0.0f, 0.0f, this.v.c, this.v.b);
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        if (1 == rotation || 3 == rotation) {
            rectF2.offset(fCenterX - rectF2.centerX(), fCenterY - rectF2.centerY());
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            float fMax = Math.max(f2 / this.v.c, f / this.v.b);
            matrix.postScale(fMax, fMax, fCenterX, fCenterY);
            matrix.postRotate((rotation - 2) * 90, fCenterX, fCenterY);
        } else if (2 == rotation) {
            matrix.postRotate(180.0f, fCenterX, fCenterY);
        }
        this.y.setTransform(matrix);
    }

    /* JADX INFO: renamed from: com.facetec.sdk.af$3 */
    final class AnonymousClass3 extends CameraDevice.StateCallback {
        AnonymousClass3() {
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onOpened(CameraDevice cameraDevice) throws Throwable {
            bc.c("CTOT");
            af.c(af.this, cameraDevice);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onDisconnected(CameraDevice cameraDevice) {
            af.e(af.this, cameraDevice);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onError(CameraDevice cameraDevice, int i) {
            af.a(af.this, cameraDevice, i);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onClosed(CameraDevice cameraDevice) throws Throwable {
            af.g(af.this);
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.af$5 */
    final class AnonymousClass5 implements TextureView.SurfaceTextureListener {
        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        AnonymousClass5() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            af.b(af.this, i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            af.this.c(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            try {
                af.this.b(false);
                return true;
            } catch (Exception unused) {
                return true;
            }
        }
    }

    static ao h(Context context) throws ak {
        return e(context, f(context));
    }

    static ao i(Context context) throws ak {
        return e(context, g(context));
    }

    private static ao e(Context context, b bVar) throws ak {
        float[] fArr = {1.7f, 1.6f, 1.5f, 1.4f, 1.3f};
        ArrayList arrayList = new ArrayList();
        if (bVar == null) {
            throw new ak(ak.e.FRONT_FACING_NOT_FOUND);
        }
        Size[] outputSizes = bVar.b.getOutputSizes(SurfaceTexture.class);
        if (outputSizes.length == 0) {
            throw new ak(ak.e.NO_OUTPUT_SIZES);
        }
        Arrays.sort(outputSizes, new Comparator() { // from class: com.facetec.sdk.af$$ExternalSyntheticLambda5
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return af.b((Size) obj, (Size) obj2);
            }
        });
        StringBuilder sb = new StringBuilder();
        sb.append(outputSizes[0].getWidth());
        sb.append("x");
        sb.append(outputSizes[0].getHeight());
        ai.c = sb.toString();
        k.e(outputSizes);
        ay.a(context).getDefaultDisplay().getRealSize(new Point());
        for (int i = 0; i < 5; i++) {
            float f = fArr[i];
            for (Size size : outputSizes) {
                float width = size.getWidth();
                float height = size.getHeight();
                if (width <= 1920.0f && height <= 1080.0f) {
                    float f2 = width / height;
                    if (f2 >= f && f2 <= 1.9f && width >= 640.0f && width <= r3.y && height <= r3.x) {
                        arrayList.add(size);
                    }
                }
            }
            if (arrayList.size() > 0) {
                break;
            }
        }
        if (arrayList.size() > 0) {
            return new ao(((Size) arrayList.get(0)).getWidth(), ((Size) arrayList.get(0)).getHeight());
        }
        return new ao(outputSizes[0].getWidth(), outputSizes[0].getHeight());
    }

    public static /* synthetic */ int b(Size size, Size size2) {
        return (size2.getWidth() * size2.getHeight()) - (size.getWidth() * size.getHeight());
    }

    private JSONObject d(CaptureRequest.Builder builder) {
        Integer num = (Integer) builder.get(CaptureRequest.EDGE_MODE);
        Integer num2 = (Integer) builder.get(CaptureRequest.NOISE_REDUCTION_MODE);
        Integer num3 = (Integer) builder.get(CaptureRequest.TONEMAP_MODE);
        Integer num4 = (Integer) builder.get(CaptureRequest.SHADING_MODE);
        Integer num5 = (Integer) builder.get(CaptureRequest.COLOR_CORRECTION_ABERRATION_MODE);
        Integer num6 = (Integer) builder.get(CaptureRequest.COLOR_CORRECTION_MODE);
        Integer num7 = (Integer) builder.get(CaptureRequest.CONTROL_AF_MODE);
        Integer num8 = (Integer) builder.get(CaptureRequest.CONTROL_AE_MODE);
        Integer num9 = (Integer) builder.get(CaptureRequest.CONTROL_AE_ANTIBANDING_MODE);
        Integer num10 = (Integer) builder.get(CaptureRequest.CONTROL_AWB_MODE);
        Integer num11 = (Integer) builder.get(CaptureRequest.CONTROL_MODE);
        Integer num12 = (Integer) builder.get(CaptureRequest.CONTROL_SCENE_MODE);
        Integer num13 = (Integer) builder.get(CaptureRequest.CONTROL_EFFECT_MODE);
        Integer num14 = (Integer) builder.get(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE);
        Integer num15 = (Integer) builder.get(CaptureRequest.HOT_PIXEL_MODE);
        Integer num16 = (Integer) builder.get(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE);
        Range range = (Range) builder.get(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE);
        CameraCharacteristics cameraCharacteristics = this.z;
        int i = -1;
        int i2 = -1;
        Range[] rangeArr = cameraCharacteristics != null ? (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES) : null;
        if (Build.VERSION.SDK_INT >= 31) {
            i = (Integer) builder.get(CaptureRequest.SENSOR_PIXEL_MODE);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            i2 = (Integer) builder.get(CaptureRequest.CONTROL_EXTENDED_SCENE_MODE);
        }
        int i3 = Build.VERSION.SDK_INT >= 28 ? (Integer) builder.get(CaptureRequest.DISTORTION_CORRECTION_MODE) : -1;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("edgeMode", Integer.valueOf(a(num)));
            jSONObject.put("noiseReductionMode", a(num2));
            jSONObject.put("toneMapMode", a(num3));
            jSONObject.put("shaderMode", a(num4));
            jSONObject.put("colorCorrectionAberrationMode", a(num5));
            jSONObject.put("colorCorrectionMode", a(num6));
            jSONObject.put("afMode", a(num7));
            jSONObject.put("aeMode", a(num8));
            jSONObject.put("aeAntiBandingMode", a(num9));
            jSONObject.put("awbMode", a(num10));
            jSONObject.put("controlMode", a(num11));
            jSONObject.put("controlSceneMode", a(num12));
            jSONObject.put("controlEffectMode", a(num13));
            jSONObject.put("videoStabilizationMode", a(num14));
            jSONObject.put("hotPixelMode", a(num15));
            jSONObject.put("lensOpticalStabilizationMode", a(num16));
            jSONObject.put("sensorPixelMode", a(i));
            jSONObject.put("controlExtendedSceneMode", a(i2));
            jSONObject.put("distortionCorrectionMode", a(i3));
            if (rangeArr != null) {
                jSONObject.put("availableAETargetFPSRange", new JSONObject(Arrays.toString(rangeArr)));
            }
            if (range != null) {
                jSONObject.put("aeTargetFPSRange", new JSONObject(String.valueOf(range)));
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private static int a(Integer num) {
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.facetec.sdk.ai
    final void d() throws Throwable {
        Object obj = this.H;
        try {
            Object objD = al.d(-1183233842);
            if (objD == null) {
                char capsMode = (char) TextUtils.getCapsMode("", 0, 0);
                int mode = View.MeasureSpec.getMode(0);
                int jumpTapTimeout = ViewConfiguration.getJumpTapTimeout();
                byte b2 = (byte) ($$b - 4);
                byte b3 = b2;
                Object[] objArr = new Object[1];
                aa(b2, b3, (byte) (b3 + 2), objArr);
                objD = al.c(capsMode, 24 - mode, (jumpTapTimeout >> 16) + 24, 513159734, false, (String) objArr[0], new Class[0]);
            }
            ((Method) objD).invoke(obj, null);
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    @Override // com.facetec.sdk.ai
    public final void c(boolean z) throws Throwable {
        HandlerThread handlerThread = this.D;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            try {
                this.D.join();
                this.D = null;
                this.G.removeCallbacksAndMessages(null);
                this.G = null;
            } catch (InterruptedException e) {
                n.b(e);
            }
        }
        try {
            b(z);
        } catch (Exception unused) {
        }
        Object obj = this.H;
        if (obj != null) {
            try {
                Object objD = al.d(-1183234803);
                if (objD == null) {
                    char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0);
                    float fComplexToFraction = TypedValue.complexToFraction(0, 0.0f, 0.0f);
                    byte b2 = (byte) ($$b - 4);
                    byte b3 = b2;
                    Object[] objArr = new Object[1];
                    aa(b2, b3, (byte) (b3 + 1), objArr);
                    objD = al.c(keyRepeatTimeout, 23 - iLastIndexOf, (fComplexToFraction > 0.0f ? 1 : (fComplexToFraction == 0.0f ? 0 : -1)) + 24, 513163253, false, (String) objArr[0], new Class[0]);
                }
                ((Method) objD).invoke(obj, null);
                this.H = null;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        this.F = true;
    }

    @Override // com.facetec.sdk.ai
    final void e() throws Throwable {
        CaptureRequest.Builder builderCreateCaptureRequest;
        try {
            builderCreateCaptureRequest = this.C.createCaptureRequest(2);
        } catch (Exception e) {
            by.d(this.p.get(), as.as, e);
            builderCreateCaptureRequest = null;
        }
        boolean z = false;
        if (builderCreateCaptureRequest != null) {
            try {
                Object obj = this.H;
                try {
                    Object objD = al.d(-1183235764);
                    if (objD == null) {
                        char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0));
                        long globalActionKeyTimeout = ViewConfiguration.getGlobalActionKeyTimeout();
                        int edgeSlop = ViewConfiguration.getEdgeSlop();
                        byte b2 = (byte) ($$b - 4);
                        byte b3 = b2;
                        Object[] objArr = new Object[1];
                        aa(b2, b3, b3, objArr);
                        objD = al.c(cIndexOf, (globalActionKeyTimeout > 0L ? 1 : (globalActionKeyTimeout == 0L ? 0 : -1)) + 23, 24 - (edgeSlop >> 16), 513162164, false, (String) objArr[0], new Class[0]);
                    }
                    builderCreateCaptureRequest.addTarget((Surface) ((Method) objD).invoke(obj, null));
                    this.A.capture(builderCreateCaptureRequest.build(), null, this.G);
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            } catch (IllegalArgumentException unused) {
                z = true;
            } catch (Exception e2) {
                by.d(this.p.get(), as.av, e2);
            }
        }
        by.a(by.a.d, z);
    }

    static /* synthetic */ void e(af afVar, CameraCaptureSession cameraCaptureSession) {
        boolean zTryAcquire = false;
        try {
            try {
                zTryAcquire = afVar.u.tryAcquire(2L, TimeUnit.SECONDS);
            } catch (Exception e) {
                n.b(e);
                if (!zTryAcquire) {
                    return;
                }
            }
            if (afVar.C != null && afVar.A == null) {
                afVar.A = cameraCaptureSession;
                if (!bd.h) {
                    if (afVar.c(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES, 4)) {
                        afVar.I.set(CaptureRequest.CONTROL_AF_MODE, 4);
                    }
                } else if (afVar.c(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES, 3)) {
                    afVar.I.set(CaptureRequest.CONTROL_AF_MODE, 3);
                }
                if (afVar.c(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES, 1)) {
                    afVar.I.set(CaptureRequest.CONTROL_AE_MODE, 1);
                }
                bc.a("CTPRT");
                if (afVar.i && afVar.N) {
                    afVar.A.setRepeatingRequest(afVar.I.build(), afVar.r, null);
                } else {
                    afVar.J = true;
                }
                bc.c("CTPRT");
                if (!zTryAcquire) {
                    return;
                }
                afVar.u.release();
                return;
            }
            if (zTryAcquire) {
                afVar.u.release();
            }
        } catch (Throwable th) {
            if (zTryAcquire) {
                afVar.u.release();
            }
            throw th;
        }
    }

    static /* synthetic */ void b(af afVar, c cVar, String str) {
        bf bfVar = afVar.p.get();
        if (bfVar != null) {
            t.c(bfVar, cVar, str, (Throwable) null);
        }
    }

    static /* synthetic */ void c(af afVar, CameraDevice cameraDevice) throws Throwable {
        List<Surface> listAsList;
        bc.a("CTCPT");
        afVar.C = cameraDevice;
        afVar.K = false;
        try {
            try {
                if (afVar.H != null) {
                    SurfaceTexture surfaceTexture = afVar.y.getSurfaceTexture();
                    if (!T && surfaceTexture == null) {
                        throw new AssertionError();
                    }
                    surfaceTexture.setDefaultBufferSize(afVar.v.b, afVar.v.c);
                    Surface surface = new Surface(surfaceTexture);
                    Object obj = afVar.H;
                    try {
                        Object objD = al.d(-1183235764);
                        if (objD == null) {
                            char c = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
                            int threadPriority = Process.getThreadPriority(0);
                            int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L);
                            byte b2 = (byte) ($$b - 4);
                            byte b3 = b2;
                            Object[] objArr = new Object[1];
                            aa(b2, b3, b3, objArr);
                            objD = al.c(c, ((threadPriority + 20) >> 6) + 24, 24 - packedPositionGroup, 513162164, false, (String) objArr[0], new Class[0]);
                        }
                        Surface surface2 = (Surface) ((Method) objD).invoke(obj, null);
                        CaptureRequest.Builder builderCreateCaptureRequest = afVar.C.createCaptureRequest(1);
                        builderCreateCaptureRequest.set(CaptureRequest.CONTROL_MODE, 1);
                        builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AWB_LOCK, Boolean.FALSE);
                        builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_LOCK, Boolean.FALSE);
                        builderCreateCaptureRequest.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 0);
                        if (ay.d(ai.c.C0223c.e)) {
                            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_SCENE_MODE, 0);
                        } else if (afVar.c(CameraCharacteristics.CONTROL_AVAILABLE_SCENE_MODES, 11)) {
                            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_SCENE_MODE, 11);
                        }
                        if (ay.d(ai.c.C0223c.j)) {
                            if (builderCreateCaptureRequest.get(CaptureRequest.CONTROL_CAPTURE_INTENT) != null) {
                                builderCreateCaptureRequest.set(CaptureRequest.CONTROL_CAPTURE_INTENT, 4);
                            }
                            if (builderCreateCaptureRequest.get(CaptureRequest.CONTROL_AWB_MODE) != null) {
                                builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AWB_MODE, 0);
                            }
                        }
                        if (ay.d(ai.c.C0223c.b)) {
                            if (builderCreateCaptureRequest.get(CaptureRequest.EDGE_MODE) != null) {
                                builderCreateCaptureRequest.set(CaptureRequest.EDGE_MODE, 0);
                            }
                            if (builderCreateCaptureRequest.get(CaptureRequest.NOISE_REDUCTION_MODE) != null) {
                                builderCreateCaptureRequest.set(CaptureRequest.NOISE_REDUCTION_MODE, 0);
                            }
                        }
                        afVar.I = builderCreateCaptureRequest;
                        builderCreateCaptureRequest.addTarget(surface);
                        afVar.I.addTarget(surface2);
                        Surface surface3 = S;
                        if (surface3 != null) {
                            afVar.I.addTarget(surface3);
                        }
                        if (!afVar.L && bj.c()) {
                            afVar.L = true;
                            k.b = afVar.d(afVar.I);
                        }
                        bc.a("CTCCST");
                        Surface surface4 = S;
                        if (surface4 == null) {
                            listAsList = Arrays.asList(surface, surface2);
                        } else {
                            listAsList = Arrays.asList(surface, surface2, surface4);
                        }
                        afVar.C.createCaptureSession(listAsList, afVar.P, null);
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                }
            } catch (CameraAccessException e) {
                n.b(e);
            } catch (IllegalStateException unused) {
                if (afVar.p.get() != null) {
                    afVar.p.get().b(c.CAMERA_ALREADY_CLOSED.toString());
                    t.c(afVar.p.get(), c.CAMERA_ALREADY_CLOSED, (String) null, (Throwable) null);
                }
            }
            afVar.u.release();
            bc.c("CTCPT");
        } catch (Throwable th2) {
            afVar.u.release();
            throw th2;
        }
    }

    static /* synthetic */ void e(af afVar, CameraDevice cameraDevice) {
        afVar.c(cameraDevice);
        if (k) {
            return;
        }
        afVar.M = true;
    }

    static /* synthetic */ void a(af afVar, CameraDevice cameraDevice, int i) {
        afVar.c(cameraDevice);
        bf bfVar = afVar.p.get();
        if (bfVar != null) {
            if (k) {
                bfVar.b("Camera2 device error: ".concat(String.valueOf(i)));
            } else {
                afVar.M = true;
            }
            t.c(bfVar, c.CAMERA2_ERROR, "Camera2 device error: ".concat(String.valueOf(i)), (Throwable) null);
        }
    }

    static /* synthetic */ void g(af afVar) throws Throwable {
        afVar.K = true;
        if (k && afVar.M) {
            afVar.n();
        }
    }

    static /* synthetic */ void b(af afVar, int i, int i2) {
        bf bfVar = afVar.p.get();
        if (bfVar != null) {
            try {
                afVar.b(bfVar, i, i2);
            } catch (Throwable th) {
                c cVar = c.CAMERA2_ERROR;
                StringBuilder sb = new StringBuilder("Camera2 SurfaceTexture error: ");
                sb.append(th.getMessage());
                t.c(bfVar, cVar, sb.toString(), th);
                StringBuilder sb2 = new StringBuilder("Camera 2 SurfaceTexture error: ");
                sb2.append(th.getMessage());
                bfVar.b(sb2.toString());
            }
        }
    }

    private static void Z(short s, short s2, byte b2, Object[] objArr) {
        int i = 2169 - s;
        byte[] bArr = X;
        int i2 = b2 + 44;
        byte[] bArr2 = new byte[s2 + 1];
        int i3 = -1;
        if (bArr == null) {
            i3 = -1;
            i2 = (-i) + i2;
            i = i;
        }
        while (true) {
            int i4 = i3 + 1;
            int i5 = i + 1;
            bArr2[i4] = (byte) i2;
            if (i4 == s2) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            i3 = i4;
            i2 = (-bArr[i5]) + i2;
            i = i5;
        }
    }

    static void m() {
        byte[] bArr = new byte[2195];
        System.arraycopy("&\u0081¯<ü\u0005ø\bÿû\u0006ÿú\u0007ÿù\bÿø\tÿ÷\nÿö\u000bÿõ\fø\bô\fÿô\rÿü\u0001\u0004ø\bÿü\u0000\u0005ÿüÿ\u0006ÿüþ\u0007ó\rû\u0000\u0005ÿüý\bÿüü\tÿüû\nÿüú\u000bûÿ\u0006ÿüù\fûþ\u0007ÿüø\rÿû\u0002\u0004ÿû\u0001\u0005ÿû\u0000\u0006ûÿ\u0006ûý\bÿûÿ\u0007ø\bÿûþ\bÿûý\tø\bûü\tÿûü\nÿû\u0000\u0006ûû\nûú\u000bÿûû\u000bûù\fÿû\u0000\u0006ÿûú\fûø\rú\u0002\u0004ú\u0001\u0005ú\u0000\u0006ÿûù\rúÿ\u0007ú\u0000\u0006ÿú\u0003\u0004ÿú\u0002\u0005ÿú\u0001\u0006ÿú\u0000\u0007ÿ÷\nÿö\u000búü\nÿúÿ\bûú\u000bÿõ\fÿûú\fúû\u000búú\fÿûù\rúÿ\u0007ú\u0000\u0006ÿúþ\tÿúý\nÿúü\u000bÿúü\u000bÿúû\fúù\rù\u0003\u0004ú\u0000\u0006ÿúú\rúÿ\u0007ú\u0000\u0006ÿù\u0004\u0004ÿù\u0003\u0005ÿù\u0002\u0006ÿú\u0000\u0007ø\bÿû\u0006ù\u0002\u0005ûú\u000bÿù\u0001\u0007ÿù\u0000\bÿùÿ\tÿùþ\nù\u0000\u0007ÿùý\u000bùÿ\bÿùý\u000bÿùü\fô\fÿùû\rûü\tÿùû\rÿø\u0005\u0004ùþ\tÿø\u0004\u0005ùý\nÿø\u0004\të\u00153Â\u000bó\u00079Ûß\u0002\tû\u0007\u0003\u0004\u0003õ\të\u00153Â\u000bó\u00079åÛú\u000fþ\u0002ó\u0015õ÷\u0010\u0016éûú\u001eõõ÷\u0010\të\u00153Â\u000bó\u00079¼\rÿ8Üíÿ\u0001ó\r÷\u000bþ\u0002ñü\u0005ø\bÿû\u0006ÿú\u0007ÿù\bÿø\tø\bô\fÿ÷\nø\bÿö\u000bÿõ\fÿô\rÿü\u0001\u0004ø\bÿö\u000bø\bÿü\u0000\u0005ÿüÿ\u0006ÿüþ\u0007ÿüý\bûû\nûú\u000bÿüü\tûù\fÿüû\núÿ\u0007ùú\rÿüú\u000bÿüù\fø\u0004\u0004ø\u0003\u0005ú\u0002\u0004ú\u0001\u0005ú\u0000\u0006ÿüø\rúÿ\u0007ú\u0000\u0006ÿû\u0002\u0004ÿû\u0001\u0005ÿû\u0000\u0006ÿû\u0000\u0006ÿûÿ\u0007ø\u0002\u0006ø\u0003\u0005ø\u0001\u0007ÿûþ\búÿ\u0007ú\u0000\u0006ÿûý\tÿûü\nÿûû\u000bÿûû\u000bÿûú\fø\u0000\bÿûù\røÿ\tÿûù\rÿú\u0003\u0004ô\fÿú\u0002\u0005ûü\tÿú\u0002ü\u0005ûÿ\u0006ÿû\u0006ÿú\u0007ó\rû\u0000\u0005ÿù\bÿø\tÿ÷\nøþ\nÿö\u000bÿõ\fÿô\rÿü\u0001\u0004ÿü\u0000\u0005ÿüÿ\u0006øý\u000bÿüþ\u0007øü\føû\rÿüý\b÷\u0005\u0004÷\u0003\u0006ÿüü\tÿüû\nÿüú\u000bÿüù\f÷\u0002\u0007ÿüø\rÿû\u0002\u0004ÿû\u0001\u0005ÿû\u0000\u0006÷\u0001\b÷\u0000\tÿûÿ\u0007ÿû\u0002\u0004ÿûþ\b÷ÿ\n÷þ\u000bÿûý\tÿûü\n÷ý\fÿûû\u000bÿûú\fÿûù\rô\fÿú\u0003\u0004÷ü\rÿú\u0002\u0005ô\fø\u0003\u0005ÿú\u0001\u0006ö\u0006\u0004ö\u0005\u0005÷þ\u000bö\u0004\u0006ÿú\u0000\u0007ÿúÿ\bûú\u000bö\u0003\u0007ÿúþ\tÿúý\nÿúü\u000bö\u0001\tÿúü\u000bö\u0000\nÿüý\bö\u0005\u0005ÿúû\fúÿ\u0007ÿúú\rÿù\u0004\u0004ÿù\u0003\u0005öþ\fÿù\u0002\u0006ÿù\u0003\u0005ÿù\u0001\u0007ô\fÿù\u0000\bûü\tÿùÿ\töý\rÿùþ\n÷\u0005\u0004ÿùý\u000bÿùü\fÿùû\rÿø\u0005\u0004ÿø\u0004\u0005ø\bûÿ\u0006õ\u0007\u0004ÿø\u0003\u0006ÿø\u0002\u0007õ\u0006\u0005ÿø\u0001\bõ\u0005\u0006ÿø\u0000\tÿøÿ\nõ\u0004\u0007÷\u0001\bÿø\u0000\tÿøþ\u000bõ\u0003\bõ\u0002\tõ\u0001\nÿüø\rõ\u0001\nÿûÿ\u0007õ\u0000\u000bõÿ\fúü\nû\u0000\u0005õþ\rô\b\u0004ô\u0007\u0005ô\u0006\u0006ÿøý\fô\u0005\u0007ÿøü\rÿ÷\u0006\u0004ÿ÷\u0005\u0005ô\u0004\bô\u0003\tó\rô\u0002\nÿûÿ\u0007ô\u0001\u000bÿüø\rô\u0000\fú\u0002\u0004ôÿ\rÿ÷\u0004\u0006ÿ÷\u0003\u0007ÿ÷\u0002\bó\b\u0005ÿ÷\u0001\tÿ÷\u0000\nÿ÷ÿ\u000bô\u0001\u000bÿüø\ró\u0007\u0006ÿûÿ\u0007õ\u0004\u0007ó\u0006\u0007ó\u0005\bÿ÷þ\fó\u0003\nÿ÷ý\rÿö\u0007\u0004ÿö\u0006\u0005ó\u0001\fó\u0000\ró\u0003\nÿö\u0005\u0006ÿ÷\u0002\bÿ÷\u0005\u0005û\u0001\u0000\u0004ÿøý\fûÿ\u0006ÿö\u0004\u0007ÿö\u0003\bÿö\u0002\tû\u0001ÿ\u0005ÿö\u0002\tÿö\u0001\nûÿ\u0006ÿö\u0000\u000bû\u0001þ\u0006ÿøÿ\nûÿ\u0006ÿøþ\u000bÿø\u0001\bû\u0000\u0005ÿö\u0001\nûÿ\u0006ÿüø\rûÿ\u0006ÿûÿ\u0007ÿöÿ\fÿöþ\rÿüù\fûÿ\u0006ÿüø\rÿû\u0002\u0004ÿû\u0001\u0005ÿû\u0000\u0006ûÿ\u0006ÿûÿ\u0007ÿû\u0002\u0004ÿûþ\bÿõ\b\u0004û\u0001ý\u0007ÿõ\u0007\u0005ÿõ\u0006\u0006ø\bÿõ\u0005\u0007ÿõ\u0004\bÿõ\u0003\tÿõ\u0002\nø\bÿõ\u0001\u000bø\bÿõ\u0000\fÿõÿ\rÿõ\u0002\nÿô\t\u0004ó\rû\u0000\u0005ÿô\b\u0005ûÿ\u0006ÿô\u0007\u0006ÿô\u0006\u0007ûú\u000bûÿ\u0006ÿô\u0005\bÿüÿ\u0006úÿ\u0007û\u0001ü\bûú\u000bÿô\u0004\túÿ\u0007úÿ\u0007û\u0001û\tÿú\u0001\u0006úÿ\u0007úÿ\u0007û\u0001û\tÿùÿ\tÿô\u0003\nû\u0001ú\nø\u0003\u0005ø\u0001\u0007ÿô\u0002\u000búÿ\u0007ú\u0000\u0006ÿô\u0001\fÿô\u0000\rÿü\u0001\u0000\u0004ÿü\u0001\u0000\u0004ÿô\u0003\nû\u0001ù\u000bø\u0003\u0005ú\u0002\u0004úú\fÿô\u0002\u000búÿ\u0007ú\u0000\u0006ÿü\u0001ÿ\u0005ÿü\u0001þ\u0006ÿü\u0001ý\u0007ûü\tÿú\u0003\u0004ÿü\u0001ü\bû\u0001ø\fù\u0003\u0004ú\u0000\u0006ÿü\u0001û\túÿ\u0007ú\u0000\u0006ÿü\u0001ú\nÿü\u0001ù\u000bÿü\u0001ø\fÿü\u0001ø\fÿü\u0001ü\bû\u0001÷\rúú\fÿü\u0001û\tû\u0001ü\bÿü\u0001÷\rÿü\u0000\u0001\u0004ÿü\u0000\u0000\u0005û\u0000\u0001\u0004ÿúü\u000bÿô\u0003\nû\u0000\u0000\u0005ø\u0003\u0005ú\u0002\u0004úú\fÿô\u0002\u000bû\u0001ü\bÿü\u0000ÿ\u0006ÿü\u0000þ\u0007ÿü\u0000ý\bÿü\u0000ý\bÿô\u0003\nû\u0000ÿ\u0006úú\fÿô\u0002\u000búÿ\u0007ú\u0000\u0006ÿü\u0000ü\tÿü\u0000û\nÿü\u0000ú\u000bÿüÿ\u0006õ\u0001\nû\u0000\u0005û\u0000þ\u0007øÿ\tû\u0000ý\bÿö\u0002\tÿô\u0003\nû\u0000ü\tû\u0000û\núú\fÿô\u0002\u000búÿ\u0007ú\u0000\u0006ÿü\u0000ù\fÿü\u0000ø\rÿüÿ\u0002\u0004ÿüÿ\u0006öþ\fû\u0000ú\u000bû\u0000ù\fÿüÿ\u0001\u0005ÿù\u0003\u0005ÿù\u0001\u0007ÿüÿ\u0000\u0006û\u0000ø\rÿüÿÿ\u0007ûÿ\u0002\u0004ÿüÿÿ\u0007ÿüÿþ\bûÿ\u0001\u0005ÿüÿý\tø\u0000\bÿüÿý\tÿüÿü\nø\u0000\bÿüÿû\u000bûÿ\u0000\u0006ÿüÿûó\nò\u0003\u0006\u00056¼\r÷\nÿóÿ\u0010ñ\tùüFíÕ\u0000ý\f\u0002í\u000bú\u0001ó\nò\u0003\u0006\u00056Æ\u0007ï\u000eí\u0016ï\r7Ë\u0002ô\bó\u0011/\u0004¾\u000fï\u0011ôúEÛß\u0002\r\u0004ô*Ô\u0001\bý\u0002ò\u0003\u0011í\u000bú\u0001!ìñ\u0002ñ%Ú\u0001\u0004û\u0001!êï\u0015ò\të\u00153¹\u0001\u000bý>æçî\u000b\u001bìñ\të\u00153Â\u000bó\u00079Ûß\u0002\tû\u0007%Í\fý\bÿóó\nò\u0003\u0006\u00056¹\u0001\u000bý>Ûêï\u0015\u0002ñ\u001dî\u0005ð\fñ\u0000\u000b÷\n\u0002ñ,ãü\u0002ÿô\të\u00153¹\u0001\u000bý>íßïÿ\u0002\u0011þï'ìñ\të\u00153Â\u000bó\u00079ßíø\u0005\u0002ï\të\u00153Â\u000bó\u00079àÙ\b\u000býóû\u0001\nï\u0015\të\u00153¹\u0001\u000bý>íÏ\u0000\u0011è\u0006\u0004ýþ\u000fâ\të\u00153Â\u000bó\u00079ßíø\u0005\u0002ï9\të\u00153¹\u0001\u000bý>ëÔ\u0002ý\u000fï\u0011í\u0005ý\të\u00153Â\u000bó\u00079Úìö\u0003ø\u0016ÿö\u0007\u0002ñ'èò\u0000\u0012ú\u0002\të\u00153Â\u000bó\u00079ÜÝ\u0007ú\u000bü\b Í\u0015þõü\u000bú\u0001".getBytes("ISO-8859-1"), 0, bArr, 0, 2195);
        X = bArr;
        Y = 59;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1114:0x0e47 A[PHI: r17
      0x0e47: PHI (r17v52 int) = 
      (r17v0 int)
      (r17v1 int)
      (r17v2 int)
      (r17v3 int)
      (r17v4 int)
      (r17v5 int)
      (r17v8 int)
      (r17v9 int)
      (r17v32 int)
      (r17v53 int)
     binds: [B:1112:0x0e41, B:1107:0x0e1d, B:1102:0x0df9, B:1097:0x0dd5, B:1092:0x0db1, B:1087:0x0d8d, B:1079:0x0d44, B:1074:0x0d21, B:969:0x09a3, B:814:0x04e6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1133:0x0e9d  */
    /* JADX WARN: Removed duplicated region for block: B:1145:0x0ee6  */
    /* JADX WARN: Removed duplicated region for block: B:1150:0x0ef5  */
    /* JADX WARN: Removed duplicated region for block: B:1157:0x0f24  */
    /* JADX WARN: Removed duplicated region for block: B:1162:0x0f2f  */
    /* JADX WARN: Removed duplicated region for block: B:1164:0x0f33  */
    /* JADX WARN: Removed duplicated region for block: B:1242:0x0f47 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:744:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:999:0x0afd A[PHI: r2 r17
      0x0afd: PHI (r2v220 int) = (r2v216 int), (r2v223 int) binds: [B:997:0x0af8, B:971:0x09b4] A[DONT_GENERATE, DONT_INLINE]
      0x0afd: PHI (r17v58 int) = (r17v57 int), (r17v59 int) binds: [B:997:0x0af8, B:971:0x09b4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(android.content.Context r26, android.hardware.camera2.params.StreamConfigurationMap r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 4180
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.af.a(android.content.Context, android.hardware.camera2.params.StreamConfigurationMap):void");
    }

    @Override // com.facetec.sdk.ai
    final void c() throws Throwable {
        int i;
        int i2;
        ds dsVar = new ds(this);
        byte[] bArr = X;
        Object[] objArr = new Object[1];
        Z((short) 1736, (short) 206, bArr[38], objArr);
        char c = 0;
        String str = (String) objArr[0];
        short s = (short) 1808;
        short s2 = bArr[44];
        Object[] objArr2 = new Object[1];
        Z(s, s2, (byte) s2, objArr2);
        try {
            Object[] objArr3 = {(String) objArr2[0]};
            char c2 = 1967;
            Object[] objArr4 = new Object[1];
            Z(s, bArr[393], bArr[1967], objArr4);
            Class<?> cls = Class.forName((String) objArr4[0]);
            Object[] objArr5 = new Object[1];
            Z((short) 1793, bArr[39], (byte) (-bArr[1963]), objArr5);
            String str2 = (String) objArr5[0];
            Object[] objArr6 = new Object[1];
            Z(s, bArr[393], bArr[1967], objArr6);
            Object[] objArr7 = (Object[]) cls.getMethod(str2, Class.forName((String) objArr6[0])).invoke(str, objArr3);
            int[] iArr = new int[objArr7.length];
            int i3 = 0;
            while (i3 < objArr7.length) {
                Object[] objArr8 = new Object[1];
                objArr8[c] = objArr7[i3];
                short s3 = (short) 1789;
                byte[] bArr2 = X;
                Object[] objArr9 = new Object[1];
                Z(s3, bArr2[400], bArr2[c2], objArr9);
                Class<?> cls2 = Class.forName((String) objArr9[c]);
                Object[] objArr10 = new Object[1];
                Z((short) 1773, bArr2[10], (byte) 74, objArr10);
                String str3 = (String) objArr10[c];
                Object[] objArr11 = new Object[1];
                Z(s, bArr2[393], bArr2[1967], objArr11);
                Object objInvoke = cls2.getMethod(str3, Class.forName((String) objArr11[0])).invoke(null, objArr8);
                c2 = 1967;
                Object[] objArr12 = new Object[1];
                Z(s3, bArr2[400], bArr2[1967], objArr12);
                Class<?> cls3 = Class.forName((String) objArr12[0]);
                Object[] objArr13 = new Object[1];
                Z((short) 1767, bArr2[13], (byte) (Y + 2), objArr13);
                iArr[i3] = ((Integer) cls3.getMethod((String) objArr13[0], null).invoke(objInvoke, null)).intValue();
                i3++;
                c = 0;
            }
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                switch (dsVar.d(iArr[i4])) {
                    case -31:
                        i4 = 58;
                        break;
                    case -30:
                        dsVar.d(32);
                        i4 = dsVar.d == 0 ? 6 : 20;
                        break;
                    case -29:
                        i4 = 53;
                        break;
                    case -28:
                        dsVar.d(32);
                        if (dsVar.d == 0) {
                            i4 = 42;
                        }
                        break;
                    case -27:
                        i4 = 14;
                        break;
                    case -26:
                        i4 = 52;
                        break;
                    case -25:
                        dsVar.d(24);
                        i4 = dsVar.d != 0 ? i5 : 51;
                        break;
                    case -24:
                        dsVar.c = 1;
                        dsVar.d(1);
                        dsVar.d(7);
                        U = dsVar.d;
                        break;
                    case -23:
                        i = V;
                        dsVar.c = i;
                        dsVar.d(3);
                        break;
                    case SpaySdk.ERROR_SERVER_NO_RESPONSE /* -22 */:
                        i4 = 24;
                        break;
                    case SpaySdk.ERROR_NO_NETWORK /* -21 */:
                        i4 = 41;
                        break;
                    case -20:
                        dsVar.d(5);
                        if (dsVar.d == 0) {
                            i4 = 40;
                        }
                        break;
                    case StandardIntegrityErrorCode.INTEGRITY_TOKEN_PROVIDER_INVALID /* -19 */:
                        dsVar.c = 1;
                        dsVar.d(1);
                        dsVar.d(7);
                        V = dsVar.d;
                        break;
                    case StandardIntegrityErrorCode.CLIENT_TRANSIENT_ERROR /* -18 */:
                        i = U;
                        dsVar.c = i;
                        dsVar.d(3);
                        break;
                    case -17:
                        break;
                    case -16:
                        return;
                    case -15:
                        i4 = 1;
                        break;
                    case -14:
                        i4 = 29;
                        break;
                    case IntegrityErrorCode.NONCE_IS_NOT_BASE64 /* -13 */:
                        i4 = 26;
                        break;
                    case -12:
                        dsVar.c = 2;
                        dsVar.d(1);
                        dsVar.d(2);
                        Object obj = dsVar.f;
                        dsVar.d(2);
                        try {
                            Object[] objArr14 = {(ee) dsVar.f};
                            Object objD = al.d(-1708259942);
                            if (objD == null) {
                                char c3 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                                int iMyTid = Process.myTid();
                                int windowTouchSlop = ViewConfiguration.getWindowTouchSlop();
                                byte b2 = (byte) ($$b - 4);
                                byte b3 = b2;
                                Object[] objArr15 = new Object[1];
                                aa(b2, b3, b3, objArr15);
                                objD = al.c(c3, 24 - (iMyTid >> 22), (windowTouchSlop >> 8) + 24, 1036091234, false, (String) objArr15[0], new Class[]{ee.class});
                            }
                            ((Method) objD).invoke(obj, objArr14);
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause == null) {
                                throw th;
                            }
                            throw cause;
                        }
                        break;
                    case -11:
                        dsVar.c = 1;
                        dsVar.d(1);
                        dsVar.d(2);
                        dsVar.h = ((af) dsVar.f).w;
                        dsVar.d(6);
                        break;
                    case -10:
                        i2 = 54;
                        i4 = i2;
                        break;
                    case -9:
                        i2 = 56;
                        i4 = i2;
                        break;
                    case -8:
                        dsVar.d(38);
                        if (dsVar.d == 0) {
                            i4 = 13;
                        }
                        break;
                    case -7:
                        dsVar.c = 1;
                        dsVar.d(1);
                        dsVar.d(2);
                        dsVar.h = ((af) dsVar.f).H;
                        dsVar.d(6);
                        break;
                    case -6:
                        dsVar.c = 2;
                        dsVar.d(1);
                        dsVar.d(2);
                        af afVar = (af) dsVar.f;
                        dsVar.d(7);
                        afVar.E = dsVar.d != 0;
                        break;
                    case -5:
                        i4 = 59;
                        break;
                    case -4:
                        i4 = 61;
                        break;
                    case -3:
                        dsVar.d(24);
                        if (dsVar.d == 0) {
                            i4 = 5;
                        }
                        break;
                    case -2:
                        dsVar.c = 1;
                        dsVar.d(1);
                        dsVar.d(2);
                        dsVar.c = ((af) dsVar.f).E ? 1 : 0;
                        dsVar.d(3);
                        break;
                    case -1:
                        i4 = 21;
                        break;
                    default:
                        break;
                }
            }
        } catch (Throwable th2) {
            Throwable cause2 = th2.getCause();
            if (cause2 == null) {
                throw th2;
            }
            throw cause2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0227 A[Catch: all -> 0x0368, TryCatch #6 {all -> 0x0368, blocks: (B:344:0x020a, B:377:0x02b3, B:356:0x0221, B:358:0x0227, B:359:0x0228, B:362:0x0231, B:363:0x0244, B:369:0x0269, B:370:0x027e, B:376:0x02a1, B:378:0x02b8, B:379:0x02cc, B:388:0x0320, B:380:0x02cf, B:381:0x02ef, B:385:0x030c, B:387:0x0318, B:389:0x0324, B:390:0x0336, B:397:0x0359, B:398:0x0367), top: B:479:0x0231 }] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0228 A[Catch: all -> 0x0368, TryCatch #6 {all -> 0x0368, blocks: (B:344:0x020a, B:377:0x02b3, B:356:0x0221, B:358:0x0227, B:359:0x0228, B:362:0x0231, B:363:0x0244, B:369:0x0269, B:370:0x027e, B:376:0x02a1, B:378:0x02b8, B:379:0x02cc, B:388:0x0320, B:380:0x02cf, B:381:0x02ef, B:385:0x030c, B:387:0x0318, B:389:0x0324, B:390:0x0336, B:397:0x0359, B:398:0x0367), top: B:479:0x0231 }] */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0480 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0486  */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v41 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(java.lang.Object r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.af.e(java.lang.Object):void");
    }
}
