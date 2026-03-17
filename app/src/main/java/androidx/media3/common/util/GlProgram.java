package androidx.media3.common.util;

import android.opengl.GLES20;
import androidx.media3.common.util.GlUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class GlProgram {
    private final Uniform[] ColorUtils;
    private final Map<String, Uniform> ColorUtilsCompanion;
    private final Attribute[] FlutterError;
    private final Map<String, Attribute> IsEnabledMessage;
    public final int IsEnabledMessageCompanion;

    public GlProgram(String str, String str2) throws GlUtil.GlException {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.IsEnabledMessageCompanion = iGlCreateProgram;
        GlUtil.ColorUtilsCompanion();
        IsEnabledMessageCompanion(iGlCreateProgram, 35633, str);
        IsEnabledMessageCompanion(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        boolean z = iArr[0] == 1;
        StringBuilder sb = new StringBuilder("Unable to link shader program: \n");
        sb.append(GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GlUtil.FlutterError(z, sb.toString());
        GLES20.glUseProgram(iGlCreateProgram);
        this.IsEnabledMessage = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.FlutterError = new Attribute[iArr2[0]];
        for (int i = 0; i < iArr2[0]; i++) {
            Attribute attributeColorUtils = Attribute.ColorUtils(this.IsEnabledMessageCompanion, i);
            this.FlutterError[i] = attributeColorUtils;
            this.IsEnabledMessage.put(attributeColorUtils.ColorUtilsCompanion, attributeColorUtils);
        }
        this.ColorUtilsCompanion = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.IsEnabledMessageCompanion, 35718, iArr3, 0);
        this.ColorUtils = new Uniform[iArr3[0]];
        for (int i2 = 0; i2 < iArr3[0]; i2++) {
            Uniform uniformColorUtils = Uniform.ColorUtils(this.IsEnabledMessageCompanion, i2);
            this.ColorUtils[i2] = uniformColorUtils;
            this.ColorUtilsCompanion.put(uniformColorUtils.ColorUtils, uniformColorUtils);
        }
        GlUtil.ColorUtilsCompanion();
    }

    private static void IsEnabledMessageCompanion(int i, int i2, String str) throws GlUtil.GlException {
        int iGlCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        boolean z = iArr[0] == 1;
        StringBuilder sb = new StringBuilder();
        sb.append(GLES20.glGetShaderInfoLog(iGlCreateShader));
        sb.append(", source: \n");
        sb.append(str);
        GlUtil.FlutterError(z, sb.toString());
        GLES20.glAttachShader(i, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        GlUtil.ColorUtilsCompanion();
    }

    static final class Attribute {
        public final String ColorUtilsCompanion;
        private final int FlutterError;

        public static Attribute ColorUtils(int i, int i2) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i, 35722, iArr, 0);
            int i3 = iArr[0];
            byte[] bArr = new byte[i3];
            GLES20.glGetActiveAttrib(i, i2, i3, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, GlProgram.IsEnabledMessageCompanion(bArr));
            return new Attribute(str, GLES20.glGetAttribLocation(i, str));
        }

        private Attribute(String str, int i) {
            this.ColorUtilsCompanion = str;
            this.FlutterError = i;
        }
    }

    static final class Uniform {
        public final String ColorUtils;
        private final float[] ColorUtilsCompanion = new float[16];
        private final int[] FlutterError = new int[4];
        private final int IsEnabledMessage;
        private final int IsEnabledMessageCompanion;

        public static Uniform ColorUtils(int i, int i2) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i3 = iArr[0];
            byte[] bArr = new byte[i3];
            GLES20.glGetActiveUniform(i, i2, i3, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, GlProgram.IsEnabledMessageCompanion(bArr));
            return new Uniform(str, GLES20.glGetUniformLocation(i, str), iArr2[0]);
        }

        private Uniform(String str, int i, int i2) {
            this.ColorUtils = str;
            this.IsEnabledMessage = i;
            this.IsEnabledMessageCompanion = i2;
        }
    }

    static /* synthetic */ int IsEnabledMessageCompanion(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] == 0) {
                return i;
            }
        }
        return bArr.length;
    }
}
