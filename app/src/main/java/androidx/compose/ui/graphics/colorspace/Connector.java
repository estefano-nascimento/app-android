package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.colorspace.Adaptation;
import androidx.compose.ui.graphics.colorspace.ColorModel;
import androidx.compose.ui.graphics.colorspace.RenderIntent;
import io.flutter.embedding.android.KeyboardMap;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001f B!\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB;\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ2\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000eH\u0010ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0018\u001a\u00020\u00058\u0006X\u0087\u0004ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0013R\u0014\u0010\u001e\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Connector;", "", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "p0", "p1", "Landroidx/compose/ui/graphics/colorspace/RenderIntent;", "p2", "<init>", "(Landroidx/compose/ui/graphics/colorspace/ColorSpace;Landroidx/compose/ui/graphics/colorspace/ColorSpace;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "p3", "p4", "", "p5", "(Landroidx/compose/ui/graphics/colorspace/ColorSpace;Landroidx/compose/ui/graphics/colorspace/ColorSpace;Landroidx/compose/ui/graphics/colorspace/ColorSpace;Landroidx/compose/ui/graphics/colorspace/ColorSpace;I[FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Landroidx/compose/ui/graphics/Color;", "ColorUtilsCompanion", "(FFFF)J", "IsEnabledMessageCompanion", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "IsEnabledMessage", "()Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "ColorUtils", "I", "FlutterError", "WakelockPlusApiCompanion", "ToggleMessage", "[F", "ToggleMessageCompanion", "WakelockPlusApi", "Messages_gKt", "Companion", "RgbConnector"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class Connector {
    private static final Connector ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Connector FlutterError;
    private static final Connector IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ColorSpace ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final float[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final ColorSpace IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final ColorSpace Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final ColorSpace IsEnabledMessageCompanion;

    private Connector(ColorSpace colorSpace, ColorSpace colorSpace2, ColorSpace colorSpace3, ColorSpace colorSpace4, int i, float[] fArr) {
        this.IsEnabledMessageCompanion = colorSpace;
        this.ColorUtils = colorSpace2;
        this.Messages_gKt = colorSpace3;
        this.IsEnabledMessage = colorSpace4;
        this.FlutterError = i;
        this.ColorUtilsCompanion = fArr;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private Connector(ColorSpace colorSpace, ColorSpace colorSpace2, int i) {
        ColorSpace colorSpaceColorUtilsCompanion;
        ColorSpace colorSpaceColorUtilsCompanion2;
        long isEnabledMessageCompanion = colorSpace.getIsEnabledMessageCompanion();
        ColorModel.Companion companion = ColorModel.INSTANCE;
        if (ColorModel.FlutterError(isEnabledMessageCompanion, ColorModel.Companion.ColorUtilsCompanion())) {
            Illuminant illuminant = Illuminant.INSTANCE;
            colorSpaceColorUtilsCompanion = ColorSpaceKt.ColorUtilsCompanion(colorSpace, Illuminant.ColorUtilsCompanion());
        } else {
            colorSpaceColorUtilsCompanion = colorSpace;
        }
        long isEnabledMessageCompanion2 = colorSpace2.getIsEnabledMessageCompanion();
        ColorModel.Companion companion2 = ColorModel.INSTANCE;
        if (ColorModel.FlutterError(isEnabledMessageCompanion2, ColorModel.Companion.ColorUtilsCompanion())) {
            Illuminant illuminant2 = Illuminant.INSTANCE;
            colorSpaceColorUtilsCompanion2 = ColorSpaceKt.ColorUtilsCompanion(colorSpace2, Illuminant.ColorUtilsCompanion());
        } else {
            colorSpaceColorUtilsCompanion2 = colorSpace2;
        }
        this(colorSpace, colorSpace2, colorSpaceColorUtilsCompanion, colorSpaceColorUtilsCompanion2, i, Companion.ColorUtilsCompanion(colorSpace, colorSpace2, i), null);
    }

    public long ColorUtilsCompanion(float p0, float p1, float p2, float p3) {
        long jIsEnabledMessageCompanion = this.Messages_gKt.IsEnabledMessageCompanion(p0, p1, p2);
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jIsEnabledMessageCompanion >> 32));
        FloatCompanionObject floatCompanionObject2 = FloatCompanionObject.INSTANCE;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jIsEnabledMessageCompanion & KeyboardMap.kValueMask));
        float fIsEnabledMessage = this.Messages_gKt.IsEnabledMessage(p0, p1, p2);
        float[] fArr = this.ColorUtilsCompanion;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fIsEnabledMessage *= fArr[2];
        }
        float f = fIntBitsToFloat2;
        float f2 = fIntBitsToFloat;
        return this.IsEnabledMessage.IsEnabledMessage(f2, f, fIsEnabledMessage, p3, this.ColorUtils);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ2\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0010ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Connector$RgbConnector;", "Landroidx/compose/ui/graphics/colorspace/Connector;", "Landroidx/compose/ui/graphics/colorspace/Rgb;", "p0", "p1", "Landroidx/compose/ui/graphics/colorspace/RenderIntent;", "p2", "<init>", "(Landroidx/compose/ui/graphics/colorspace/Rgb;Landroidx/compose/ui/graphics/colorspace/Rgb;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "p3", "Landroidx/compose/ui/graphics/Color;", "ColorUtilsCompanion", "(FFFF)J", "IsEnabledMessageCompanion", "Landroidx/compose/ui/graphics/colorspace/Rgb;", "ColorUtils", "IsEnabledMessage", "", "FlutterError", "[F"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class RgbConnector extends Connector {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final Rgb IsEnabledMessage;
        private final float[] FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Rgb ColorUtilsCompanion;

        /* JADX WARN: Illegal instructions before constructor call */
        private RgbConnector(Rgb rgb, Rgb rgb2, int i) {
            float[] fArrIsEnabledMessage;
            Rgb rgb3 = rgb;
            Rgb rgb4 = rgb2;
            super(rgb3, rgb4, rgb3, rgb4, i, null, null);
            this.IsEnabledMessage = rgb;
            this.ColorUtilsCompanion = rgb2;
            if (ColorSpaceKt.IsEnabledMessage(rgb.getArtificialStackFrames(), rgb2.getArtificialStackFrames())) {
                fArrIsEnabledMessage = ColorSpaceKt.IsEnabledMessage(rgb2.getColorUtilsCompanion(), rgb.getWakelockPlusApiCompanionExternalSyntheticLambda0());
            } else {
                float[] wakelockPlusApiCompanionExternalSyntheticLambda0 = rgb.getWakelockPlusApiCompanionExternalSyntheticLambda0();
                float[] colorUtilsCompanion = rgb2.getColorUtilsCompanion();
                float[] fArrIsEnabledMessage2 = rgb.getArtificialStackFrames().IsEnabledMessage();
                float[] fArrIsEnabledMessage3 = rgb2.getArtificialStackFrames().IsEnabledMessage();
                WhitePoint artificialStackFrames = rgb.getArtificialStackFrames();
                Illuminant illuminant = Illuminant.INSTANCE;
                if (!ColorSpaceKt.IsEnabledMessage(artificialStackFrames, Illuminant.ColorUtilsCompanion())) {
                    Adaptation.Companion companion = Adaptation.INSTANCE;
                    float[] isEnabledMessage = Adaptation.Companion.ColorUtils().getIsEnabledMessage();
                    Illuminant illuminant2 = Illuminant.INSTANCE;
                    float[] fArrColorUtils = Illuminant.ColorUtils();
                    float[] fArrCopyOf = Arrays.copyOf(fArrColorUtils, fArrColorUtils.length);
                    Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "");
                    wakelockPlusApiCompanionExternalSyntheticLambda0 = ColorSpaceKt.IsEnabledMessage(ColorSpaceKt.ColorUtilsCompanion(isEnabledMessage, fArrIsEnabledMessage2, fArrCopyOf), rgb.getWakelockPlusApiCompanionExternalSyntheticLambda0());
                }
                WhitePoint artificialStackFrames2 = rgb2.getArtificialStackFrames();
                Illuminant illuminant3 = Illuminant.INSTANCE;
                if (!ColorSpaceKt.IsEnabledMessage(artificialStackFrames2, Illuminant.ColorUtilsCompanion())) {
                    Adaptation.Companion companion2 = Adaptation.INSTANCE;
                    float[] isEnabledMessage2 = Adaptation.Companion.ColorUtils().getIsEnabledMessage();
                    Illuminant illuminant4 = Illuminant.INSTANCE;
                    float[] fArrColorUtils2 = Illuminant.ColorUtils();
                    float[] fArrCopyOf2 = Arrays.copyOf(fArrColorUtils2, fArrColorUtils2.length);
                    Intrinsics.checkNotNullExpressionValue(fArrCopyOf2, "");
                    colorUtilsCompanion = ColorSpaceKt.FlutterError(ColorSpaceKt.IsEnabledMessage(ColorSpaceKt.ColorUtilsCompanion(isEnabledMessage2, fArrIsEnabledMessage3, fArrCopyOf2), rgb2.getWakelockPlusApiCompanionExternalSyntheticLambda0()));
                }
                RenderIntent.Companion companion3 = RenderIntent.INSTANCE;
                fArrIsEnabledMessage = ColorSpaceKt.IsEnabledMessage(colorUtilsCompanion, RenderIntent.IsEnabledMessageCompanion(i, RenderIntent.Companion.FlutterError()) ? ColorSpaceKt.ColorUtils(new float[]{fArrIsEnabledMessage2[0] / fArrIsEnabledMessage3[0], fArrIsEnabledMessage2[1] / fArrIsEnabledMessage3[1], fArrIsEnabledMessage2[2] / fArrIsEnabledMessage3[2]}, wakelockPlusApiCompanionExternalSyntheticLambda0) : wakelockPlusApiCompanionExternalSyntheticLambda0);
            }
            this.FlutterError = fArrIsEnabledMessage;
        }

        @Override // androidx.compose.ui.graphics.colorspace.Connector
        public final long ColorUtilsCompanion(float p0, float p1, float p2, float p3) {
            float fColorUtils = (float) this.IsEnabledMessage.getFlutterError().ColorUtils(p0);
            float fColorUtils2 = (float) this.IsEnabledMessage.getFlutterError().ColorUtils(p1);
            float fColorUtils3 = (float) this.IsEnabledMessage.getFlutterError().ColorUtils(p2);
            return ColorKt.IsEnabledMessage((float) this.ColorUtilsCompanion.getToggleMessage().ColorUtils(ColorSpaceKt.IsEnabledMessageCompanion(this.FlutterError, fColorUtils, fColorUtils2, fColorUtils3)), (float) this.ColorUtilsCompanion.getToggleMessage().ColorUtils(ColorSpaceKt.ColorUtils(this.FlutterError, fColorUtils, fColorUtils2, fColorUtils3)), (float) this.ColorUtilsCompanion.getToggleMessage().ColorUtils(ColorSpaceKt.ColorUtilsCompanion(this.FlutterError, fColorUtils, fColorUtils2, fColorUtils3)), p3, this.ColorUtilsCompanion);
        }

        public /* synthetic */ RgbConnector(Rgb rgb, Rgb rgb2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(rgb, rgb2, i);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00068\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u00068\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\u000bR\u001a\u0010\r\u001a\u00020\u00068\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\f\u0010\n\u001a\u0004\b\r\u0010\u000b"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Connector$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "p0", "Landroidx/compose/ui/graphics/colorspace/Connector;", "ColorUtils", "(Landroidx/compose/ui/graphics/colorspace/ColorSpace;)Landroidx/compose/ui/graphics/colorspace/Connector;", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/colorspace/Connector;", "()Landroidx/compose/ui/graphics/colorspace/Connector;", "FlutterError", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Connector ColorUtils(final ColorSpace p0) {
            RenderIntent.Companion companion = RenderIntent.INSTANCE;
            final int iIsEnabledMessage = RenderIntent.Companion.IsEnabledMessage();
            return new Connector(p0, iIsEnabledMessage) { // from class: androidx.compose.ui.graphics.colorspace.Connector$Companion$identity$1
                {
                    super(p0, p0, iIsEnabledMessage, null);
                }

                @Override // androidx.compose.ui.graphics.colorspace.Connector
                public final long ColorUtilsCompanion(float p02, float p1, float p2, float p3) {
                    return ColorKt.IsEnabledMessage(p02, p1, p2, p3, getColorUtils());
                }
            };
        }

        public static Connector IsEnabledMessageCompanion() {
            return Connector.IsEnabledMessage;
        }

        public static Connector IsEnabledMessage() {
            return Connector.FlutterError;
        }

        public static Connector ColorUtils() {
            return Connector.ColorUtilsCompanion;
        }

        public static final /* synthetic */ float[] ColorUtilsCompanion(ColorSpace colorSpace, ColorSpace colorSpace2, int i) {
            float[] fArrColorUtils;
            float[] fArrColorUtils2;
            RenderIntent.Companion companion = RenderIntent.INSTANCE;
            if (!RenderIntent.IsEnabledMessageCompanion(i, RenderIntent.Companion.FlutterError())) {
                return null;
            }
            long isEnabledMessageCompanion = colorSpace.getIsEnabledMessageCompanion();
            ColorModel.Companion companion2 = ColorModel.INSTANCE;
            boolean zFlutterError = ColorModel.FlutterError(isEnabledMessageCompanion, ColorModel.Companion.ColorUtilsCompanion());
            long isEnabledMessageCompanion2 = colorSpace2.getIsEnabledMessageCompanion();
            ColorModel.Companion companion3 = ColorModel.INSTANCE;
            boolean zFlutterError2 = ColorModel.FlutterError(isEnabledMessageCompanion2, ColorModel.Companion.ColorUtilsCompanion());
            if (zFlutterError && zFlutterError2) {
                return null;
            }
            if (!zFlutterError && !zFlutterError2) {
                return null;
            }
            if (!zFlutterError) {
                colorSpace = colorSpace2;
            }
            Intrinsics.checkNotNull(colorSpace, "");
            Rgb rgb = (Rgb) colorSpace;
            if (zFlutterError) {
                fArrColorUtils = rgb.getArtificialStackFrames().IsEnabledMessage();
            } else {
                Illuminant illuminant = Illuminant.INSTANCE;
                fArrColorUtils = Illuminant.ColorUtils();
            }
            if (zFlutterError2) {
                fArrColorUtils2 = rgb.getArtificialStackFrames().IsEnabledMessage();
            } else {
                Illuminant illuminant2 = Illuminant.INSTANCE;
                fArrColorUtils2 = Illuminant.ColorUtils();
            }
            return new float[]{fArrColorUtils[0] / fArrColorUtils2[0], fArrColorUtils[1] / fArrColorUtils2[1], fArrColorUtils[2] / fArrColorUtils2[2]};
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
        IsEnabledMessage = Companion.ColorUtils(ColorSpaces.ICustomTabsCallback());
        ColorSpaces colorSpaces2 = ColorSpaces.INSTANCE;
        Rgb rgbICustomTabsCallback = ColorSpaces.ICustomTabsCallback();
        ColorSpaces colorSpaces3 = ColorSpaces.INSTANCE;
        ColorSpace colorSpace_CREATION = ColorSpaces._CREATION();
        RenderIntent.Companion companion = RenderIntent.INSTANCE;
        FlutterError = new Connector(rgbICustomTabsCallback, colorSpace_CREATION, RenderIntent.Companion.IsEnabledMessageCompanion(), null);
        ColorSpaces colorSpaces4 = ColorSpaces.INSTANCE;
        ColorSpace colorSpace_CREATION2 = ColorSpaces._CREATION();
        ColorSpaces colorSpaces5 = ColorSpaces.INSTANCE;
        Rgb rgbICustomTabsCallback2 = ColorSpaces.ICustomTabsCallback();
        RenderIntent.Companion companion2 = RenderIntent.INSTANCE;
        ColorUtilsCompanion = new Connector(colorSpace_CREATION2, rgbICustomTabsCallback2, RenderIntent.Companion.IsEnabledMessageCompanion(), null);
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final ColorSpace getColorUtils() {
        return this.ColorUtils;
    }

    public /* synthetic */ Connector(ColorSpace colorSpace, ColorSpace colorSpace2, ColorSpace colorSpace3, ColorSpace colorSpace4, int i, float[] fArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(colorSpace, colorSpace2, colorSpace3, colorSpace4, i, fArr);
    }

    public /* synthetic */ Connector(ColorSpace colorSpace, ColorSpace colorSpace2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(colorSpace, colorSpace2, i);
    }
}
