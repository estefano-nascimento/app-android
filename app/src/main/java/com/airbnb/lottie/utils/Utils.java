package com.airbnb.lottie.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.provider.Settings;
import com.airbnb.lottie.L;
import com.airbnb.lottie.animation.content.TrimPathContent;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import java.io.Closeable;

/* JADX INFO: loaded from: classes4.dex */
public final class Utils {
    private static final PathMeasure IsEnabledMessage = new PathMeasure();
    private static final Path ColorUtils = new Path();
    private static final Path Messages_gKt = new Path();
    private static final float[] FlutterError = new float[4];
    private static final float IsEnabledMessageCompanion = (float) Math.sqrt(2.0d);
    private static float ColorUtilsCompanion = -1.0f;

    public static boolean ColorUtilsCompanion(int i, int i2, int i3) {
        if (i < 4) {
            return false;
        }
        if (i > 4) {
            return true;
        }
        if (i2 < 4) {
            return false;
        }
        return i2 > 4 || i3 >= 0;
    }

    public static int IsEnabledMessageCompanion(float f, float f2, float f3, float f4) {
        int i = f != 0.0f ? (int) (f * 527.0f) : 17;
        if (f2 != 0.0f) {
            i = (int) (i * 31 * f2);
        }
        if (f3 != 0.0f) {
            i = (int) (i * 31 * f3);
        }
        return f4 != 0.0f ? (int) (i * 31 * f4) : i;
    }

    private Utils() {
    }

    public static Path FlutterError(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 != null && pointF4 != null && (pointF3.length() != 0.0f || pointF4.length() != 0.0f)) {
            path.cubicTo(pointF3.x + pointF.x, pointF.y + pointF3.y, pointF2.x + pointF4.x, pointF2.y + pointF4.y, pointF2.x, pointF2.y);
        } else {
            path.lineTo(pointF2.x, pointF2.y);
        }
        return path;
    }

    public static void IsEnabledMessage(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static float ColorUtilsCompanion(Matrix matrix) {
        float[] fArr = FlutterError;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f = IsEnabledMessageCompanion;
        fArr[2] = f;
        fArr[3] = f;
        matrix.mapPoints(fArr);
        return ((float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1])) / 2.0f;
    }

    public static boolean ColorUtils(Matrix matrix) {
        float[] fArr = FlutterError;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    public static void IsEnabledMessageCompanion(Path path, float f, float f2, float f3) {
        L.ColorUtilsCompanion("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = IsEnabledMessage;
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f == 1.0f && f2 == 0.0f) {
            L.IsEnabledMessageCompanion("applyTrimPathIfNeeded");
            return;
        }
        if (length < 1.0f || Math.abs((f2 - f) - 1.0f) < 0.01d) {
            L.IsEnabledMessageCompanion("applyTrimPathIfNeeded");
            return;
        }
        float f4 = f * length;
        float f5 = f2 * length;
        float f6 = f3 * length;
        float fMin = Math.min(f4, f5) + f6;
        float fMax = Math.max(f4, f5) + f6;
        if (fMin >= length && fMax >= length) {
            fMin = MiscUtils.ColorUtilsCompanion(fMin, length);
            fMax = MiscUtils.ColorUtilsCompanion(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = MiscUtils.ColorUtilsCompanion(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = MiscUtils.ColorUtilsCompanion(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            L.IsEnabledMessageCompanion("applyTrimPathIfNeeded");
            return;
        }
        if (fMin >= fMax) {
            fMin -= length;
        }
        Path path2 = ColorUtils;
        path2.reset();
        pathMeasure.getSegment(fMin, fMax, path2, true);
        if (fMax > length) {
            Path path3 = Messages_gKt;
            path3.reset();
            pathMeasure.getSegment(0.0f, fMax % length, path3, true);
            path2.addPath(path3);
        } else if (fMin < 0.0f) {
            Path path4 = Messages_gKt;
            path4.reset();
            pathMeasure.getSegment(fMin + length, length, path4, true);
            path2.addPath(path4);
        }
        path.set(path2);
        L.IsEnabledMessageCompanion("applyTrimPathIfNeeded");
    }

    public static float IsEnabledMessageCompanion() {
        if (ColorUtilsCompanion == -1.0f) {
            ColorUtilsCompanion = Resources.getSystem().getDisplayMetrics().density;
        }
        return ColorUtilsCompanion;
    }

    public static float IsEnabledMessage(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    public static Bitmap IsEnabledMessage(Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    public static void FlutterError(Path path, TrimPathContent trimPathContent) {
        if (trimPathContent == null || trimPathContent.FlutterError) {
            return;
        }
        IsEnabledMessageCompanion(path, ((FloatKeyframeAnimation) trimPathContent.IsEnabledMessageCompanion).ToggleMessage() / 100.0f, ((FloatKeyframeAnimation) trimPathContent.ColorUtilsCompanion).ToggleMessage() / 100.0f, ((FloatKeyframeAnimation) trimPathContent.ColorUtils).ToggleMessage() / 360.0f);
    }
}
