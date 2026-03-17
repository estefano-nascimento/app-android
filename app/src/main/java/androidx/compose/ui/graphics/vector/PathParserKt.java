package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.vector.PathNode;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\u001a_\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0012\u001a\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0012\u001a\u00020\u00148\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016"}, d2 = {"Landroidx/compose/ui/graphics/Path;", "p0", "", "p1", "p2", "p3", "p4", "p5", "p6", "p7", "", "p8", "p9", "", "FlutterError", "(Landroidx/compose/ui/graphics/Path;DDDDDDDZZ)V", "", "Landroidx/compose/ui/graphics/vector/PathNode;", "ColorUtils", "(Ljava/util/List;Landroidx/compose/ui/graphics/Path;)Landroidx/compose/ui/graphics/Path;", "", "IsEnabledMessageCompanion", "[F"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PathParserKt {
    private static final float[] IsEnabledMessageCompanion = new float[0];

    public static final Path ColorUtils(List<? extends PathNode> list, Path path) {
        PathNode pathNode;
        float f;
        int i;
        int i2;
        PathNode pathNode2;
        float f2;
        float f3;
        float colorUtilsCompanion;
        float isEnabledMessageCompanion;
        float flutterError;
        float flutterError2;
        float colorUtils;
        float f4;
        float f5;
        float f6;
        float colorUtils2;
        float f7;
        float colorUtils3;
        float isEnabledMessageCompanion2;
        float f8;
        float f9;
        float f10;
        List<? extends PathNode> list2 = list;
        Path path2 = path;
        int iIsEnabledMessageCompanion = path.IsEnabledMessageCompanion();
        path.WakelockPlusApiCompanion();
        path2.ColorUtilsCompanion(iIsEnabledMessageCompanion);
        PathNode pathNode3 = list.isEmpty() ? PathNode.Close.INSTANCE : list2.get(0);
        int size = list.size();
        float f11 = 0.0f;
        int i3 = 0;
        float isEnabledMessage = 0.0f;
        float f12 = 0.0f;
        float isEnabledMessageCompanion3 = 0.0f;
        float colorUtilsCompanion2 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        while (i3 < size) {
            PathNode pathNode4 = list2.get(i3);
            if (pathNode4 instanceof PathNode.Close) {
                path.ColorUtilsCompanion();
                path2.IsEnabledMessage(f13, f14);
                f9 = f13;
                f8 = f9;
                f10 = f14;
                f6 = f10;
            } else if (pathNode4 instanceof PathNode.RelativeMoveTo) {
                PathNode.RelativeMoveTo relativeMoveTo = (PathNode.RelativeMoveTo) pathNode4;
                float colorUtils4 = isEnabledMessageCompanion3 + relativeMoveTo.getColorUtils();
                float isEnabledMessageCompanion4 = colorUtilsCompanion2 + relativeMoveTo.getIsEnabledMessageCompanion();
                path2.ColorUtils(relativeMoveTo.getColorUtils(), relativeMoveTo.getIsEnabledMessageCompanion());
                f9 = colorUtils4;
                f6 = isEnabledMessageCompanion4;
                f13 = f12;
                f10 = f6;
                f14 = isEnabledMessage;
                f8 = f9;
            } else {
                if (pathNode4 instanceof PathNode.MoveTo) {
                    PathNode.MoveTo moveTo = (PathNode.MoveTo) pathNode4;
                    colorUtils3 = moveTo.getFlutterError();
                    colorUtils2 = moveTo.getColorUtilsCompanion();
                    path2.IsEnabledMessage(moveTo.getFlutterError(), moveTo.getColorUtilsCompanion());
                    f7 = colorUtils3;
                    f6 = colorUtils2;
                } else {
                    if (pathNode4 instanceof PathNode.RelativeLineTo) {
                        PathNode.RelativeLineTo relativeLineTo = (PathNode.RelativeLineTo) pathNode4;
                        path2.FlutterError(relativeLineTo.getFlutterError(), relativeLineTo.getColorUtilsCompanion());
                        isEnabledMessageCompanion3 += relativeLineTo.getFlutterError();
                        isEnabledMessageCompanion2 = relativeLineTo.getColorUtilsCompanion();
                    } else if (pathNode4 instanceof PathNode.LineTo) {
                        PathNode.LineTo lineTo = (PathNode.LineTo) pathNode4;
                        path2.ColorUtilsCompanion(lineTo.getIsEnabledMessage(), lineTo.getColorUtilsCompanion());
                        float isEnabledMessage2 = lineTo.getIsEnabledMessage();
                        float f15 = f14;
                        colorUtils2 = lineTo.getColorUtilsCompanion();
                        f7 = f13;
                        colorUtils3 = isEnabledMessage2;
                        f6 = f15;
                    } else if (pathNode4 instanceof PathNode.RelativeHorizontalTo) {
                        PathNode.RelativeHorizontalTo relativeHorizontalTo = (PathNode.RelativeHorizontalTo) pathNode4;
                        path2.FlutterError(relativeHorizontalTo.getColorUtilsCompanion(), f11);
                        isEnabledMessageCompanion3 += relativeHorizontalTo.getColorUtilsCompanion();
                        f7 = f13;
                        f6 = f14;
                        colorUtils3 = isEnabledMessageCompanion3;
                        colorUtils2 = colorUtilsCompanion2;
                    } else if (pathNode4 instanceof PathNode.HorizontalTo) {
                        PathNode.HorizontalTo horizontalTo = (PathNode.HorizontalTo) pathNode4;
                        path2.ColorUtilsCompanion(horizontalTo.getColorUtils(), colorUtilsCompanion2);
                        f6 = f14;
                        colorUtils2 = colorUtilsCompanion2;
                        float f16 = f13;
                        colorUtils3 = horizontalTo.getColorUtils();
                        f7 = f16;
                    } else if (pathNode4 instanceof PathNode.RelativeVerticalTo) {
                        PathNode.RelativeVerticalTo relativeVerticalTo = (PathNode.RelativeVerticalTo) pathNode4;
                        path2.FlutterError(f11, relativeVerticalTo.getIsEnabledMessageCompanion());
                        isEnabledMessageCompanion2 = relativeVerticalTo.getIsEnabledMessageCompanion();
                    } else if (pathNode4 instanceof PathNode.VerticalTo) {
                        PathNode.VerticalTo verticalTo = (PathNode.VerticalTo) pathNode4;
                        path2.ColorUtilsCompanion(isEnabledMessageCompanion3, verticalTo.getColorUtils());
                        f6 = f14;
                        colorUtils2 = verticalTo.getColorUtils();
                        f7 = f13;
                        colorUtils3 = isEnabledMessageCompanion3;
                    } else {
                        if (pathNode4 instanceof PathNode.RelativeCurveTo) {
                            PathNode.RelativeCurveTo relativeCurveTo = (PathNode.RelativeCurveTo) pathNode4;
                            pathNode = pathNode4;
                            path.ColorUtils(relativeCurveTo.getIsEnabledMessageCompanion(), relativeCurveTo.getFlutterError(), relativeCurveTo.getIsEnabledMessage(), relativeCurveTo.getColorUtilsCompanion(), relativeCurveTo.getColorUtils(), relativeCurveTo.getToggleMessageCompanion());
                            colorUtilsCompanion = relativeCurveTo.getIsEnabledMessage() + isEnabledMessageCompanion3;
                            isEnabledMessage = relativeCurveTo.getColorUtilsCompanion() + colorUtilsCompanion2;
                            isEnabledMessageCompanion = isEnabledMessageCompanion3 + relativeCurveTo.getColorUtils();
                            flutterError = relativeCurveTo.getToggleMessageCompanion();
                        } else {
                            pathNode = pathNode4;
                            if (pathNode instanceof PathNode.CurveTo) {
                                PathNode.CurveTo curveTo = (PathNode.CurveTo) pathNode;
                                path.ColorUtilsCompanion(curveTo.getColorUtils(), curveTo.getFlutterError(), curveTo.getIsEnabledMessage(), curveTo.getIsEnabledMessageCompanion(), curveTo.getColorUtilsCompanion(), curveTo.getMessages_gKt());
                                colorUtilsCompanion = curveTo.getIsEnabledMessage();
                                isEnabledMessage = curveTo.getIsEnabledMessageCompanion();
                                flutterError2 = curveTo.getColorUtilsCompanion();
                                colorUtils = curveTo.getMessages_gKt();
                            } else if (pathNode instanceof PathNode.RelativeReflectiveCurveTo) {
                                if (pathNode3.getFlutterError()) {
                                    float f17 = colorUtilsCompanion2 - isEnabledMessage;
                                    f4 = isEnabledMessageCompanion3 - f12;
                                    f5 = f17;
                                } else {
                                    f4 = f11;
                                    f5 = f4;
                                }
                                PathNode.RelativeReflectiveCurveTo relativeReflectiveCurveTo = (PathNode.RelativeReflectiveCurveTo) pathNode;
                                path.ColorUtils(f4, f5, relativeReflectiveCurveTo.getFlutterError(), relativeReflectiveCurveTo.getColorUtils(), relativeReflectiveCurveTo.getIsEnabledMessage(), relativeReflectiveCurveTo.getIsEnabledMessageCompanion());
                                colorUtilsCompanion = relativeReflectiveCurveTo.getFlutterError() + isEnabledMessageCompanion3;
                                isEnabledMessage = relativeReflectiveCurveTo.getColorUtils() + colorUtilsCompanion2;
                                isEnabledMessageCompanion = isEnabledMessageCompanion3 + relativeReflectiveCurveTo.getIsEnabledMessage();
                                flutterError = relativeReflectiveCurveTo.getIsEnabledMessageCompanion();
                            } else if (pathNode instanceof PathNode.ReflectiveCurveTo) {
                                if (pathNode3.getFlutterError()) {
                                    colorUtilsCompanion2 = (colorUtilsCompanion2 * 2.0f) - isEnabledMessage;
                                    isEnabledMessageCompanion3 = (isEnabledMessageCompanion3 * 2.0f) - f12;
                                }
                                PathNode.ReflectiveCurveTo reflectiveCurveTo = (PathNode.ReflectiveCurveTo) pathNode;
                                path.ColorUtilsCompanion(isEnabledMessageCompanion3, colorUtilsCompanion2, reflectiveCurveTo.getIsEnabledMessageCompanion(), reflectiveCurveTo.getColorUtilsCompanion(), reflectiveCurveTo.getFlutterError(), reflectiveCurveTo.getIsEnabledMessage());
                                colorUtilsCompanion = reflectiveCurveTo.getIsEnabledMessageCompanion();
                                isEnabledMessage = reflectiveCurveTo.getColorUtilsCompanion();
                                flutterError2 = reflectiveCurveTo.getFlutterError();
                                colorUtils = reflectiveCurveTo.getIsEnabledMessage();
                            } else if (pathNode instanceof PathNode.RelativeQuadTo) {
                                PathNode.RelativeQuadTo relativeQuadTo = (PathNode.RelativeQuadTo) pathNode;
                                path2.IsEnabledMessageCompanion(relativeQuadTo.getFlutterError(), relativeQuadTo.getColorUtilsCompanion(), relativeQuadTo.getIsEnabledMessageCompanion(), relativeQuadTo.getColorUtils());
                                colorUtilsCompanion = relativeQuadTo.getFlutterError() + isEnabledMessageCompanion3;
                                isEnabledMessage = relativeQuadTo.getColorUtilsCompanion() + colorUtilsCompanion2;
                                isEnabledMessageCompanion = isEnabledMessageCompanion3 + relativeQuadTo.getIsEnabledMessageCompanion();
                                flutterError = relativeQuadTo.getColorUtils();
                            } else if (pathNode instanceof PathNode.QuadTo) {
                                PathNode.QuadTo quadTo = (PathNode.QuadTo) pathNode;
                                path2.ColorUtils(quadTo.getColorUtilsCompanion(), quadTo.getIsEnabledMessageCompanion(), quadTo.getFlutterError(), quadTo.getColorUtils());
                                colorUtilsCompanion = quadTo.getColorUtilsCompanion();
                                isEnabledMessage = quadTo.getIsEnabledMessageCompanion();
                                flutterError2 = quadTo.getFlutterError();
                                colorUtils = quadTo.getColorUtils();
                            } else if (pathNode instanceof PathNode.RelativeReflectiveQuadTo) {
                                if (pathNode3.getIsEnabledMessageCompanion()) {
                                    f2 = isEnabledMessageCompanion3 - f12;
                                    f3 = colorUtilsCompanion2 - isEnabledMessage;
                                } else {
                                    f2 = f11;
                                    f3 = f2;
                                }
                                PathNode.RelativeReflectiveQuadTo relativeReflectiveQuadTo = (PathNode.RelativeReflectiveQuadTo) pathNode;
                                path2.IsEnabledMessageCompanion(f2, f3, relativeReflectiveQuadTo.getIsEnabledMessageCompanion(), relativeReflectiveQuadTo.getFlutterError());
                                colorUtilsCompanion = f2 + isEnabledMessageCompanion3;
                                isEnabledMessage = f3 + colorUtilsCompanion2;
                                isEnabledMessageCompanion = isEnabledMessageCompanion3 + relativeReflectiveQuadTo.getIsEnabledMessageCompanion();
                                flutterError = relativeReflectiveQuadTo.getFlutterError();
                            } else {
                                if (pathNode instanceof PathNode.ReflectiveQuadTo) {
                                    if (pathNode3.getIsEnabledMessageCompanion()) {
                                        isEnabledMessageCompanion3 = (isEnabledMessageCompanion3 * 2.0f) - f12;
                                        colorUtilsCompanion2 = (colorUtilsCompanion2 * 2.0f) - isEnabledMessage;
                                    }
                                    PathNode.ReflectiveQuadTo reflectiveQuadTo = (PathNode.ReflectiveQuadTo) pathNode;
                                    path2.ColorUtils(isEnabledMessageCompanion3, colorUtilsCompanion2, reflectiveQuadTo.getIsEnabledMessageCompanion(), reflectiveQuadTo.getColorUtilsCompanion());
                                    pathNode2 = pathNode;
                                    f12 = isEnabledMessageCompanion3;
                                    f = f11;
                                    i = i3;
                                    i2 = size;
                                    isEnabledMessageCompanion3 = reflectiveQuadTo.getIsEnabledMessageCompanion();
                                    float f18 = colorUtilsCompanion2;
                                    colorUtilsCompanion2 = reflectiveQuadTo.getColorUtilsCompanion();
                                    isEnabledMessage = f18;
                                } else if (pathNode instanceof PathNode.RelativeArcTo) {
                                    PathNode.RelativeArcTo relativeArcTo = (PathNode.RelativeArcTo) pathNode;
                                    float colorUtils5 = relativeArcTo.getColorUtils() + isEnabledMessageCompanion3;
                                    float colorUtilsCompanion3 = relativeArcTo.getColorUtilsCompanion() + colorUtilsCompanion2;
                                    pathNode2 = pathNode;
                                    i = i3;
                                    f = 0.0f;
                                    i2 = size;
                                    FlutterError(path, isEnabledMessageCompanion3, colorUtilsCompanion2, colorUtils5, colorUtilsCompanion3, relativeArcTo.getFlutterError(), relativeArcTo.getWakelockPlusApiCompanion(), relativeArcTo.getToggleMessageCompanion(), relativeArcTo.getIsEnabledMessageCompanion(), relativeArcTo.getIsEnabledMessage());
                                    f12 = colorUtils5;
                                    isEnabledMessageCompanion3 = f12;
                                    f13 = f13;
                                    f14 = f14;
                                    isEnabledMessage = colorUtilsCompanion3;
                                    colorUtilsCompanion2 = isEnabledMessage;
                                } else {
                                    float f19 = f13;
                                    float f20 = f14;
                                    f = f11;
                                    i = i3;
                                    i2 = size;
                                    if (pathNode instanceof PathNode.ArcTo) {
                                        PathNode.ArcTo arcTo = (PathNode.ArcTo) pathNode;
                                        pathNode2 = pathNode;
                                        FlutterError(path, isEnabledMessageCompanion3, colorUtilsCompanion2, arcTo.getFlutterError(), arcTo.getIsEnabledMessage(), arcTo.getIsEnabledMessageCompanion(), arcTo.getToggleMessageCompanion(), arcTo.getWakelockPlusApiCompanion(), arcTo.getColorUtilsCompanion(), arcTo.getColorUtils());
                                        float flutterError3 = arcTo.getFlutterError();
                                        isEnabledMessage = arcTo.getIsEnabledMessage();
                                        f12 = flutterError3;
                                        isEnabledMessageCompanion3 = f12;
                                        colorUtilsCompanion2 = isEnabledMessage;
                                    } else {
                                        pathNode2 = pathNode;
                                    }
                                    f13 = f19;
                                    f14 = f20;
                                }
                                i3 = i + 1;
                                path2 = path;
                                size = i2;
                                pathNode3 = pathNode2;
                                f11 = f;
                                list2 = list;
                            }
                            pathNode2 = pathNode;
                            isEnabledMessageCompanion3 = flutterError2;
                            colorUtilsCompanion2 = colorUtils;
                            f = f11;
                            i = i3;
                            i2 = size;
                            f12 = colorUtilsCompanion;
                            i3 = i + 1;
                            path2 = path;
                            size = i2;
                            pathNode3 = pathNode2;
                            f11 = f;
                            list2 = list;
                        }
                        colorUtils = colorUtilsCompanion2 + flutterError;
                        flutterError2 = isEnabledMessageCompanion;
                        pathNode2 = pathNode;
                        isEnabledMessageCompanion3 = flutterError2;
                        colorUtilsCompanion2 = colorUtils;
                        f = f11;
                        i = i3;
                        i2 = size;
                        f12 = colorUtilsCompanion;
                        i3 = i + 1;
                        path2 = path;
                        size = i2;
                        pathNode3 = pathNode2;
                        f11 = f;
                        list2 = list;
                    }
                    colorUtilsCompanion2 += isEnabledMessageCompanion2;
                    f7 = f13;
                    f6 = f14;
                    colorUtils3 = isEnabledMessageCompanion3;
                    colorUtils2 = colorUtilsCompanion2;
                }
                float f21 = isEnabledMessage;
                f8 = f7;
                f9 = colorUtils3;
                f13 = f12;
                f10 = colorUtils2;
                f14 = f21;
            }
            isEnabledMessageCompanion3 = f9;
            colorUtilsCompanion2 = f10;
            pathNode2 = pathNode4;
            f12 = f13;
            f = f11;
            i = i3;
            i2 = size;
            f13 = f8;
            isEnabledMessage = f14;
            f14 = f6;
            i3 = i + 1;
            path2 = path;
            size = i2;
            pathNode3 = pathNode2;
            f11 = f;
            list2 = list;
        }
        return path;
    }

    private static final void FlutterError(Path path, double d, double d2, double d3, double d4, double d5, double d6, double d7, boolean z, boolean z2) {
        double d8;
        double d9;
        double d10 = d;
        double d11 = d5;
        double d12 = d6;
        while (true) {
            double d13 = (d7 / 180.0d) * 3.141592653589793d;
            double dCos = Math.cos(d13);
            double dSin = Math.sin(d13);
            double d14 = ((d10 * dCos) + (d2 * dSin)) / d11;
            double d15 = (((-d10) * dSin) + (d2 * dCos)) / d12;
            double d16 = ((d3 * dCos) + (d4 * dSin)) / d11;
            double d17 = (((-d3) * dSin) + (d4 * dCos)) / d12;
            double d18 = d14 - d16;
            double d19 = d15 - d17;
            double d20 = (d14 + d16) / 2.0d;
            double d21 = (d15 + d17) / 2.0d;
            double d22 = (d18 * d18) + (d19 * d19);
            if (d22 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                return;
            }
            double d23 = (1.0d / d22) - 0.25d;
            if (d23 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                double dSqrt = (float) (Math.sqrt(d22) / 1.99999d);
                d11 *= dSqrt;
                d12 *= dSqrt;
                d10 = d;
            } else {
                double dSqrt2 = Math.sqrt(d23);
                double d24 = d18 * dSqrt2;
                double d25 = dSqrt2 * d19;
                if (z == z2) {
                    d8 = d20 - d25;
                    d9 = d21 + d24;
                } else {
                    d8 = d20 + d25;
                    d9 = d21 - d24;
                }
                double dAtan2 = Math.atan2(d15 - d9, d14 - d8);
                double dAtan22 = Math.atan2(d17 - d9, d16 - d8) - dAtan2;
                if (z2 != (dAtan22 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
                    dAtan22 = dAtan22 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
                }
                double d26 = d8 * d11;
                double d27 = d9 * d12;
                double d28 = (d26 * dCos) - (d27 * dSin);
                double d29 = (d26 * dSin) + (d27 * dCos);
                int iCeil = (int) Math.ceil(Math.abs((dAtan22 * 4.0d) / 3.141592653589793d));
                double dCos2 = Math.cos(d13);
                double dSin2 = Math.sin(d13);
                double dCos3 = Math.cos(dAtan2);
                double dSin3 = Math.sin(dAtan2);
                double d30 = d28;
                double d31 = -d11;
                double d32 = d31 * dCos2;
                double d33 = d12 * dSin2;
                double d34 = d31 * dSin2;
                double d35 = d12 * dCos2;
                double d36 = dAtan22 / ((double) iCeil);
                double d37 = (dSin3 * d34) + (dCos3 * d35);
                double d38 = (dSin3 * d32) - (dCos3 * d33);
                double d39 = d2;
                double d40 = d37;
                double d41 = d38;
                int i = 0;
                double d42 = d;
                double d43 = dAtan2;
                while (i < iCeil) {
                    double d44 = d43 + d36;
                    double dSin4 = Math.sin(d44);
                    double dCos4 = Math.cos(d44);
                    double d45 = d30;
                    double d46 = d36;
                    double d47 = (d45 + ((d11 * dCos2) * dCos4)) - (d33 * dSin4);
                    int i2 = iCeil;
                    double d48 = d29 + (d11 * dSin2 * dCos4) + (d35 * dSin4);
                    double d49 = (d32 * dSin4) - (d33 * dCos4);
                    double d50 = (dSin4 * d34) + (dCos4 * d35);
                    double d51 = d44 - d43;
                    double dTan = Math.tan(d51 / 2.0d);
                    double dSin5 = (Math.sin(d51) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
                    path.ColorUtilsCompanion((float) (d42 + (d41 * dSin5)), (float) (d39 + (d40 * dSin5)), (float) (d47 - (dSin5 * d49)), (float) (d48 - (dSin5 * d50)), (float) d47, (float) d48);
                    i++;
                    d35 = d35;
                    d42 = d47;
                    d39 = d48;
                    d43 = d44;
                    d40 = d50;
                    d41 = d49;
                    iCeil = i2;
                    d36 = d46;
                    d11 = d11;
                    d30 = d45;
                }
                return;
            }
        }
    }
}
