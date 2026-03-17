package androidx.media3.exoplayer.video.spherical;

import androidx.media3.common.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
final class Projection {
    public final Mesh ColorUtils;
    public final int FlutterError;
    public final Mesh IsEnabledMessage;
    public final boolean IsEnabledMessageCompanion;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DrawMode {
    }

    public Projection(Mesh mesh, int i) {
        this(mesh, mesh, i);
    }

    public Projection(Mesh mesh, Mesh mesh2, int i) {
        this.IsEnabledMessage = mesh;
        this.ColorUtils = mesh2;
        this.FlutterError = i;
        this.IsEnabledMessageCompanion = mesh == mesh2;
    }

    public static final class SubMesh {
        public final float[] ColorUtils;
        public final int ColorUtilsCompanion;
        public final float[] FlutterError;
        public final int IsEnabledMessage;

        public SubMesh(int i, float[] fArr, float[] fArr2, int i2) {
            this.IsEnabledMessage = i;
            Assertions.ColorUtilsCompanion(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.ColorUtils = fArr;
            this.FlutterError = fArr2;
            this.ColorUtilsCompanion = i2;
        }
    }

    public static final class Mesh {
        final SubMesh[] ColorUtils;

        public Mesh(SubMesh... subMeshArr) {
            this.ColorUtils = subMeshArr;
        }
    }

    public static Projection FlutterError(int i) {
        int i2;
        float f;
        float f2;
        int i3;
        Assertions.ColorUtilsCompanion(true);
        Assertions.ColorUtilsCompanion(true);
        Assertions.ColorUtilsCompanion(true);
        Assertions.ColorUtilsCompanion(true);
        Assertions.ColorUtilsCompanion(true);
        float radians = (float) Math.toRadians(180.0d);
        float radians2 = (float) Math.toRadians(360.0d);
        float f3 = radians / 36.0f;
        float f4 = radians2 / 72.0f;
        float[] fArr = new float[15984];
        float[] fArr2 = new float[10656];
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < 36; i6 = i2) {
            float f5 = 2.0f;
            float f6 = radians / 2.0f;
            float f7 = (i6 * f3) - f6;
            i2 = i6 + 1;
            float f8 = (i2 * f3) - f6;
            int i7 = 0;
            while (i7 < 73) {
                int i8 = 0;
                while (i8 < 2) {
                    if (i8 == 0) {
                        f2 = f7;
                        f = f2;
                    } else {
                        f = f7;
                        f2 = f8;
                    }
                    float f9 = i7 * f4;
                    int i9 = i2;
                    float f10 = f8;
                    double d = (f9 + 3.1415927f) - (radians2 / f5);
                    int i10 = i7;
                    double d2 = f2;
                    float f11 = radians;
                    fArr[i5] = -((float) (Math.sin(d) * 50.0d * Math.cos(d2)));
                    float f12 = f3;
                    float f13 = f4;
                    fArr[i5 + 1] = (float) (Math.sin(d2) * 50.0d);
                    int i11 = i5 + 3;
                    fArr[i5 + 2] = (float) (Math.cos(d) * 50.0d * Math.cos(d2));
                    fArr2[i4] = f9 / radians2;
                    int i12 = i4 + 2;
                    fArr2[i4 + 1] = ((i6 + i8) * f12) / f11;
                    if (i10 == 0 && i8 == 0) {
                        i3 = i10;
                    } else {
                        i3 = i10;
                        if (i3 != 72 || i8 != 1) {
                            i5 = i11;
                            i4 = i12;
                        }
                        i8++;
                        f3 = f12;
                        i7 = i3;
                        f7 = f;
                        i2 = i9;
                        f8 = f10;
                        f4 = f13;
                        radians = f11;
                        f5 = 2.0f;
                    }
                    System.arraycopy(fArr, i5, fArr, i11, 3);
                    i5 += 6;
                    System.arraycopy(fArr2, i4, fArr2, i12, 2);
                    i4 += 4;
                    i8++;
                    f3 = f12;
                    i7 = i3;
                    f7 = f;
                    i2 = i9;
                    f8 = f10;
                    f4 = f13;
                    radians = f11;
                    f5 = 2.0f;
                }
                i7++;
                f7 = f7;
                radians = radians;
                f5 = 2.0f;
            }
        }
        return new Projection(new Mesh(new SubMesh(0, fArr, fArr2, 1)), i);
    }
}
