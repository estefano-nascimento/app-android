package com.journeyapps.barcodescanner.camera;

import android.content.Context;
import android.hardware.Camera;
import android.os.Handler;
import android.view.SurfaceHolder;
import com.google.zxing.client.android.AmbientLightManager;
import com.google.zxing.client.android.R;
import com.google.zxing.client.android.camera.open.OpenCameraInterface;
import com.journeyapps.barcodescanner.Size;
import com.journeyapps.barcodescanner.Util;

/* JADX INFO: loaded from: classes10.dex */
public class CameraInstance {
    private static final String ArtificialStackFrames = "CameraInstance";
    public CameraThread ColorUtilsCompanion;
    public CameraManager IsEnabledMessageCompanion;
    public DisplayConfiguration WakelockPlusApi;
    public CameraSurface WakelockPlusApiCodec;
    public Handler WakelockPlusApiCompanion;
    public Handler WakelockPlusApiCompanioncodec2;
    public boolean ToggleMessage = false;
    public boolean ColorUtils = true;
    public CameraSettings FlutterError = new CameraSettings();
    private Runnable WakelockPlusApiCompanionExternalSyntheticLambda1 = new Runnable() { // from class: com.journeyapps.barcodescanner.camera.CameraInstance.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                String unused = CameraInstance.ArtificialStackFrames;
                CameraManager cameraManager = CameraInstance.this.IsEnabledMessageCompanion;
                Camera cameraOpen = OpenCameraInterface.open(cameraManager.WakelockPlusApiCompanionExternalSyntheticLambda0.Messages_gKt);
                cameraManager.IsEnabledMessageCompanion = cameraOpen;
                if (cameraOpen == null) {
                    throw new RuntimeException("Failed to open camera");
                }
                int cameraId = OpenCameraInterface.getCameraId(cameraManager.WakelockPlusApiCompanionExternalSyntheticLambda0.Messages_gKt);
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                cameraManager.ColorUtilsCompanion = cameraInfo;
                Camera.getCameraInfo(cameraId, cameraInfo);
            } catch (Exception e) {
                CameraInstance.FlutterError(CameraInstance.this, e);
                String unused2 = CameraInstance.ArtificialStackFrames;
            }
        }
    };
    public Runnable ToggleMessageCompanion = new Runnable() { // from class: com.journeyapps.barcodescanner.camera.CameraInstance.2
        /* JADX WARN: Removed duplicated region for block: B:19:0x002e A[Catch: Exception -> 0x004a, TryCatch #1 {Exception -> 0x004a, blocks: (B:5:0x000f, B:17:0x0028, B:19:0x002e, B:21:0x0043, B:20:0x003a), top: B:42:0x000f }] */
        /* JADX WARN: Removed duplicated region for block: B:20:0x003a A[Catch: Exception -> 0x004a, TryCatch #1 {Exception -> 0x004a, blocks: (B:5:0x000f, B:17:0x0028, B:19:0x002e, B:21:0x0043, B:20:0x003a), top: B:42:0x000f }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r5 = this;
                com.journeyapps.barcodescanner.camera.CameraInstance.ColorUtilsCompanion()     // Catch: java.lang.Exception -> L99
                com.journeyapps.barcodescanner.camera.CameraInstance r0 = com.journeyapps.barcodescanner.camera.CameraInstance.this     // Catch: java.lang.Exception -> L99
                com.journeyapps.barcodescanner.camera.CameraManager r0 = com.journeyapps.barcodescanner.camera.CameraInstance.IsEnabledMessageCompanion(r0)     // Catch: java.lang.Exception -> L99
                android.hardware.Camera r1 = r0.IsEnabledMessageCompanion     // Catch: java.lang.Exception -> L99
                if (r1 == 0) goto L91
                r1 = 1
                r2 = 0
                com.journeyapps.barcodescanner.camera.DisplayConfiguration r3 = r0.ToggleMessageCompanion     // Catch: java.lang.Exception -> L4a
                int r3 = r3.FlutterError     // Catch: java.lang.Exception -> L4a
                if (r3 == 0) goto L27
                if (r3 == r1) goto L24
                r4 = 2
                if (r3 == r4) goto L21
                r4 = 3
                if (r3 == r4) goto L1e
                goto L27
            L1e:
                r3 = 270(0x10e, float:3.78E-43)
                goto L28
            L21:
                r3 = 180(0xb4, float:2.52E-43)
                goto L28
            L24:
                r3 = 90
                goto L28
            L27:
                r3 = r2
            L28:
                android.hardware.Camera$CameraInfo r4 = r0.ColorUtilsCompanion     // Catch: java.lang.Exception -> L4a
                int r4 = r4.facing     // Catch: java.lang.Exception -> L4a
                if (r4 != r1) goto L3a
                android.hardware.Camera$CameraInfo r4 = r0.ColorUtilsCompanion     // Catch: java.lang.Exception -> L4a
                int r4 = r4.orientation     // Catch: java.lang.Exception -> L4a
                int r4 = r4 + r3
                int r4 = r4 % 360
                int r3 = 360 - r4
                int r3 = r3 % 360
                goto L43
            L3a:
                android.hardware.Camera$CameraInfo r4 = r0.ColorUtilsCompanion     // Catch: java.lang.Exception -> L4a
                int r4 = r4.orientation     // Catch: java.lang.Exception -> L4a
                int r4 = r4 - r3
                int r4 = r4 + 360
                int r3 = r4 % 360
            L43:
                r0.ArtificialStackFrames = r3     // Catch: java.lang.Exception -> L4a
                android.hardware.Camera r4 = r0.IsEnabledMessageCompanion     // Catch: java.lang.Exception -> L4a
                r4.setDisplayOrientation(r3)     // Catch: java.lang.Exception -> L4a
            L4a:
                r0.ColorUtils(r2)     // Catch: java.lang.Exception -> L4e
                goto L51
            L4e:
                r0.ColorUtils(r1)     // Catch: java.lang.Exception -> L51
            L51:
                android.hardware.Camera r1 = r0.IsEnabledMessageCompanion     // Catch: java.lang.Exception -> L99
                android.hardware.Camera$Parameters r1 = r1.getParameters()     // Catch: java.lang.Exception -> L99
                android.hardware.Camera$Size r1 = r1.getPreviewSize()     // Catch: java.lang.Exception -> L99
                if (r1 != 0) goto L62
                com.journeyapps.barcodescanner.Size r1 = r0.Messages_gKt     // Catch: java.lang.Exception -> L99
                r0.WakelockPlusApi = r1     // Catch: java.lang.Exception -> L99
                goto L6d
            L62:
                com.journeyapps.barcodescanner.Size r2 = new com.journeyapps.barcodescanner.Size     // Catch: java.lang.Exception -> L99
                int r3 = r1.width     // Catch: java.lang.Exception -> L99
                int r1 = r1.height     // Catch: java.lang.Exception -> L99
                r2.<init>(r3, r1)     // Catch: java.lang.Exception -> L99
                r0.WakelockPlusApi = r2     // Catch: java.lang.Exception -> L99
            L6d:
                com.journeyapps.barcodescanner.camera.CameraManager$CameraPreviewCallback r1 = r0.FlutterError     // Catch: java.lang.Exception -> L99
                com.journeyapps.barcodescanner.Size r0 = r0.WakelockPlusApi     // Catch: java.lang.Exception -> L99
                r1.IsEnabledMessage = r0     // Catch: java.lang.Exception -> L99
                com.journeyapps.barcodescanner.camera.CameraInstance r0 = com.journeyapps.barcodescanner.camera.CameraInstance.this     // Catch: java.lang.Exception -> L99
                android.os.Handler r0 = com.journeyapps.barcodescanner.camera.CameraInstance.ColorUtils(r0)     // Catch: java.lang.Exception -> L99
                if (r0 == 0) goto La2
                com.journeyapps.barcodescanner.camera.CameraInstance r0 = com.journeyapps.barcodescanner.camera.CameraInstance.this     // Catch: java.lang.Exception -> L99
                android.os.Handler r0 = com.journeyapps.barcodescanner.camera.CameraInstance.ColorUtils(r0)     // Catch: java.lang.Exception -> L99
                int r1 = com.google.zxing.client.android.R.id.zxing_prewiew_size_ready     // Catch: java.lang.Exception -> L99
                com.journeyapps.barcodescanner.camera.CameraInstance r2 = com.journeyapps.barcodescanner.camera.CameraInstance.this     // Catch: java.lang.Exception -> L99
                com.journeyapps.barcodescanner.Size r2 = com.journeyapps.barcodescanner.camera.CameraInstance.IsEnabledMessage(r2)     // Catch: java.lang.Exception -> L99
                android.os.Message r0 = r0.obtainMessage(r1, r2)     // Catch: java.lang.Exception -> L99
                r0.sendToTarget()     // Catch: java.lang.Exception -> L99
                return
            L91:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Exception -> L99
                java.lang.String r1 = "Camera not open"
                r0.<init>(r1)     // Catch: java.lang.Exception -> L99
                throw r0     // Catch: java.lang.Exception -> L99
            L99:
                r0 = move-exception
                com.journeyapps.barcodescanner.camera.CameraInstance r1 = com.journeyapps.barcodescanner.camera.CameraInstance.this
                com.journeyapps.barcodescanner.camera.CameraInstance.FlutterError(r1, r0)
                com.journeyapps.barcodescanner.camera.CameraInstance.ColorUtilsCompanion()
            La2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.camera.CameraInstance.AnonymousClass2.run():void");
        }
    };
    public Runnable Messages_gKt = new Runnable() { // from class: com.journeyapps.barcodescanner.camera.CameraInstance.3
        @Override // java.lang.Runnable
        public void run() {
            try {
                String unused = CameraInstance.ArtificialStackFrames;
                CameraManager cameraManager = CameraInstance.this.IsEnabledMessageCompanion;
                CameraSurface cameraSurface = CameraInstance.this.WakelockPlusApiCodec;
                Camera camera = cameraManager.IsEnabledMessageCompanion;
                SurfaceHolder surfaceHolder = cameraSurface.FlutterError;
                if (surfaceHolder != null) {
                    camera.setPreviewDisplay(surfaceHolder);
                } else {
                    camera.setPreviewTexture(cameraSurface.ColorUtils);
                }
                CameraManager cameraManager2 = CameraInstance.this.IsEnabledMessageCompanion;
                Camera camera2 = cameraManager2.IsEnabledMessageCompanion;
                if (camera2 == null || cameraManager2.WakelockPlusApiCompanion) {
                    return;
                }
                camera2.startPreview();
                cameraManager2.WakelockPlusApiCompanion = true;
                cameraManager2.IsEnabledMessage = new AutoFocusManager(cameraManager2.IsEnabledMessageCompanion, cameraManager2.WakelockPlusApiCompanionExternalSyntheticLambda0);
                AmbientLightManager ambientLightManager = new AmbientLightManager(cameraManager2.ToggleMessage, cameraManager2, cameraManager2.WakelockPlusApiCompanionExternalSyntheticLambda0);
                cameraManager2.ColorUtils = ambientLightManager;
                ambientLightManager.start();
            } catch (Exception e) {
                CameraInstance.FlutterError(CameraInstance.this, e);
                String unused2 = CameraInstance.ArtificialStackFrames;
            }
        }
    };
    public Runnable IsEnabledMessage = new Runnable() { // from class: com.journeyapps.barcodescanner.camera.CameraInstance.4
        @Override // java.lang.Runnable
        public void run() {
            try {
                String unused = CameraInstance.ArtificialStackFrames;
                CameraManager cameraManager = CameraInstance.this.IsEnabledMessageCompanion;
                AutoFocusManager autoFocusManager = cameraManager.IsEnabledMessage;
                if (autoFocusManager != null) {
                    autoFocusManager.IsEnabledMessageCompanion();
                    cameraManager.IsEnabledMessage = null;
                }
                AmbientLightManager ambientLightManager = cameraManager.ColorUtils;
                if (ambientLightManager != null) {
                    ambientLightManager.stop();
                    cameraManager.ColorUtils = null;
                }
                Camera camera = cameraManager.IsEnabledMessageCompanion;
                if (camera != null && cameraManager.WakelockPlusApiCompanion) {
                    camera.stopPreview();
                    cameraManager.FlutterError.IsEnabledMessageCompanion = null;
                    cameraManager.WakelockPlusApiCompanion = false;
                }
                CameraManager cameraManager2 = CameraInstance.this.IsEnabledMessageCompanion;
                Camera camera2 = cameraManager2.IsEnabledMessageCompanion;
                if (camera2 != null) {
                    camera2.release();
                    cameraManager2.IsEnabledMessageCompanion = null;
                }
            } catch (Exception unused2) {
                String unused3 = CameraInstance.ArtificialStackFrames;
            }
            CameraInstance.ColorUtilsCompanion(CameraInstance.this);
            CameraInstance.this.WakelockPlusApiCompanioncodec2.sendEmptyMessage(R.id.zxing_camera_closed);
            CameraThread cameraThread = CameraInstance.this.ColorUtilsCompanion;
            synchronized (cameraThread.ColorUtils) {
                int i = cameraThread.IsEnabledMessage - 1;
                cameraThread.IsEnabledMessage = i;
                if (i == 0) {
                    synchronized (cameraThread.ColorUtils) {
                        cameraThread.IsEnabledMessageCompanion.quit();
                        cameraThread.IsEnabledMessageCompanion = null;
                        cameraThread.FlutterError = null;
                    }
                }
            }
        }
    };

    static /* synthetic */ boolean ColorUtilsCompanion(CameraInstance cameraInstance) {
        cameraInstance.ColorUtils = true;
        return true;
    }

    static /* synthetic */ void FlutterError(CameraInstance cameraInstance, Exception exc) {
        Handler handler = cameraInstance.WakelockPlusApiCompanioncodec2;
        if (handler != null) {
            handler.obtainMessage(R.id.zxing_camera_error, exc).sendToTarget();
        }
    }

    static /* synthetic */ Size IsEnabledMessage(CameraInstance cameraInstance) {
        CameraManager cameraManager = cameraInstance.IsEnabledMessageCompanion;
        if (cameraManager.WakelockPlusApi == null) {
            return null;
        }
        if (!cameraManager.IsEnabledMessageCompanion()) {
            return cameraManager.WakelockPlusApi;
        }
        Size size = cameraManager.WakelockPlusApi;
        return new Size(size.IsEnabledMessage, size.ColorUtilsCompanion);
    }

    public CameraInstance(Context context) {
        Util.IsEnabledMessage();
        this.ColorUtilsCompanion = CameraThread.ColorUtils();
        CameraManager cameraManager = new CameraManager(context);
        this.IsEnabledMessageCompanion = cameraManager;
        cameraManager.WakelockPlusApiCompanionExternalSyntheticLambda0 = this.FlutterError;
        this.WakelockPlusApiCompanion = new Handler();
    }

    public final void IsEnabledMessageCompanion() {
        Util.IsEnabledMessage();
        this.ToggleMessage = true;
        this.ColorUtils = false;
        CameraThread cameraThread = this.ColorUtilsCompanion;
        Runnable runnable = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        synchronized (cameraThread.ColorUtils) {
            cameraThread.IsEnabledMessage++;
            synchronized (cameraThread.ColorUtils) {
                cameraThread.IsEnabledMessage();
                cameraThread.FlutterError.post(runnable);
            }
        }
    }

    public final void ColorUtils(final boolean z) {
        Util.IsEnabledMessage();
        if (this.ToggleMessage) {
            CameraThread cameraThread = this.ColorUtilsCompanion;
            Runnable runnable = new Runnable() { // from class: com.journeyapps.barcodescanner.camera.CameraInstance$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    CameraInstance cameraInstance = this.IsEnabledMessageCompanion;
                    cameraInstance.IsEnabledMessageCompanion.FlutterError(z);
                }
            };
            synchronized (cameraThread.ColorUtils) {
                cameraThread.IsEnabledMessage();
                cameraThread.FlutterError.post(runnable);
            }
        }
    }
}
