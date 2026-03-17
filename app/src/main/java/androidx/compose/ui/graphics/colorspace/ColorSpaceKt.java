package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.colorspace.Adaptation;
import androidx.compose.ui.graphics.colorspace.ColorModel;
import androidx.compose.ui.graphics.colorspace.Connector;
import androidx.compose.ui.graphics.colorspace.RenderIntent;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\u001a?\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a?\u0010\t\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\b\u001a'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\t\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\rH\u0000¢\u0006\u0004\b\t\u0010\u000f\u001a\u001f\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0007\u0010\u0010\u001a\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0007\u0010\u0011\u001a\u001f\u0010\t\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\nH\u0000¢\u0006\u0004\b\t\u0010\u0012\u001a\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\u0012\u001a/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a/\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0013\u0010\u0016\u001a/\u0010\u000b\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u000b\u0010\u0016\u001a?\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\u0017\u001aO\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\u001a\u001a?\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0017\u001aO\u0010\t\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\u001a"}, d2 = {"", "p0", "p1", "p2", "p3", "p4", "p5", "FlutterError", "(D)D", "IsEnabledMessage", "", "ColorUtilsCompanion", "([F[F[F)[F", "Landroidx/compose/ui/graphics/colorspace/WhitePoint;", "", "(Landroidx/compose/ui/graphics/colorspace/WhitePoint;Landroidx/compose/ui/graphics/colorspace/WhitePoint;)Z", "([F[F)Z", "([F)[F", "([F[F)[F", "ColorUtils", "", "IsEnabledMessageCompanion", "([FFFF)F", "(DDDDDD)D", "p6", "p7", "(DDDDDDDD)D"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ColorSpaceKt {
    public static /* synthetic */ Connector ColorUtilsCompanion(ColorSpace colorSpace, ColorSpace colorSpace2) {
        RenderIntent.Companion companion = RenderIntent.INSTANCE;
        int iIsEnabledMessageCompanion = RenderIntent.Companion.IsEnabledMessageCompanion();
        ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
        if (colorSpace == ColorSpaces.ICustomTabsCallback()) {
            ColorSpaces colorSpaces2 = ColorSpaces.INSTANCE;
            if (colorSpace2 == ColorSpaces.ICustomTabsCallback()) {
                Connector.Companion companion2 = Connector.INSTANCE;
                return Connector.Companion.IsEnabledMessageCompanion();
            }
            ColorSpaces colorSpaces3 = ColorSpaces.INSTANCE;
            if (colorSpace2 == ColorSpaces._CREATION()) {
                RenderIntent.Companion companion3 = RenderIntent.INSTANCE;
                if (RenderIntent.IsEnabledMessageCompanion(iIsEnabledMessageCompanion, RenderIntent.Companion.IsEnabledMessageCompanion())) {
                    Connector.Companion companion4 = Connector.INSTANCE;
                    return Connector.Companion.IsEnabledMessage();
                }
            }
        } else {
            ColorSpaces colorSpaces4 = ColorSpaces.INSTANCE;
            if (colorSpace == ColorSpaces._CREATION()) {
                ColorSpaces colorSpaces5 = ColorSpaces.INSTANCE;
                if (colorSpace2 == ColorSpaces.ICustomTabsCallback()) {
                    RenderIntent.Companion companion5 = RenderIntent.INSTANCE;
                    if (RenderIntent.IsEnabledMessageCompanion(iIsEnabledMessageCompanion, RenderIntent.Companion.IsEnabledMessageCompanion())) {
                        Connector.Companion companion6 = Connector.INSTANCE;
                        return Connector.Companion.ColorUtils();
                    }
                }
            }
        }
        if (colorSpace == colorSpace2) {
            Connector.Companion companion7 = Connector.INSTANCE;
            return Connector.Companion.ColorUtils(colorSpace);
        }
        long isEnabledMessageCompanion = colorSpace.getIsEnabledMessageCompanion();
        ColorModel.Companion companion8 = ColorModel.INSTANCE;
        if (ColorModel.FlutterError(isEnabledMessageCompanion, ColorModel.Companion.ColorUtilsCompanion())) {
            long isEnabledMessageCompanion2 = colorSpace2.getIsEnabledMessageCompanion();
            ColorModel.Companion companion9 = ColorModel.INSTANCE;
            if (ColorModel.FlutterError(isEnabledMessageCompanion2, ColorModel.Companion.ColorUtilsCompanion())) {
                Intrinsics.checkNotNull(colorSpace, "");
                Intrinsics.checkNotNull(colorSpace2, "");
                return new Connector.RgbConnector((Rgb) colorSpace, (Rgb) colorSpace2, iIsEnabledMessageCompanion, null);
            }
        }
        return new Connector(colorSpace, colorSpace2, iIsEnabledMessageCompanion, null);
    }

    public static /* synthetic */ ColorSpace ColorUtilsCompanion(ColorSpace colorSpace, WhitePoint whitePoint) {
        Adaptation.Companion companion = Adaptation.INSTANCE;
        Adaptation adaptationColorUtils = Adaptation.Companion.ColorUtils();
        long isEnabledMessageCompanion = colorSpace.getIsEnabledMessageCompanion();
        ColorModel.Companion companion2 = ColorModel.INSTANCE;
        if (ColorModel.FlutterError(isEnabledMessageCompanion, ColorModel.Companion.ColorUtilsCompanion())) {
            Intrinsics.checkNotNull(colorSpace, "");
            Rgb rgb = (Rgb) colorSpace;
            if (!IsEnabledMessage(rgb.getArtificialStackFrames(), whitePoint)) {
                return new Rgb(rgb, IsEnabledMessage(ColorUtilsCompanion(adaptationColorUtils.getIsEnabledMessage(), rgb.getArtificialStackFrames().IsEnabledMessage(), whitePoint.IsEnabledMessage()), rgb.getWakelockPlusApiCompanionExternalSyntheticLambda0()), whitePoint);
            }
        }
        return colorSpace;
    }

    public static final double ColorUtilsCompanion(double d, double d2, double d3, double d4, double d5, double d6) {
        return d >= d5 * d4 ? (Math.pow(d, 1.0d / d6) - d3) / d2 : d / d4;
    }

    public static final double FlutterError(double d, double d2, double d3, double d4, double d5, double d6) {
        return d >= d5 ? Math.pow((d2 * d) + d3, d6) : d * d4;
    }

    public static final double ColorUtilsCompanion(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8) {
        if (d < d5 * d4) {
            return (d - d7) / d4;
        }
        return (Math.pow(d - d6, 1.0d / d8) - d3) / d2;
    }

    public static final double IsEnabledMessage(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8) {
        return d >= d5 ? Math.pow((d2 * d) + d3, d8) + d6 : (d4 * d) + d7;
    }

    public static final double FlutterError(double d) {
        return Math.copySign(ColorUtilsCompanion(d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -d : d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 2.4d), d);
    }

    public static final boolean IsEnabledMessage(WhitePoint whitePoint, WhitePoint whitePoint2) {
        if (whitePoint == whitePoint2) {
            return true;
        }
        return Math.abs(whitePoint.getIsEnabledMessage() - whitePoint2.getIsEnabledMessage()) < 0.001f && Math.abs(whitePoint.getFlutterError() - whitePoint2.getFlutterError()) < 0.001f;
    }

    public static final boolean FlutterError(float[] fArr, float[] fArr2) {
        if (fArr == fArr2) {
            return true;
        }
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            if (Float.compare(fArr[i], fArr2[i]) != 0 && Math.abs(fArr[i] - fArr2[i]) > 0.001f) {
                return false;
            }
        }
        return true;
    }

    public static final float[] FlutterError(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[3];
        float f3 = fArr[6];
        float f4 = fArr[1];
        float f5 = fArr[4];
        float f6 = fArr[7];
        float f7 = fArr[2];
        float f8 = fArr[5];
        float f9 = fArr[8];
        float f10 = (f5 * f9) - (f6 * f8);
        float f11 = (f6 * f7) - (f4 * f9);
        float f12 = (f4 * f8) - (f5 * f7);
        float f13 = (f * f10) + (f2 * f11) + (f3 * f12);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f10 / f13;
        fArr2[1] = f11 / f13;
        fArr2[2] = f12 / f13;
        fArr2[3] = ((f3 * f8) - (f2 * f9)) / f13;
        fArr2[4] = ((f9 * f) - (f3 * f7)) / f13;
        fArr2[5] = ((f7 * f2) - (f8 * f)) / f13;
        fArr2[6] = ((f2 * f6) - (f3 * f5)) / f13;
        fArr2[7] = ((f3 * f4) - (f6 * f)) / f13;
        fArr2[8] = ((f * f5) - (f2 * f4)) / f13;
        return fArr2;
    }

    public static final float[] IsEnabledMessage(float[] fArr, float[] fArr2) {
        float f = fArr[0];
        float f2 = fArr2[0];
        float f3 = fArr[3];
        float f4 = fArr2[1];
        float f5 = fArr[6];
        float f6 = fArr2[2];
        float f7 = (f * f2) + (f3 * f4) + (f5 * f6);
        float f8 = fArr[1];
        float f9 = fArr[4];
        float f10 = fArr[7];
        float f11 = (f8 * f2) + (f4 * f9) + (f10 * f6);
        float f12 = fArr[2];
        float f13 = fArr[5];
        float f14 = fArr[8];
        float f15 = (f2 * f12) + (f4 * f13) + (f6 * f14);
        float f16 = fArr2[3];
        float f17 = fArr2[4];
        float f18 = fArr2[5];
        float f19 = (f16 * f) + (f3 * f17) + (f5 * f18);
        float f20 = (f8 * f16) + (f9 * f17) + (f10 * f18);
        float f21 = (f16 * f12) + (f17 * f13) + (f18 * f14);
        float f22 = fArr2[6];
        float f23 = fArr2[7];
        float f24 = fArr2[8];
        return new float[]{f7, f11, f15, f19, f20, f21, (f * f22) + (f3 * f23) + (f5 * f24), (f8 * f22) + (f9 * f23) + (f10 * f24), (f12 * f22) + (f13 * f23) + (f14 * f24)};
    }

    public static final float[] ColorUtilsCompanion(float[] fArr, float[] fArr2) {
        float f = fArr2[0];
        float f2 = fArr2[1];
        float f3 = fArr2[2];
        fArr2[0] = (fArr[0] * f) + (fArr[3] * f2) + (fArr[6] * f3);
        fArr2[1] = (fArr[1] * f) + (fArr[4] * f2) + (fArr[7] * f3);
        fArr2[2] = (fArr[2] * f) + (fArr[5] * f2) + (fArr[8] * f3);
        return fArr2;
    }

    public static final float IsEnabledMessageCompanion(float[] fArr, float f, float f2, float f3) {
        return (fArr[0] * f) + (fArr[3] * f2) + (fArr[6] * f3);
    }

    public static final float ColorUtils(float[] fArr, float f, float f2, float f3) {
        return (fArr[1] * f) + (fArr[4] * f2) + (fArr[7] * f3);
    }

    public static final float ColorUtilsCompanion(float[] fArr, float f, float f2, float f3) {
        return (fArr[2] * f) + (fArr[5] * f2) + (fArr[8] * f3);
    }

    public static final float[] ColorUtils(float[] fArr, float[] fArr2) {
        float f = fArr[0];
        float f2 = fArr2[0] * f;
        float f3 = fArr[1];
        float f4 = fArr2[1] * f3;
        float f5 = fArr[2];
        return new float[]{f2, f4, fArr2[2] * f5, fArr2[3] * f, fArr2[4] * f3, fArr2[5] * f5, f * fArr2[6], f3 * fArr2[7], f5 * fArr2[8]};
    }

    public static final float[] ColorUtilsCompanion(float[] fArr, float[] fArr2, float[] fArr3) {
        float[] fArrColorUtilsCompanion = ColorUtilsCompanion(fArr, fArr2);
        float[] fArrColorUtilsCompanion2 = ColorUtilsCompanion(fArr, fArr3);
        return IsEnabledMessage(FlutterError(fArr), ColorUtils(new float[]{fArrColorUtilsCompanion2[0] / fArrColorUtilsCompanion[0], fArrColorUtilsCompanion2[1] / fArrColorUtilsCompanion[1], fArrColorUtilsCompanion2[2] / fArrColorUtilsCompanion[2]}, fArr));
    }

    public static final double IsEnabledMessage(double d) {
        double d2 = d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -d : d;
        return Math.copySign(d2 >= 0.04045d ? Math.pow((d2 * 0.9478672985781991d) + 0.05213270142180095d, 2.4d) : d2 * 0.07739938080495357d, d);
    }
}
