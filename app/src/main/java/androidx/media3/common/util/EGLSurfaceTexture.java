package androidx.media3.common.util;

import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public final class EGLSurfaceTexture implements SurfaceTexture.OnFrameAvailableListener, Runnable {
    public static final int[] FlutterError = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};
    public final Handler ColorUtils;
    public EGLContext ColorUtilsCompanion;
    public EGLDisplay IsEnabledMessage;
    public EGLSurface IsEnabledMessageCompanion;
    public SurfaceTexture ToggleMessage;
    public final int[] ToggleMessageCompanion;
    private final TextureImageListener WakelockPlusApiCompanion;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SecureMode {
    }

    public interface TextureImageListener {
    }

    public EGLSurfaceTexture(Handler handler) {
        this(handler, (byte) 0);
    }

    private EGLSurfaceTexture(Handler handler, byte b) {
        this.ColorUtils = handler;
        this.WakelockPlusApiCompanion = null;
        this.ToggleMessageCompanion = new int[1];
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.ColorUtils.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceTexture surfaceTexture = this.ToggleMessage;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }
}
