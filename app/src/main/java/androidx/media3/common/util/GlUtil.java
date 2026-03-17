package androidx.media3.common.util;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.opengl.Matrix;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class GlUtil {
    public static final int[] IsEnabledMessage = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};
    public static final int[] IsEnabledMessageCompanion = {12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};
    private static final int[] ColorUtils = {12445, 13120, 12344, 12344};
    private static final int[] FlutterError = {12445, 13632, 12344, 12344};
    private static final int[] ColorUtilsCompanion = {12344};

    public static final class GlException extends Exception {
        public GlException(String str) {
            super(str);
        }
    }

    private GlUtil() {
    }

    public static void IsEnabledMessage(float[] fArr) {
        Matrix.setIdentityM(fArr, 0);
    }

    public static boolean IsEnabledMessageCompanion(Context context) {
        String strEglQueryString;
        if (Util.ToggleMessage < 24) {
            return false;
        }
        if (Util.ToggleMessage >= 26 || !("samsung".equals(Util.FlutterError) || "XT1650".equals(Util.Messages_gKt))) {
            return (Util.ToggleMessage >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_EXT_protected_content");
        }
        return false;
    }

    public static void ColorUtilsCompanion() throws GlException {
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            if (z) {
                sb.append('\n');
            }
            String strGluErrorString = GLU.gluErrorString(iGlGetError);
            if (strGluErrorString == null) {
                StringBuilder sb2 = new StringBuilder("error code: 0x");
                sb2.append(Integer.toHexString(iGlGetError));
                strGluErrorString = sb2.toString();
            }
            sb.append("glError: ");
            sb.append(strGluErrorString);
            z = true;
        }
        if (z) {
            throw new GlException(sb.toString());
        }
    }

    public static FloatBuffer ColorUtilsCompanion(float[] fArr) {
        return (FloatBuffer) ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
    }

    public static int IsEnabledMessage() throws GlException {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        ColorUtilsCompanion();
        int i = iArr[0];
        IsEnabledMessageCompanion(36197, i);
        return i;
    }

    public static void IsEnabledMessageCompanion(int i, int i2) throws GlException {
        GLES20.glBindTexture(i, i2);
        ColorUtilsCompanion();
        GLES20.glTexParameteri(i, 10240, 9729);
        ColorUtilsCompanion();
        GLES20.glTexParameteri(i, 10241, 9729);
        ColorUtilsCompanion();
        GLES20.glTexParameteri(i, 10242, 33071);
        ColorUtilsCompanion();
        GLES20.glTexParameteri(i, 10243, 33071);
        ColorUtilsCompanion();
    }

    public static void FlutterError(boolean z, String str) throws GlException {
        if (!z) {
            throw new GlException(str);
        }
    }

    public static boolean IsEnabledMessageCompanion() {
        String strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
        return strEglQueryString != null && strEglQueryString.contains("EGL_KHR_surfaceless_context");
    }
}
