package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.colorspace.ColorModel;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.util.MathHelpersKt;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u001a5\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000f\u001a(\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001c\u0010\u000b\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u0012\u001a\u0014\u0010\u0010\u001a\u00020\u0000*\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0013\u001a\u0014\u0010\u000b\u001a\u00020\n*\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"", "p0", "p1", "p2", "p3", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "p4", "Landroidx/compose/ui/graphics/Color;", "IsEnabledMessage", "(FFFFLandroidx/compose/ui/graphics/colorspace/ColorSpace;)J", "", "FlutterError", "(I)J", "", "IsEnabledMessageCompanion", "(J)J", "ColorUtils", "(JJF)J", "(JJ)J", "(J)F", "(J)I"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ColorKt {
    public static final long IsEnabledMessage(float f, float f2, float f3, float f4, ColorSpace colorSpace) {
        float fIsEnabledMessage = colorSpace.IsEnabledMessage(0);
        if (f <= colorSpace.FlutterError(0) && fIsEnabledMessage <= f) {
            float fIsEnabledMessage2 = colorSpace.IsEnabledMessage(1);
            if (f2 <= colorSpace.FlutterError(1) && fIsEnabledMessage2 <= f2) {
                float fIsEnabledMessage3 = colorSpace.IsEnabledMessage(2);
                if (f3 <= colorSpace.FlutterError(2) && fIsEnabledMessage3 <= f3 && 0.0f <= f4 && f4 <= 1.0f) {
                    if (colorSpace.getIsEnabledMessage()) {
                        return Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(ULong.m2050constructorimpl((((((int) ((f * 255.0f) + 0.5f)) << 16) | (((int) ((f4 * 255.0f) + 0.5f)) << 24)) | (((int) ((f2 * 255.0f) + 0.5f)) << 8)) | ((int) ((f3 * 255.0f) + 0.5f))) & KeyboardMap.kValueMask) << 32));
                    }
                    if (ColorModel.IsEnabledMessage(colorSpace.IsEnabledMessageCompanion) != 3) {
                        throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components".toString());
                    }
                    int iFlutterError = colorSpace.getColorUtils();
                    if (iFlutterError == -1) {
                        throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces".toString());
                    }
                    short sIsEnabledMessage = Float16.IsEnabledMessage(f);
                    return Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(ULong.m2050constructorimpl(ULong.m2050constructorimpl(ULong.m2050constructorimpl(ULong.m2050constructorimpl(ULong.m2050constructorimpl(Float16.IsEnabledMessage(f2)) & 65535) << 32) | ULong.m2050constructorimpl(ULong.m2050constructorimpl(ULong.m2050constructorimpl(sIsEnabledMessage) & 65535) << 48)) | ULong.m2050constructorimpl(ULong.m2050constructorimpl(ULong.m2050constructorimpl(Float16.IsEnabledMessage(f3)) & 65535) << 16)) | ULong.m2050constructorimpl(ULong.m2050constructorimpl(ULong.m2050constructorimpl((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6)) | ULong.m2050constructorimpl(ULong.m2050constructorimpl(iFlutterError) & 63)));
                }
            }
        }
        StringBuilder sb = new StringBuilder("red = ");
        sb.append(f);
        sb.append(", green = ");
        sb.append(f2);
        sb.append(", blue = ");
        sb.append(f3);
        sb.append(", alpha = ");
        sb.append(f4);
        sb.append(" outside the range for ");
        sb.append(colorSpace);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static final long FlutterError(int i) {
        return Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(i) << 32));
    }

    public static final long IsEnabledMessageCompanion(long j) {
        return Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(ULong.m2050constructorimpl(j) & KeyboardMap.kValueMask) << 32));
    }

    public static final long ColorUtils(long j, long j2, float f) {
        ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
        ColorSpace colorSpace_CREATION = ColorSpaces._CREATION();
        long jColorUtils = Color.ColorUtils(j, colorSpace_CREATION);
        long jColorUtils2 = Color.ColorUtils(j2, colorSpace_CREATION);
        float fToggleMessage = Color.ToggleMessage(jColorUtils);
        float fArtificialStackFrames = Color.ArtificialStackFrames(jColorUtils);
        float fWakelockPlusApiCompanion = Color.WakelockPlusApiCompanion(jColorUtils);
        float fMessages_gKt = Color.Messages_gKt(jColorUtils);
        float fToggleMessage2 = Color.ToggleMessage(jColorUtils2);
        float fArtificialStackFrames2 = Color.ArtificialStackFrames(jColorUtils2);
        float fWakelockPlusApiCompanion2 = Color.WakelockPlusApiCompanion(jColorUtils2);
        float fMessages_gKt2 = Color.Messages_gKt(jColorUtils2);
        return Color.ColorUtils(IsEnabledMessage(MathHelpersKt.FlutterError(fArtificialStackFrames, fArtificialStackFrames2, f), MathHelpersKt.FlutterError(fWakelockPlusApiCompanion, fWakelockPlusApiCompanion2, f), MathHelpersKt.FlutterError(fMessages_gKt, fMessages_gKt2, f), MathHelpersKt.FlutterError(fToggleMessage, fToggleMessage2, f), colorSpace_CREATION), Color.WakelockPlusApi(j2));
    }

    public static final long FlutterError(long j, long j2) {
        long jColorUtils = Color.ColorUtils(j, Color.WakelockPlusApi(j2));
        float fToggleMessage = Color.ToggleMessage(j2);
        float fToggleMessage2 = Color.ToggleMessage(jColorUtils);
        float f = 1.0f - fToggleMessage2;
        float f2 = (fToggleMessage * f) + fToggleMessage2;
        return IsEnabledMessage(f2 == 0.0f ? 0.0f : ((Color.ArtificialStackFrames(jColorUtils) * fToggleMessage2) + ((Color.ArtificialStackFrames(j2) * fToggleMessage) * f)) / f2, f2 == 0.0f ? 0.0f : ((Color.WakelockPlusApiCompanion(jColorUtils) * fToggleMessage2) + ((Color.WakelockPlusApiCompanion(j2) * fToggleMessage) * f)) / f2, f2 != 0.0f ? ((Color.Messages_gKt(jColorUtils) * fToggleMessage2) + ((Color.Messages_gKt(j2) * fToggleMessage) * f)) / f2 : 0.0f, f2, Color.WakelockPlusApi(j2));
    }

    public static final float ColorUtils(long j) {
        ColorSpace colorSpaceWakelockPlusApi = Color.WakelockPlusApi(j);
        long jColorUtils = colorSpaceWakelockPlusApi.getIsEnabledMessageCompanion();
        ColorModel.Companion companion = ColorModel.INSTANCE;
        if (!ColorModel.FlutterError(jColorUtils, ColorModel.Companion.ColorUtilsCompanion())) {
            StringBuilder sb = new StringBuilder("The specified color must be encoded in an RGB color space. The supplied color space is ");
            sb.append((Object) ColorModel.ColorUtils(colorSpaceWakelockPlusApi.getIsEnabledMessageCompanion()));
            throw new IllegalArgumentException(sb.toString().toString());
        }
        Intrinsics.checkNotNull(colorSpaceWakelockPlusApi, "");
        DoubleFunction doubleFunctionWakelockPlusApiCompanion = ((Rgb) colorSpaceWakelockPlusApi).getFlutterError();
        float fColorUtils = (float) ((doubleFunctionWakelockPlusApiCompanion.ColorUtils(Color.ArtificialStackFrames(j)) * 0.2126d) + (doubleFunctionWakelockPlusApiCompanion.ColorUtils(Color.WakelockPlusApiCompanion(j)) * 0.7152d) + (doubleFunctionWakelockPlusApiCompanion.ColorUtils(Color.Messages_gKt(j)) * 0.0722d));
        float f = 0.0f;
        if (fColorUtils > 0.0f) {
            f = 1.0f;
            if (fColorUtils < 1.0f) {
                return fColorUtils;
            }
        }
        return f;
    }

    public static final int FlutterError(long j) {
        ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
        return (int) ULong.m2050constructorimpl(Color.ColorUtils(j, ColorSpaces.ICustomTabsCallback()) >>> 32);
    }
}
