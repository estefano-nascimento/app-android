package com.airbnb.lottie.utils;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.animation.content.KeyPathElementContent;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.ShapeData;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MiscUtils {
    private static PointF IsEnabledMessageCompanion = new PointF();

    public static boolean FlutterError(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    public static double IsEnabledMessageCompanion(double d, double d2, double d3) {
        return d + (d3 * (d2 - d));
    }

    public static float IsEnabledMessageCompanion(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    public static int IsEnabledMessageCompanion(int i, int i2, float f) {
        return (int) (i + (f * (i2 - i)));
    }

    public static PointF IsEnabledMessage(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static void IsEnabledMessage(ShapeData shapeData, Path path) {
        path.reset();
        PointF initialPoint = shapeData.getInitialPoint();
        path.moveTo(initialPoint.x, initialPoint.y);
        IsEnabledMessageCompanion.set(initialPoint.x, initialPoint.y);
        for (int i = 0; i < shapeData.getCurves().size(); i++) {
            CubicCurveData cubicCurveData = shapeData.getCurves().get(i);
            PointF controlPoint1 = cubicCurveData.getControlPoint1();
            PointF controlPoint2 = cubicCurveData.getControlPoint2();
            PointF vertex = cubicCurveData.getVertex();
            if (controlPoint1.equals(IsEnabledMessageCompanion) && controlPoint2.equals(vertex)) {
                path.lineTo(vertex.x, vertex.y);
            } else {
                path.cubicTo(controlPoint1.x, controlPoint1.y, controlPoint2.x, controlPoint2.y, vertex.x, vertex.y);
            }
            IsEnabledMessageCompanion.set(vertex.x, vertex.y);
        }
        if (shapeData.isClosed()) {
            path.close();
        }
    }

    public static int IsEnabledMessage(int i) {
        return Math.max(0, Math.min(255, i));
    }

    public static float IsEnabledMessage(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static void ColorUtils(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2, KeyPathElementContent keyPathElementContent) {
        if (keyPath.fullyResolvesTo(keyPathElementContent.getName(), i)) {
            list.add(keyPath2.addKey(keyPathElementContent.getName()).resolve(keyPathElementContent));
        }
    }

    static int ColorUtilsCompanion(float f, float f2) {
        int i = (int) f;
        int i2 = (int) f2;
        int i3 = i / i2;
        if ((i ^ i2) < 0 && i % i2 != 0) {
            i3--;
        }
        return i - (i2 * i3);
    }
}
