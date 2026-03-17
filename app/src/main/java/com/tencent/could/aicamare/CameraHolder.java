package com.tencent.could.aicamare;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.tencent.could.aicamare.callback.CameraEventListener;
import com.tencent.could.aicamare.callback.CameraLoggerCallBack;
import com.tencent.could.aicamare.entity.CameraConfig;
import com.tencent.could.aicamare.util.CameraLogger;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class CameraHolder {
    public static final int EVENT_AUTO_FOCUS_CAMERA = 3;
    public static final int EVENT_CHANGE_CAMERA_PARAMETER = 8;
    public static final int EVENT_CHANGE_ZOOM = 4;
    public static final int EVENT_CLOSE_CAMERA = 2;
    public static final int EVENT_LIFE_CYCLE_START_PREVIEW = 6;
    public static final int EVENT_LIFE_CYCLE_STOP_PREVIEW = 7;
    public static final int EVENT_OPEN_CAMERA = 1;
    public static final int EVENT_START_PREVIEW = 5;
    public static final String PARAMETER_EXPOSURE_COMPENSATION = "camera_param_exposure";
    public static final String PARAMETER_WHITE_BALANCE = "camera_param_white_balance";
    public static final String PARAMETER_ZOOM_VALUE = "camera_param_zoom";
    public static final String TAG = "CameraHolder";
    public CameraEventListener eventListener;
    public volatile Handler handler;
    public HandlerThread handlerThread;
    public CameraLoggerCallBack loggerCallBack;
    public SurfaceHolder surfaceHolder;
    public SurfaceTexture surfaceTexture;
    public Matrix transformMatrix;
    public volatile boolean isUseSurfaceHolder = true;
    public float oldDist = 1.0f;
    public CameraConfig cameraConfig = new CameraConfig();
    public d cameraHolderImp = new d();

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    CameraHolder.this.doOpenCamera();
                    break;
                case 2:
                    CameraHolder.this.doCloseCamera();
                    break;
                case 3:
                    CameraHolder.this.doAutoFocus(message.arg1 == 1);
                    break;
                case 4:
                    CameraHolder.this.doChangeZoom(message.arg1 == 1);
                    break;
                case 5:
                    CameraHolder.this.doStartPreview();
                    break;
                case 6:
                    CameraHolder.this.doLifeResume();
                    break;
                case 7:
                    CameraHolder.this.doLifeOnPause();
                    break;
                case 8:
                    try {
                        CameraHolder.this.doEventChangeCameraParameter((Map) message.obj);
                    } catch (Exception e) {
                        StringBuilder sb = new StringBuilder("doEventChangeCameraParameter error ");
                        sb.append(e.getLocalizedMessage());
                        CameraLogger.b(CameraHolder.TAG, sb.toString(), CameraHolder.this.loggerCallBack);
                        return;
                    }
                    break;
            }
        }
    }

    private Matrix computePreviewMatrix(TextureView textureView, Point point, Point point2) {
        float f;
        float f2;
        float fMax;
        float f3;
        int i;
        int i2;
        Matrix matrix = new Matrix();
        textureView.getTransform(matrix);
        matrix.reset();
        if (point.equals(point2)) {
            return matrix;
        }
        if (getDisplayRotate() % 180 != 0) {
            f = (point2.x * 1.0f) / point.y;
            f2 = (point2.y * 1.0f) / point.x;
            fMax = Math.max(f, f2);
            float f4 = point.y;
            f3 = point.x * fMax;
            i = (int) ((point2.x - (f4 * fMax)) / 2.0f);
            i2 = point2.y;
        } else {
            f = (point2.x * 1.0f) / point.x;
            f2 = (point2.y * 1.0f) / point.y;
            fMax = Math.max(f, f2);
            float f5 = point.x;
            f3 = point.y * fMax;
            i = (int) ((point2.x - (f5 * fMax)) / 2.0f);
            i2 = point2.y;
        }
        matrix.preScale(1.0f / f, 1.0f / f2);
        matrix.postScale(fMax, fMax);
        matrix.postTranslate(i, (int) ((i2 - f3) / 2.0f));
        return matrix;
    }

    private void createHandlerThread() {
        HandlerThread handlerThread = new HandlerThread("camera-preview");
        this.handlerThread = handlerThread;
        handlerThread.start();
        this.handler = new a(this.handlerThread.getLooper());
    }

    private Matrix createTransformMatrix(TextureView textureView) {
        if (textureView == null) {
            CameraLogger.b(TAG, "createTransformMatrix textureView == null", this.loggerCallBack);
            return null;
        }
        Matrix matrix = this.transformMatrix;
        if (matrix != null) {
            return matrix;
        }
        Camera.Size cameraSize = getCameraSize();
        if (cameraSize != null) {
            Matrix matrixComputePreviewMatrix = computePreviewMatrix(textureView, new Point(cameraSize.width, cameraSize.height), new Point(textureView.getWidth(), textureView.getHeight()));
            this.transformMatrix = matrixComputePreviewMatrix;
            return matrixComputePreviewMatrix;
        }
        CameraLogger.b(TAG, "createTransformMatrix size == null", this.loggerCallBack);
        CameraEventListener cameraEventListener = this.eventListener;
        if (cameraEventListener != null) {
            cameraEventListener.onEventError(3, "createTransformMatrix size is null");
        }
        return null;
    }

    public void closeCamera() {
        if (this.cameraConfig.isMainThread()) {
            doCloseCamera();
            return;
        }
        if (this.handler == null) {
            CameraLogger.b(TAG, "close camera handler == null", this.loggerCallBack);
            doCloseCamera();
        } else {
            Message messageObtainMessage = this.handler.obtainMessage();
            messageObtainMessage.what = 2;
            this.handler.sendMessage(messageObtainMessage);
        }
    }

    public void doFocus(boolean z) {
        if (this.cameraConfig.isMainThread()) {
            doAutoFocus(z);
            return;
        }
        if (this.handler == null) {
            CameraLogger.b(TAG, "do focus handler == null", this.loggerCallBack);
            return;
        }
        Message messageObtainMessage = this.handler.obtainMessage();
        messageObtainMessage.what = 3;
        messageObtainMessage.arg1 = z ? 1 : 0;
        this.handler.sendMessage(messageObtainMessage);
    }

    public void onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 1) {
            doFocus(true);
            return;
        }
        int action = motionEvent.getAction() & 255;
        if (action != 2) {
            if (action == 5) {
                this.oldDist = com.tencent.could.aicamare.util.a.a(motionEvent);
                return;
            }
            return;
        }
        float fA = com.tencent.could.aicamare.util.a.a(motionEvent);
        float f = this.oldDist;
        if (fA > f) {
            zoomCamera(true);
        } else if (fA < f) {
            zoomCamera(false);
        }
        this.oldDist = fA;
    }

    public void openCamera(Context context) {
        this.cameraHolderImp.a(context);
        if (this.cameraConfig.isMainThread()) {
            doOpenCamera();
        } else {
            if (this.handler == null) {
                CameraLogger.b(TAG, "open camera handler == null", this.loggerCallBack);
                return;
            }
            Message messageObtainMessage = this.handler.obtainMessage();
            messageObtainMessage.what = 1;
            this.handler.sendMessage(messageObtainMessage);
        }
    }

    public void release() {
        doCloseCamera();
        stopCurrentThread();
        cleanAllListener();
        if (this.surfaceTexture != null) {
            this.surfaceTexture = null;
        }
        if (this.surfaceHolder != null) {
            this.surfaceHolder = null;
        }
        if (this.transformMatrix != null) {
            this.transformMatrix = null;
        }
    }

    public void setEventChangeCameraParameter(Map<String, Object> map) {
        if (this.cameraConfig.isMainThread()) {
            doEventChangeCameraParameter(map);
            return;
        }
        if (this.handler == null) {
            CameraLogger.b(TAG, "set camera parameter handler == null", this.loggerCallBack);
            return;
        }
        Message messageObtainMessage = this.handler.obtainMessage();
        messageObtainMessage.what = 8;
        messageObtainMessage.obj = map;
        this.handler.sendMessage(messageObtainMessage);
    }

    public void setLoggerCallBack(CameraLoggerCallBack cameraLoggerCallBack, CameraLogger.LOG_LEVEL log_level) {
        CameraLogger.a = log_level;
        this.loggerCallBack = cameraLoggerCallBack;
        d dVar = this.cameraHolderImp;
        if (dVar != null) {
            dVar.c = cameraLoggerCallBack;
        }
    }

    public void startPreviewByResume() {
        if (this.cameraConfig.isMainThread()) {
            doLifeResume();
        } else {
            if (this.handler == null) {
                CameraLogger.b(TAG, "do focus handler == null", this.loggerCallBack);
                return;
            }
            Message messageObtainMessage = this.handler.obtainMessage();
            messageObtainMessage.what = 6;
            this.handler.sendMessage(messageObtainMessage);
        }
    }

    public void startPreviewWithTexture(TextureView textureView, SurfaceTexture surfaceTexture) {
        if (textureView != null) {
            createTransformMatrix(textureView);
            Matrix matrix = this.transformMatrix;
            if (matrix != null) {
                textureView.setTransform(matrix);
            } else {
                CameraLogger.b(TAG, "transformMatrix do not create is null", this.loggerCallBack);
            }
        }
        this.isUseSurfaceHolder = false;
        this.surfaceTexture = surfaceTexture;
        if (this.cameraConfig.isMainThread()) {
            doStartPreview();
        } else {
            if (this.handler == null) {
                CameraLogger.b(TAG, "start camera preview handler == null", this.loggerCallBack);
                return;
            }
            Message messageObtainMessage = this.handler.obtainMessage();
            messageObtainMessage.what = 5;
            this.handler.sendMessage(messageObtainMessage);
        }
    }

    public void stopPreviewByOnPause() {
        if (this.cameraConfig.isMainThread()) {
            doLifeOnPause();
        } else {
            if (this.handler == null) {
                CameraLogger.b(TAG, "do focus handler == null", this.loggerCallBack);
                return;
            }
            Message messageObtainMessage = this.handler.obtainMessage();
            messageObtainMessage.what = 7;
            this.handler.sendMessage(messageObtainMessage);
        }
    }

    public void zoomCamera(boolean z) {
        if (this.cameraConfig.isMainThread()) {
            doChangeZoom(z);
            return;
        }
        if (this.handler == null) {
            CameraLogger.b(TAG, "zoom camera handler == null", this.loggerCallBack);
            return;
        }
        Message messageObtainMessage = this.handler.obtainMessage();
        messageObtainMessage.what = 4;
        messageObtainMessage.arg1 = z ? 1 : 0;
        this.handler.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doAutoFocus(boolean z) {
        d dVar = this.cameraHolderImp;
        if (dVar != null) {
            if (dVar.e) {
                dVar.a(4, "isFocusing!");
                return;
            }
            Camera camera = dVar.a.a;
            if (camera == null) {
                dVar.a(4, "current camera is null!");
                return;
            }
            try {
                Camera.Parameters parameters = camera.getParameters();
                if (parameters == null) {
                    dVar.a(4, "current camera  parameters is null!");
                    return;
                }
                dVar.e = true;
                if (TtmlNode.TEXT_EMPHASIS_AUTO.equals(parameters.getFocusMode()) && !z) {
                    dVar.e = false;
                    dVar.a(4, "there is no need change auto mode");
                    return;
                }
                if (parameters.getSupportedFocusModes().contains("continuous-video")) {
                    parameters.setFocusMode("continuous-video");
                    camera.setParameters(parameters);
                }
                String focusMode = parameters.getFocusMode();
                if ("continuous-video".equals(focusMode)) {
                    dVar.e = false;
                    dVar.a(4, "there is no need change auto mode");
                } else {
                    if (!TtmlNode.TEXT_EMPHASIS_AUTO.equals(focusMode)) {
                        parameters.setFocusMode(TtmlNode.TEXT_EMPHASIS_AUTO);
                        camera.setParameters(parameters);
                    }
                    camera.autoFocus(new com.tencent.could.aicamare.a(dVar));
                }
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder("there is some error with set auto mode + e: ");
                sb.append(e.getLocalizedMessage());
                dVar.b(sb.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doChangeZoom(boolean z) {
        d dVar = this.cameraHolderImp;
        if (dVar != null) {
            Camera camera = dVar.a.a;
            if (camera == null) {
                dVar.a(4, "current camera is null");
                return;
            }
            try {
                Camera.Parameters parameters = camera.getParameters();
                if (!parameters.isZoomSupported()) {
                    CameraLogger.a("CameraHolderImp", "this camera do not support", dVar.c);
                    return;
                }
                int maxZoom = parameters.getMaxZoom();
                int zoom = parameters.getZoom();
                if (z && zoom < maxZoom) {
                    zoom++;
                } else if (zoom > 0) {
                    zoom--;
                }
                parameters.setZoom(zoom);
                camera.setParameters(parameters);
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder("doChangeZoom error: ");
                sb.append(e.getLocalizedMessage());
                dVar.b(sb.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doCloseCamera() {
        d dVar = this.cameraHolderImp;
        if (dVar != null) {
            CameraLogger.a("CameraHolderImp", "do close camera", dVar.c);
            Camera camera = dVar.a.a;
            if (camera == null) {
                CameraLogger.b("CameraHolderImp", "do close camera is null!", dVar.c);
                return;
            }
            synchronized (d.class) {
                try {
                    com.tencent.could.aicamare.entity.a aVar = dVar.a;
                    aVar.a = null;
                    aVar.d = null;
                    aVar.b = 0;
                    aVar.c = 0;
                    aVar.e = 0;
                    camera.cancelAutoFocus();
                    camera.stopPreview();
                    camera.setOneShotPreviewCallback(null);
                    camera.setPreviewCallback(null);
                    camera.release();
                    CameraLogger.a("CameraHolderImp", "close camera success！", dVar.c);
                } catch (Exception e) {
                    StringBuilder sb = new StringBuilder("some error happen in close e: ");
                    sb.append(e.getMessage());
                    String string = sb.toString();
                    dVar.b(string);
                    dVar.a(2, string);
                }
                if (dVar.b != null) {
                    dVar.b.onCameraClosed();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doLifeOnPause() {
        com.tencent.could.aicamare.entity.a aVar;
        Camera camera;
        d dVar = this.cameraHolderImp;
        if (dVar == null || (aVar = dVar.a) == null || (camera = aVar.a) == null) {
            return;
        }
        try {
            camera.stopPreview();
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("doLifeResume error: e ");
            sb.append(e.getLocalizedMessage());
            CameraLogger.b(TAG, sb.toString(), this.loggerCallBack);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doLifeResume() {
        com.tencent.could.aicamare.entity.a aVar;
        Camera camera;
        d dVar = this.cameraHolderImp;
        if (dVar == null || (aVar = dVar.a) == null || (camera = aVar.a) == null) {
            return;
        }
        try {
            this.cameraHolderImp.a(camera);
            camera.startPreview();
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("doLifeResume error: e ");
            sb.append(e.getLocalizedMessage());
            CameraLogger.b(TAG, sb.toString(), this.loggerCallBack);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:108:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x038e A[Catch: Exception -> 0x045a, TRY_ENTER, TryCatch #3 {Exception -> 0x045a, blocks: (B:144:0x0307, B:158:0x034f, B:160:0x0355, B:162:0x0364, B:164:0x036c, B:169:0x0377, B:175:0x038e, B:176:0x03ab, B:147:0x032c, B:148:0x0330, B:150:0x0336, B:152:0x0341), top: B:209:0x0307 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03d9 A[Catch: Exception -> 0x03e0, TRY_LEAVE, TryCatch #0 {Exception -> 0x03e0, blocks: (B:177:0x03cd, B:179:0x03d9), top: B:203:0x03cd }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:240:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void doOpenCamera() {
        /*
            Method dump skipped, instruction units count: 1177
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.aicamare.CameraHolder.doOpenCamera():void");
    }

    public void doEventChangeCameraParameter(Map<String, Object> map) {
        d dVar = this.cameraHolderImp;
        if (dVar != null) {
            Camera camera = dVar.a.a;
            if (camera == null || map == null) {
                CameraLogger.b("CameraHolderImp", "setEventChangeCameraParameter, currentCamera is null or parameter is null", dVar.c);
                return;
            }
            try {
                Camera.Parameters parameters = camera.getParameters();
                if (map.containsKey(PARAMETER_EXPOSURE_COMPENSATION)) {
                    parameters.setExposureCompensation(((Integer) map.get(PARAMETER_EXPOSURE_COMPENSATION)).intValue());
                }
                if (map.containsKey(PARAMETER_ZOOM_VALUE)) {
                    parameters.setZoom(((Integer) map.get(PARAMETER_ZOOM_VALUE)).intValue());
                }
                if (map.containsKey(PARAMETER_WHITE_BALANCE)) {
                    parameters.setWhiteBalance((String) map.get(PARAMETER_WHITE_BALANCE));
                }
                camera.setParameters(parameters);
            } catch (RuntimeException e) {
                StringBuilder sb = new StringBuilder("changeCameraExposureInfo:");
                sb.append(e.getLocalizedMessage());
                dVar.b(sb.toString());
            }
        }
    }

    public int getCameraId() {
        d dVar = this.cameraHolderImp;
        if (dVar != null) {
            return dVar.a.b;
        }
        return 0;
    }

    public Camera.Size getCameraSize() {
        d dVar = this.cameraHolderImp;
        if (dVar != null) {
            return dVar.a.d;
        }
        return null;
    }

    public Camera getCurrentCamera() {
        d dVar = this.cameraHolderImp;
        if (dVar != null) {
            return dVar.a.a;
        }
        return null;
    }

    public com.tencent.could.aicamare.entity.a getCurrentCameraInfo() {
        d dVar = this.cameraHolderImp;
        if (dVar != null) {
            return dVar.a;
        }
        return null;
    }

    public int getCurrentRotate() {
        d dVar = this.cameraHolderImp;
        if (dVar != null) {
            return dVar.a.c;
        }
        return 0;
    }

    public int getDisplayRotate() {
        d dVar = this.cameraHolderImp;
        if (dVar != null) {
            return dVar.a.e;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doStartPreview() {
        d dVar = this.cameraHolderImp;
        if (dVar != null) {
            boolean z = this.isUseSurfaceHolder;
            SurfaceHolder surfaceHolder = this.surfaceHolder;
            SurfaceTexture surfaceTexture = this.surfaceTexture;
            CameraLogger.a("CameraHolderImp", "start camera preview", dVar.c);
            Camera camera = dVar.a.a;
            if (camera == null) {
                CameraLogger.b("CameraHolderImp", "start preview with currentCamera is null!", dVar.c);
                dVar.a(6, "current camera is null!");
                return;
            }
            if (!dVar.a(camera)) {
                dVar.a(6, "add camera preview fail!");
                return;
            }
            if (z && surfaceHolder != null) {
                try {
                    camera.setPreviewDisplay(surfaceHolder);
                } catch (IOException | RuntimeException e) {
                    StringBuilder sb = new StringBuilder("set preview display error : ");
                    sb.append(e.getMessage());
                    dVar.a(6, sb.toString());
                    return;
                }
            }
            if (!z && surfaceTexture != null) {
                camera.setPreviewTexture(surfaceTexture);
            }
            camera.startPreview();
            CameraLogger.a("CameraHolderImp", "start camera preview success", dVar.c);
            CameraEventListener cameraEventListener = dVar.b;
            if (cameraEventListener != null) {
                cameraEventListener.onPreviewSucceed();
            } else {
                CameraLogger.b("CameraHolderImp", "start preview fail eventListener is null", dVar.c);
            }
        }
    }

    public void initCameraHolder(Context context, CameraConfig cameraConfig) {
        if (cameraConfig != null) {
            this.cameraConfig = cameraConfig;
        }
        this.cameraHolderImp.a(context);
        this.cameraHolderImp.d = cameraConfig;
        if (cameraConfig.isMainThread()) {
            return;
        }
        createHandlerThread();
    }

    public void setEventListener(CameraEventListener cameraEventListener) {
        this.eventListener = cameraEventListener;
        d dVar = this.cameraHolderImp;
        if (dVar != null) {
            dVar.b = cameraEventListener;
        }
    }

    public void startPreview(SurfaceHolder surfaceHolder) {
        this.surfaceHolder = surfaceHolder;
        this.isUseSurfaceHolder = true;
        if (this.cameraConfig.isMainThread()) {
            doStartPreview();
        } else {
            if (this.handler == null) {
                CameraLogger.b(TAG, "start camera preview handler == null", this.loggerCallBack);
                return;
            }
            Message messageObtainMessage = this.handler.obtainMessage();
            messageObtainMessage.what = 5;
            this.handler.sendMessage(messageObtainMessage);
        }
    }

    private void stopCurrentThread() {
        if (this.handler == null) {
            return;
        }
        CameraLogger.a(TAG, "clean handler and thread", this.loggerCallBack);
        this.handler.removeMessages(1);
        this.handler.removeMessages(2);
        this.handler.removeMessages(3);
        this.handler.removeMessages(4);
        this.handler.removeMessages(5);
        this.handler.removeMessages(7);
        this.handler.removeMessages(6);
        this.handler = null;
        HandlerThread handlerThread = this.handlerThread;
        if (handlerThread == null || !handlerThread.isAlive()) {
            return;
        }
        this.handlerThread.quitSafely();
    }

    public void setLoggerCallBack(CameraLoggerCallBack cameraLoggerCallBack) {
        setLoggerCallBack(cameraLoggerCallBack, CameraLogger.LOG_LEVEL.LEVEL_VERBOSE);
    }

    private void cleanAllListener() {
        if (this.loggerCallBack != null) {
            this.loggerCallBack = null;
        }
        if (this.eventListener != null) {
            this.eventListener = null;
        }
        d dVar = this.cameraHolderImp;
        if (dVar != null) {
            if (dVar.b != null) {
                dVar.b = null;
            }
            if (dVar.c != null) {
                dVar.c = null;
            }
        }
    }
}
