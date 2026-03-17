package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaceKt;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.UnsignedKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087@\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\n\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\n\u0010\bJ\u0010\u0010\u000b\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u0018\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\fø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\bR\u0011\u0010\n\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\bR\u0011\u0010\u0018\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0019\u0010\bR\u0011\u0010\u0007\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000b\u0010\u001b\u0088\u0001\u001d\u0092\u0001\u00020\u0002\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/Color;", "", "Lkotlin/ULong;", "p0", "ToggleMessageCompanion", "(J)J", "", "ColorUtils", "(J)F", "IsEnabledMessage", "FlutterError", "IsEnabledMessageCompanion", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "(JLandroidx/compose/ui/graphics/colorspace/ColorSpace;)J", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "(J)I", "", "WakelockPlusApiCompanioncodec2", "(J)Ljava/lang/String;", "ToggleMessage", "Messages_gKt", "WakelockPlusApi", "(J)Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "ArtificialStackFrames", "J", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class Color {
    private static final long WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final long Messages_gKt;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long IsEnabledMessage = ColorKt.IsEnabledMessageCompanion(4278190080L);
    private static final long FlutterError = ColorKt.IsEnabledMessageCompanion(4282664004L);
    private static final long WakelockPlusApi = ColorKt.IsEnabledMessageCompanion(4287137928L);
    private static final long ToggleMessageCompanion = ColorKt.IsEnabledMessageCompanion(4291611852L);
    private static final long ArtificialStackFrames = ColorKt.IsEnabledMessageCompanion(KeyboardMap.kValueMask);
    private static final long WakelockPlusApiCompanion = ColorKt.IsEnabledMessageCompanion(4294901760L);
    private static final long ToggleMessage = ColorKt.IsEnabledMessageCompanion(4278255360L);
    private static final long ColorUtilsCompanion = ColorKt.IsEnabledMessageCompanion(4278190335L);
    private static final long WakelockPlusApiCompanionExternalSyntheticLambda0 = ColorKt.IsEnabledMessageCompanion(4294967040L);
    private static final long ColorUtils = ColorKt.IsEnabledMessageCompanion(4278255615L);
    private static final long Messages_gKt = ColorKt.IsEnabledMessageCompanion(4294902015L);
    private static final long WakelockPlusApiCompanionExternalSyntheticLambda1 = ColorKt.FlutterError(0);

    public static long ToggleMessageCompanion(long j) {
        return j;
    }

    private /* synthetic */ Color(long j) {
        this.Messages_gKt = j;
    }

    public static final ColorSpace WakelockPlusApi(long j) {
        ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
        return ColorSpaces.WakelockPlusApi()[(int) ULong.m2050constructorimpl(j & 63)];
    }

    public static final float ArtificialStackFrames(long j) {
        if (ULong.m2050constructorimpl(63 & j) == 0) {
            return ((float) UnsignedKt.ulongToDouble(ULong.m2050constructorimpl(ULong.m2050constructorimpl(j >>> 48) & 255))) / 255.0f;
        }
        return Float16.ColorUtils(Float16.IsEnabledMessageCompanion((short) ULong.m2050constructorimpl(ULong.m2050constructorimpl(j >>> 48) & 65535)));
    }

    public static final float WakelockPlusApiCompanion(long j) {
        if (ULong.m2050constructorimpl(63 & j) == 0) {
            return ((float) UnsignedKt.ulongToDouble(ULong.m2050constructorimpl(ULong.m2050constructorimpl(j >>> 40) & 255))) / 255.0f;
        }
        return Float16.ColorUtils(Float16.IsEnabledMessageCompanion((short) ULong.m2050constructorimpl(ULong.m2050constructorimpl(j >>> 32) & 65535)));
    }

    public static final float Messages_gKt(long j) {
        if (ULong.m2050constructorimpl(63 & j) == 0) {
            return ((float) UnsignedKt.ulongToDouble(ULong.m2050constructorimpl(ULong.m2050constructorimpl(j >>> 32) & 255))) / 255.0f;
        }
        return Float16.ColorUtils(Float16.IsEnabledMessageCompanion((short) ULong.m2050constructorimpl(ULong.m2050constructorimpl(j >>> 16) & 65535)));
    }

    public static final float ToggleMessage(long j) {
        float fUlongToDouble;
        float f;
        if (ULong.m2050constructorimpl(63 & j) == 0) {
            fUlongToDouble = (float) UnsignedKt.ulongToDouble(ULong.m2050constructorimpl(ULong.m2050constructorimpl(j >>> 56) & 255));
            f = 255.0f;
        } else {
            fUlongToDouble = (float) UnsignedKt.ulongToDouble(ULong.m2050constructorimpl(ULong.m2050constructorimpl(j >>> 6) & 1023));
            f = 1023.0f;
        }
        return fUlongToDouble / f;
    }

    public static final float ColorUtils(long j) {
        return ArtificialStackFrames(j);
    }

    public static final float IsEnabledMessage(long j) {
        return WakelockPlusApiCompanion(j);
    }

    public static final float FlutterError(long j) {
        return Messages_gKt(j);
    }

    public static final float IsEnabledMessageCompanion(long j) {
        return ToggleMessage(j);
    }

    public static /* synthetic */ long FlutterError(long j, float f) {
        float fArtificialStackFrames = ArtificialStackFrames(j);
        float fWakelockPlusApiCompanion = WakelockPlusApiCompanion(j);
        float fMessages_gKt = Messages_gKt(j);
        ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
        return ColorKt.IsEnabledMessage(fArtificialStackFrames, fWakelockPlusApiCompanion, fMessages_gKt, f, ColorSpaces.WakelockPlusApi()[(int) ULong.m2050constructorimpl(j & 63)]);
    }

    public final String toString() {
        return WakelockPlusApiCompanioncodec2(this.Messages_gKt);
    }

    public static String WakelockPlusApiCompanioncodec2(long j) {
        StringBuilder sb = new StringBuilder("Color(");
        sb.append(ArtificialStackFrames(j));
        sb.append(", ");
        sb.append(WakelockPlusApiCompanion(j));
        sb.append(", ");
        sb.append(Messages_gKt(j));
        sb.append(", ");
        sb.append(ToggleMessage(j));
        sb.append(", ");
        ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
        sb.append(ColorSpaces.WakelockPlusApi()[(int) ULong.m2050constructorimpl(j & 63)].getColorUtilsCompanion());
        sb.append(')');
        return sb.toString();
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0017\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0017\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u001d\u0010\u000f\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\t\u0010\bR\u001d\u0010\f\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\u0013\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\u0015\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/Color$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "IsEnabledMessage", "J", "IsEnabledMessageCompanion", "()J", "ColorUtilsCompanion", "ColorUtils", "FlutterError", "WakelockPlusApi", "ToggleMessage", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Messages_gKt", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ArtificialStackFrames", "WakelockPlusApiCodec"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static long IsEnabledMessageCompanion() {
            return Color.IsEnabledMessage;
        }

        public static long Messages_gKt() {
            return Color.ArtificialStackFrames;
        }

        public static long ColorUtilsCompanion() {
            return Color.WakelockPlusApiCompanion;
        }

        public static long ColorUtils() {
            return Color.ColorUtilsCompanion;
        }

        public static long IsEnabledMessage() {
            return Color.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }

        public static long FlutterError() {
            return Color.WakelockPlusApiCompanioncodec2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
        WakelockPlusApiCompanioncodec2 = ColorKt.IsEnabledMessage(0.0f, 0.0f, 0.0f, 0.0f, ColorSpaces.ICustomTabsCallbackStubProxy());
    }

    public static final long ColorUtils(long j, ColorSpace colorSpace) {
        ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
        ColorSpace colorSpace2 = ColorSpaces.WakelockPlusApi()[(int) ULong.m2050constructorimpl(63 & j)];
        return Intrinsics.areEqual(colorSpace, colorSpace2) ? j : ColorSpaceKt.ColorUtilsCompanion(colorSpace2, colorSpace).ColorUtilsCompanion(ArtificialStackFrames(j), WakelockPlusApiCompanion(j), Messages_gKt(j), ToggleMessage(j));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Color) && this.Messages_gKt == ((Color) obj).Messages_gKt;
    }

    public final int hashCode() {
        return ULong.m2062hashCodeimpl(this.Messages_gKt);
    }

    public static int WakelockPlusApiCompanionExternalSyntheticLambda0(long j) {
        return ULong.m2062hashCodeimpl(j);
    }

    public static final boolean ColorUtils(long j, long j2) {
        return ULong.m2057equalsimpl0(j, j2);
    }

    public static final /* synthetic */ Color ColorUtilsCompanion(long j) {
        return new Color(j);
    }
}
