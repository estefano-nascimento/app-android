package androidx.media3.exoplayer.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.EGLSurfaceTexture;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes6.dex */
public final class PlaceholderSurface extends Surface {
    private static final String TAG = "PlaceholderSurface";
    private static int secureMode;
    private static boolean secureModeInitialized;
    public final boolean secure;
    private final PlaceholderSurfaceThread thread;
    private boolean threadReleased;

    public static PlaceholderSurface IsEnabledMessageCompanion(Context context, boolean z) {
        Assertions.FlutterError(!z || IsEnabledMessageCompanion(context));
        return new PlaceholderSurfaceThread().IsEnabledMessage(z ? secureMode : 0);
    }

    private PlaceholderSurface(PlaceholderSurfaceThread placeholderSurfaceThread, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.thread = placeholderSurfaceThread;
        this.secure = z;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.thread) {
            if (!this.threadReleased) {
                PlaceholderSurfaceThread placeholderSurfaceThread = this.thread;
                Assertions.FlutterError(placeholderSurfaceThread.ColorUtilsCompanion);
                placeholderSurfaceThread.ColorUtilsCompanion.sendEmptyMessage(2);
                this.threadReleased = true;
            }
        }
    }

    static class PlaceholderSurfaceThread extends HandlerThread implements Handler.Callback {
        private PlaceholderSurface ColorUtils;
        Handler ColorUtilsCompanion;
        private RuntimeException FlutterError;
        private Error IsEnabledMessage;
        private EGLSurfaceTexture IsEnabledMessageCompanion;

        public PlaceholderSurfaceThread() {
            super("ExoPlayer:PlaceholderSurface");
        }

        public final PlaceholderSurface IsEnabledMessage(int i) {
            boolean z;
            start();
            this.ColorUtilsCompanion = new Handler(getLooper(), this);
            this.IsEnabledMessageCompanion = new EGLSurfaceTexture(this.ColorUtilsCompanion);
            synchronized (this) {
                z = false;
                this.ColorUtilsCompanion.obtainMessage(1, i, 0).sendToTarget();
                while (this.ColorUtils == null && this.FlutterError == null && this.IsEnabledMessage == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.FlutterError;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.IsEnabledMessage;
            if (error != null) {
                throw error;
            }
            return (PlaceholderSurface) Assertions.FlutterError(this.ColorUtils);
        }

        /* JADX WARN: Finally extract failed */
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            EGLSurface eGLSurfaceEglCreatePbufferSurface;
            int i = message.what;
            try {
                if (i == 1) {
                    try {
                        try {
                            try {
                                int i2 = message.arg1;
                                Assertions.FlutterError(this.IsEnabledMessageCompanion);
                                EGLSurfaceTexture eGLSurfaceTexture = this.IsEnabledMessageCompanion;
                                EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
                                GlUtil.FlutterError(eGLDisplayEglGetDisplay != null, "eglGetDisplay failed");
                                int[] iArr = new int[2];
                                GlUtil.FlutterError(EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1), "eglInitialize failed");
                                eGLSurfaceTexture.IsEnabledMessage = eGLDisplayEglGetDisplay;
                                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                                int[] iArr2 = new int[1];
                                boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, EGLSurfaceTexture.FlutterError, 0, eGLConfigArr, 0, 1, iArr2, 0);
                                GlUtil.FlutterError(zEglChooseConfig && iArr2[0] > 0 && eGLConfigArr[0] != null, Util.IsEnabledMessage("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr2[0]), eGLConfigArr[0]));
                                EGLConfig eGLConfig = eGLConfigArr[0];
                                EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLSurfaceTexture.IsEnabledMessage, eGLConfig, EGL14.EGL_NO_CONTEXT, i2 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
                                GlUtil.FlutterError(eGLContextEglCreateContext != null, "eglCreateContext failed");
                                eGLSurfaceTexture.ColorUtilsCompanion = eGLContextEglCreateContext;
                                EGLDisplay eGLDisplay = eGLSurfaceTexture.IsEnabledMessage;
                                if (i2 == 1) {
                                    eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
                                } else {
                                    eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i2 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
                                    GlUtil.FlutterError(eGLSurfaceEglCreatePbufferSurface != null, "eglCreatePbufferSurface failed");
                                }
                                GlUtil.FlutterError(EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext), "eglMakeCurrent failed");
                                eGLSurfaceTexture.IsEnabledMessageCompanion = eGLSurfaceEglCreatePbufferSurface;
                                GLES20.glGenTextures(1, eGLSurfaceTexture.ToggleMessageCompanion, 0);
                                GlUtil.ColorUtilsCompanion();
                                SurfaceTexture surfaceTexture = new SurfaceTexture(eGLSurfaceTexture.ToggleMessageCompanion[0]);
                                eGLSurfaceTexture.ToggleMessage = surfaceTexture;
                                surfaceTexture.setOnFrameAvailableListener(eGLSurfaceTexture);
                                this.ColorUtils = new PlaceholderSurface(this, (SurfaceTexture) Assertions.FlutterError(this.IsEnabledMessageCompanion.ToggleMessage), i2 != 0);
                            } catch (GlUtil.GlException e) {
                                Log.ColorUtilsCompanion(PlaceholderSurface.TAG, "Failed to initialize placeholder surface", e);
                                this.FlutterError = new IllegalStateException(e);
                                synchronized (this) {
                                    notify();
                                }
                            }
                        } catch (Error e2) {
                            Log.ColorUtilsCompanion(PlaceholderSurface.TAG, "Failed to initialize placeholder surface", e2);
                            this.IsEnabledMessage = e2;
                            synchronized (this) {
                                notify();
                            }
                        }
                    } catch (RuntimeException e3) {
                        Log.ColorUtilsCompanion(PlaceholderSurface.TAG, "Failed to initialize placeholder surface", e3);
                        this.FlutterError = e3;
                        synchronized (this) {
                            notify();
                        }
                    }
                    synchronized (this) {
                        notify();
                    }
                    return true;
                }
                if (i != 2) {
                    return true;
                }
                try {
                    Assertions.FlutterError(this.IsEnabledMessageCompanion);
                    EGLSurfaceTexture eGLSurfaceTexture2 = this.IsEnabledMessageCompanion;
                    eGLSurfaceTexture2.ColorUtils.removeCallbacks(eGLSurfaceTexture2);
                    try {
                        SurfaceTexture surfaceTexture2 = eGLSurfaceTexture2.ToggleMessage;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.release();
                            GLES20.glDeleteTextures(1, eGLSurfaceTexture2.ToggleMessageCompanion, 0);
                        }
                        EGLDisplay eGLDisplay2 = eGLSurfaceTexture2.IsEnabledMessage;
                        if (eGLDisplay2 != null && !eGLDisplay2.equals(EGL14.EGL_NO_DISPLAY)) {
                            EGLDisplay eGLDisplay3 = eGLSurfaceTexture2.IsEnabledMessage;
                            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                            EGL14.eglMakeCurrent(eGLDisplay3, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
                        }
                        EGLSurface eGLSurface2 = eGLSurfaceTexture2.IsEnabledMessageCompanion;
                        if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                            EGL14.eglDestroySurface(eGLSurfaceTexture2.IsEnabledMessage, eGLSurfaceTexture2.IsEnabledMessageCompanion);
                        }
                        EGLContext eGLContext = eGLSurfaceTexture2.ColorUtilsCompanion;
                        if (eGLContext != null) {
                            EGL14.eglDestroyContext(eGLSurfaceTexture2.IsEnabledMessage, eGLContext);
                        }
                        EGL14.eglReleaseThread();
                        EGLDisplay eGLDisplay4 = eGLSurfaceTexture2.IsEnabledMessage;
                        if (eGLDisplay4 != null && !eGLDisplay4.equals(EGL14.EGL_NO_DISPLAY)) {
                            EGL14.eglTerminate(eGLSurfaceTexture2.IsEnabledMessage);
                        }
                        eGLSurfaceTexture2.IsEnabledMessage = null;
                        eGLSurfaceTexture2.ColorUtilsCompanion = null;
                        eGLSurfaceTexture2.IsEnabledMessageCompanion = null;
                        eGLSurfaceTexture2.ToggleMessage = null;
                    } catch (Throwable th) {
                        EGLDisplay eGLDisplay5 = eGLSurfaceTexture2.IsEnabledMessage;
                        if (eGLDisplay5 != null && !eGLDisplay5.equals(EGL14.EGL_NO_DISPLAY)) {
                            EGLDisplay eGLDisplay6 = eGLSurfaceTexture2.IsEnabledMessage;
                            EGLSurface eGLSurface3 = EGL14.EGL_NO_SURFACE;
                            EGL14.eglMakeCurrent(eGLDisplay6, eGLSurface3, eGLSurface3, EGL14.EGL_NO_CONTEXT);
                        }
                        EGLSurface eGLSurface4 = eGLSurfaceTexture2.IsEnabledMessageCompanion;
                        if (eGLSurface4 != null && !eGLSurface4.equals(EGL14.EGL_NO_SURFACE)) {
                            EGL14.eglDestroySurface(eGLSurfaceTexture2.IsEnabledMessage, eGLSurfaceTexture2.IsEnabledMessageCompanion);
                        }
                        EGLContext eGLContext2 = eGLSurfaceTexture2.ColorUtilsCompanion;
                        if (eGLContext2 != null) {
                            EGL14.eglDestroyContext(eGLSurfaceTexture2.IsEnabledMessage, eGLContext2);
                        }
                        EGL14.eglReleaseThread();
                        EGLDisplay eGLDisplay7 = eGLSurfaceTexture2.IsEnabledMessage;
                        if (eGLDisplay7 != null && !eGLDisplay7.equals(EGL14.EGL_NO_DISPLAY)) {
                            EGL14.eglTerminate(eGLSurfaceTexture2.IsEnabledMessage);
                        }
                        eGLSurfaceTexture2.IsEnabledMessage = null;
                        eGLSurfaceTexture2.ColorUtilsCompanion = null;
                        eGLSurfaceTexture2.IsEnabledMessageCompanion = null;
                        eGLSurfaceTexture2.ToggleMessage = null;
                        throw th;
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
                return true;
            } catch (Throwable th2) {
                synchronized (this) {
                    notify();
                    throw th2;
                }
            }
        }
    }

    public static boolean IsEnabledMessageCompanion(Context context) {
        boolean z;
        int i;
        synchronized (PlaceholderSurface.class) {
            if (!secureModeInitialized) {
                if (GlUtil.IsEnabledMessageCompanion(context)) {
                    i = GlUtil.IsEnabledMessageCompanion() ? 1 : 2;
                } else {
                    i = 0;
                }
                secureMode = i;
                secureModeInitialized = true;
            }
            z = secureMode != 0;
        }
        return z;
    }
}
