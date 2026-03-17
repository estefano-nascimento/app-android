package androidx.compose.ui.graphics;

import android.graphics.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.graphics.colorspace.TransferParameters;
import androidx.compose.ui.platform.RenderNodeApi29$$ExternalSyntheticApiModelOutline0;
import java.util.function.DoubleUnaryOperator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/graphics/ColorSpaceVerificationHelper;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "Landroid/graphics/ColorSpace;", "eR_", "(Landroidx/compose/ui/graphics/colorspace/ColorSpace;)Landroid/graphics/ColorSpace;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ColorSpaceVerificationHelper {
    public static final ColorSpaceVerificationHelper INSTANCE = new ColorSpaceVerificationHelper();

    private ColorSpaceVerificationHelper() {
    }

    @JvmStatic
    public static final ColorSpace eR_(androidx.compose.ui.graphics.colorspace.ColorSpace colorSpace) {
        ColorSpace.Rgb.TransferParameters transferParametersFf_;
        ColorSpace.Rgb rgbFh_;
        ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
        if (!Intrinsics.areEqual(colorSpace, ColorSpaces.ICustomTabsCallback())) {
            ColorSpaces colorSpaces2 = ColorSpaces.INSTANCE;
            if (!Intrinsics.areEqual(colorSpace, ColorSpaces.ColorUtils())) {
                ColorSpaces colorSpaces3 = ColorSpaces.INSTANCE;
                if (!Intrinsics.areEqual(colorSpace, ColorSpaces.ColorUtilsCompanion())) {
                    ColorSpaces colorSpaces4 = ColorSpaces.INSTANCE;
                    if (!Intrinsics.areEqual(colorSpace, ColorSpaces.IsEnabledMessage())) {
                        ColorSpaces colorSpaces5 = ColorSpaces.INSTANCE;
                        if (!Intrinsics.areEqual(colorSpace, ColorSpaces.FlutterError())) {
                            ColorSpaces colorSpaces6 = ColorSpaces.INSTANCE;
                            if (!Intrinsics.areEqual(colorSpace, ColorSpaces.IsEnabledMessageCompanion())) {
                                ColorSpaces colorSpaces7 = ColorSpaces.INSTANCE;
                                if (!Intrinsics.areEqual(colorSpace, ColorSpaces.Messages_gKt())) {
                                    ColorSpaces colorSpaces8 = ColorSpaces.INSTANCE;
                                    if (!Intrinsics.areEqual(colorSpace, ColorSpaces.ToggleMessage())) {
                                        ColorSpaces colorSpaces9 = ColorSpaces.INSTANCE;
                                        if (!Intrinsics.areEqual(colorSpace, ColorSpaces.WakelockPlusApiCompanion())) {
                                            ColorSpaces colorSpaces10 = ColorSpaces.INSTANCE;
                                            if (!Intrinsics.areEqual(colorSpace, ColorSpaces.ToggleMessageCompanion())) {
                                                ColorSpaces colorSpaces11 = ColorSpaces.INSTANCE;
                                                if (!Intrinsics.areEqual(colorSpace, ColorSpaces.WakelockPlusApiCompanionExternalSyntheticLambda1())) {
                                                    ColorSpaces colorSpaces12 = ColorSpaces.INSTANCE;
                                                    if (!Intrinsics.areEqual(colorSpace, ColorSpaces.WakelockPlusApiCodec())) {
                                                        ColorSpaces colorSpaces13 = ColorSpaces.INSTANCE;
                                                        if (!Intrinsics.areEqual(colorSpace, ColorSpaces.WakelockPlusApiCompanioncodec2())) {
                                                            ColorSpaces colorSpaces14 = ColorSpaces.INSTANCE;
                                                            if (!Intrinsics.areEqual(colorSpace, ColorSpaces.WakelockPlusApiCompanionExternalSyntheticLambda0())) {
                                                                ColorSpaces colorSpaces15 = ColorSpaces.INSTANCE;
                                                                if (!Intrinsics.areEqual(colorSpace, ColorSpaces._BOUNDARY())) {
                                                                    ColorSpaces colorSpaces16 = ColorSpaces.INSTANCE;
                                                                    if (!Intrinsics.areEqual(colorSpace, ColorSpaces.CoroutineDebuggingKt())) {
                                                                        if (colorSpace instanceof Rgb) {
                                                                            Rgb rgb = (Rgb) colorSpace;
                                                                            float[] fArrIsEnabledMessage = rgb.getArtificialStackFrames().IsEnabledMessage();
                                                                            TransferParameters transferParametersWakelockPlusApiCodec = rgb.getWakelockPlusApiCompanionExternalSyntheticLambda1();
                                                                            if (transferParametersWakelockPlusApiCodec != null) {
                                                                                RenderNodeApi29$$ExternalSyntheticApiModelOutline0.ColorUtils();
                                                                                transferParametersFf_ = RenderNodeApi29$$ExternalSyntheticApiModelOutline0.ff_(transferParametersWakelockPlusApiCodec.getColorUtils(), transferParametersWakelockPlusApiCodec.getIsEnabledMessageCompanion(), transferParametersWakelockPlusApiCodec.getIsEnabledMessage(), transferParametersWakelockPlusApiCodec.getColorUtilsCompanion(), transferParametersWakelockPlusApiCodec.getFlutterError(), transferParametersWakelockPlusApiCodec.getMessages_gKt(), transferParametersWakelockPlusApiCodec.getToggleMessage());
                                                                            } else {
                                                                                transferParametersFf_ = null;
                                                                            }
                                                                            if (transferParametersFf_ != null) {
                                                                                Api26Bitmap$$ExternalSyntheticApiModelOutline0.ICustomTabsCallback();
                                                                                rgbFh_ = RenderNodeApi29$$ExternalSyntheticApiModelOutline0.fg_(colorSpace.getColorUtilsCompanion(), rgb.getWakelockPlusApiCompanioncodec2(), fArrIsEnabledMessage, transferParametersFf_);
                                                                            } else {
                                                                                Api26Bitmap$$ExternalSyntheticApiModelOutline0.ICustomTabsCallback();
                                                                                String colorUtilsCompanion = colorSpace.getColorUtilsCompanion();
                                                                                float[] fArrWakelockPlusApiCompanionExternalSyntheticLambda0 = rgb.getWakelockPlusApiCompanioncodec2();
                                                                                final Function1<Double, Double> function1Messages_gKt = rgb.Messages_gKt();
                                                                                DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: androidx.compose.ui.graphics.ColorSpaceVerificationHelper$$ExternalSyntheticLambda45
                                                                                    @Override // java.util.function.DoubleUnaryOperator
                                                                                    public final double applyAsDouble(double d) {
                                                                                        return ((Number) function1Messages_gKt.invoke(Double.valueOf(d))).doubleValue();
                                                                                    }
                                                                                };
                                                                                final Function1<Double, Double> function1ColorUtilsCompanion = rgb.ColorUtilsCompanion();
                                                                                rgbFh_ = RenderNodeApi29$$ExternalSyntheticApiModelOutline0.fh_(colorUtilsCompanion, fArrWakelockPlusApiCompanionExternalSyntheticLambda0, fArrIsEnabledMessage, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: androidx.compose.ui.graphics.ColorSpaceVerificationHelper$$ExternalSyntheticLambda46
                                                                                    @Override // java.util.function.DoubleUnaryOperator
                                                                                    public final double applyAsDouble(double d) {
                                                                                        return ((Number) function1ColorUtilsCompanion.invoke(Double.valueOf(d))).doubleValue();
                                                                                    }
                                                                                }, colorSpace.IsEnabledMessage(0), colorSpace.FlutterError(0));
                                                                            }
                                                                            return RenderNodeApi29$$ExternalSyntheticApiModelOutline0.fj_(rgbFh_);
                                                                        }
                                                                    } else {
                                                                        return ColorSpace.get(ColorSpace.Named.SMPTE_C);
                                                                    }
                                                                } else {
                                                                    return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
                                                                }
                                                            } else {
                                                                return ColorSpace.get(ColorSpace.Named.NTSC_1953);
                                                            }
                                                        } else {
                                                            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
                                                        }
                                                    } else {
                                                        return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
                                                    }
                                                } else {
                                                    return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
                                                }
                                            } else {
                                                return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
                                            }
                                        } else {
                                            return ColorSpace.get(ColorSpace.Named.DCI_P3);
                                        }
                                    } else {
                                        return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
                                    }
                                } else {
                                    return ColorSpace.get(ColorSpace.Named.CIE_LAB);
                                }
                            } else {
                                return ColorSpace.get(ColorSpace.Named.BT709);
                            }
                        } else {
                            return ColorSpace.get(ColorSpace.Named.BT2020);
                        }
                    } else {
                        return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
                    }
                } else {
                    return ColorSpace.get(ColorSpace.Named.ACESCG);
                }
            } else {
                return ColorSpace.get(ColorSpace.Named.ACES);
            }
        }
        return ColorSpace.get(ColorSpace.Named.SRGB);
    }
}
