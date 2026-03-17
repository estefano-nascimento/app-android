package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.colorspace.ColorModel;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.embedding.android.KeyboardMap;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u0000 E2\u00020\u0001:\u0001EB1\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rBA\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u000e\u0012\u0006\u0010\u000b\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\f\u0010\u0012B!\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0013B]\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0014\u0012\u0006\u0010\u0010\u001a\u00020\u0014\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u000f\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\f\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0019H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010#J'\u0010%\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000fH\u0010¢\u0006\u0004\b%\u0010&J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\u001eJ'\u0010!\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000fH\u0010¢\u0006\u0004\b!\u0010'J:\u0010!\u001a\u00020(2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0001H\u0010ø\u0001\u0000¢\u0006\u0004\b!\u0010)R#\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0*8\u0007¢\u0006\f\n\u0004\b\u001d\u0010+\u001a\u0004\b\u001d\u0010,R\u001a\u0010\u001f\u001a\u00020\u00148\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u001f\u0010-\u001a\u0004\b.\u0010/R\u001a\u00101\u001a\u00020\u00148\u0001X\u0081\u0004¢\u0006\f\n\u0004\b%\u0010-\u001a\u0004\b0\u0010/R\u001a\u0010\u001d\u001a\u00020\u00048\u0001X\u0081\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001a\u0010!\u001a\u00020\u001a8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b.\u00106\u001a\u0004\b%\u00107R\u0014\u00104\u001a\u00020\u001a8\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b0\u00106R\u0014\u00102\u001a\u00020\u000f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u00100\u001a\u00020\u000f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b4\u00109R&\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0*8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b:\u0010+\u001a\u0004\b2\u0010,R\u001a\u00108\u001a\u00020\u00148\u0001X\u0081\u0004¢\u0006\f\n\u0004\b;\u0010-\u001a\u0004\b8\u0010/R\u001a\u0010;\u001a\u00020\u00148\u0001X\u0081\u0004¢\u0006\f\n\u0004\b<\u0010-\u001a\u0004\b:\u0010/R\u001a\u0010:\u001a\u00020\u00048\u0001X\u0081\u0004¢\u0006\f\n\u0004\b=\u00103\u001a\u0004\b>\u00105R\u001c\u0010=\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b;\u0010@R\u001a\u0010>\u001a\u00020\u00048\u0001X\u0081\u0004¢\u0006\f\n\u0004\bA\u00103\u001a\u0004\b<\u00105R\u001a\u0010<\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b=\u0010D\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Rgb;", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "", "p0", "", "p1", "Landroidx/compose/ui/graphics/colorspace/WhitePoint;", "p2", "Landroidx/compose/ui/graphics/colorspace/TransferParameters;", "p3", "", "p4", "<init>", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/WhitePoint;Landroidx/compose/ui/graphics/colorspace/TransferParameters;I)V", "", "", "p5", "p6", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/WhitePoint;DFFI)V", "(Landroidx/compose/ui/graphics/colorspace/Rgb;[FLandroidx/compose/ui/graphics/colorspace/WhitePoint;)V", "Landroidx/compose/ui/graphics/colorspace/DoubleFunction;", "p7", "p8", "p9", "(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/WhitePoint;[FLandroidx/compose/ui/graphics/colorspace/DoubleFunction;Landroidx/compose/ui/graphics/colorspace/DoubleFunction;FFLandroidx/compose/ui/graphics/colorspace/TransferParameters;I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "ColorUtilsCompanion", "([F)[F", "FlutterError", "(I)F", "IsEnabledMessage", "hashCode", "()I", "", "IsEnabledMessageCompanion", "(FFF)J", "(FFF)F", "Landroidx/compose/ui/graphics/Color;", "(FFFFLandroidx/compose/ui/graphics/colorspace/ColorSpace;)J", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/graphics/colorspace/DoubleFunction;", "WakelockPlusApiCompanion", "()Landroidx/compose/ui/graphics/colorspace/DoubleFunction;", "ToggleMessageCompanion", "ColorUtils", "Messages_gKt", "[F", "WakelockPlusApi", "()[F", "Z", "()Z", "ToggleMessage", CoreConstants.Wrapper.Type.FLUTTER, "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/graphics/colorspace/TransferParameters;", "()Landroidx/compose/ui/graphics/colorspace/TransferParameters;", "ICustomTabsCallback", "ICustomTabsCallbackDefault", "Landroidx/compose/ui/graphics/colorspace/WhitePoint;", "()Landroidx/compose/ui/graphics/colorspace/WhitePoint;", "Companion_"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Rgb extends ColorSpace {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final DoubleFunction IsEnabledMessage = new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda1
        @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
        public final double ColorUtils(double d) {
            return Rgb.ColorUtils(d);
        }
    };

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final DoubleFunction WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<Double, Double> IsEnabledMessageCompanion;
    private final DoubleFunction FlutterError;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final float[] WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final WhitePoint ArtificialStackFrames;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final DoubleFunction ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final float[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage */
    private final float Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final boolean WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi */
    private final float ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final DoubleFunction ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final TransferParameters WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final float[] WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Function1<Double, Double> WakelockPlusApiCompanion;

    public static /* synthetic */ double ColorUtils(double d) {
        return d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Rgb(String str, float[] fArr, WhitePoint whitePoint, float[] fArr2, DoubleFunction doubleFunction, DoubleFunction doubleFunction2, float f, float f2, TransferParameters transferParameters, int i) {
        super(str, ColorModel.Companion.ColorUtilsCompanion(), i, null);
        ColorModel.Companion companion = ColorModel.INSTANCE;
        this.ArtificialStackFrames = whitePoint;
        this.ToggleMessageCompanion = f;
        this.Messages_gKt = f2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = transferParameters;
        this.WakelockPlusApiCodec = doubleFunction;
        this.WakelockPlusApiCompanion = new Function1<Double, Double>() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$oetf$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Double invoke(Double d) {
                return IsEnabledMessage(d.doubleValue());
            }

            public final Double IsEnabledMessage(double d) {
                return Double.valueOf(RangesKt.coerceIn(this.IsEnabledMessageCompanion.getWakelockPlusApiCodec().ColorUtils(d), this.IsEnabledMessageCompanion.ToggleMessageCompanion, this.IsEnabledMessageCompanion.Messages_gKt));
            }

            {
                super(1);
            }
        };
        this.ToggleMessage = new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda7
            @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
            public final double ColorUtils(double d) {
                return RangesKt.coerceIn(this.ColorUtilsCompanion.WakelockPlusApiCodec.ColorUtils(d), r0.ToggleMessageCompanion, r0.Messages_gKt);
            }
        };
        this.ColorUtils = doubleFunction2;
        this.IsEnabledMessageCompanion = new Function1<Double, Double>() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$eotf$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Double invoke(Double d) {
                return IsEnabledMessage(d.doubleValue());
            }

            public final Double IsEnabledMessage(double d) {
                return Double.valueOf(this.ColorUtils.getColorUtils().ColorUtils(RangesKt.coerceIn(d, this.ColorUtils.ToggleMessageCompanion, this.ColorUtils.Messages_gKt)));
            }

            {
                super(1);
            }
        };
        this.FlutterError = new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda8
            @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
            public final double ColorUtils(double d) {
                return this.ColorUtilsCompanion.ColorUtils.ColorUtils(RangesKt.coerceIn(d, r0.ToggleMessageCompanion, r0.Messages_gKt));
            }
        };
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f >= f2) {
            StringBuilder sb = new StringBuilder("Invalid range: min=");
            sb.append(f);
            sb.append(", max=");
            sb.append(f2);
            sb.append("; min must be strictly < max");
            throw new IllegalArgumentException(sb.toString());
        }
        Companion companion2 = INSTANCE;
        float[] fArrColorUtilsCompanion = Companion.ColorUtilsCompanion(fArr);
        this.WakelockPlusApiCompanioncodec2 = fArrColorUtilsCompanion;
        if (fArr2 == null) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Companion.ColorUtils(fArrColorUtilsCompanion, whitePoint);
        } else {
            if (fArr2.length != 9) {
                StringBuilder sb2 = new StringBuilder("Transform must have 9 entries! Has ");
                sb2.append(fArr2.length);
                throw new IllegalArgumentException(sb2.toString());
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = fArr2;
        }
        this.ColorUtilsCompanion = ColorSpaceKt.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        this.WakelockPlusApi = Companion.FlutterError(companion2, fArrColorUtilsCompanion, f, f2);
        this.IsEnabledMessage = Companion.IsEnabledMessage(companion2, fArrColorUtilsCompanion, whitePoint, doubleFunction, doubleFunction2, f, f2, i);
    }

    public Rgb(String str, float[] fArr, WhitePoint whitePoint, final TransferParameters transferParameters, int i) {
        this(str, fArr, whitePoint, null, (transferParameters.getFlutterError() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && transferParameters.getMessages_gKt() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda9
            @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
            public final double ColorUtils(double d) {
                TransferParameters transferParameters2 = transferParameters;
                return ColorSpaceKt.ColorUtilsCompanion(d, transferParameters2.getColorUtils(), transferParameters2.getIsEnabledMessageCompanion(), transferParameters2.getIsEnabledMessage(), transferParameters2.getColorUtilsCompanion(), transferParameters2.getToggleMessage());
            }
        } : new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda10
            @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
            public final double ColorUtils(double d) {
                TransferParameters transferParameters2 = transferParameters;
                return ColorSpaceKt.ColorUtilsCompanion(d, transferParameters2.getColorUtils(), transferParameters2.getIsEnabledMessageCompanion(), transferParameters2.getIsEnabledMessage(), transferParameters2.getColorUtilsCompanion(), transferParameters2.getFlutterError(), transferParameters2.getMessages_gKt(), transferParameters2.getToggleMessage());
            }
        }, (transferParameters.getFlutterError() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && transferParameters.getMessages_gKt() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda11
            @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
            public final double ColorUtils(double d) {
                TransferParameters transferParameters2 = transferParameters;
                return ColorSpaceKt.FlutterError(d, transferParameters2.getColorUtils(), transferParameters2.getIsEnabledMessageCompanion(), transferParameters2.getIsEnabledMessage(), transferParameters2.getColorUtilsCompanion(), transferParameters2.getToggleMessage());
            }
        } : new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda12
            @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
            public final double ColorUtils(double d) {
                TransferParameters transferParameters2 = transferParameters;
                return ColorSpaceKt.IsEnabledMessage(d, transferParameters2.getColorUtils(), transferParameters2.getIsEnabledMessageCompanion(), transferParameters2.getIsEnabledMessage(), transferParameters2.getColorUtilsCompanion(), transferParameters2.getFlutterError(), transferParameters2.getMessages_gKt(), transferParameters2.getToggleMessage());
            }
        }, 0.0f, 1.0f, transferParameters, i);
    }

    public Rgb(String str, float[] fArr, WhitePoint whitePoint, final double d, float f, float f2, int i) {
        this(str, fArr, whitePoint, null, d == 1.0d ? IsEnabledMessage : new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda2
            @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
            public final double ColorUtils(double d2) {
                return Rgb.ColorUtils(d, d2);
            }
        }, d == 1.0d ? IsEnabledMessage : new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda3
            @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
            public final double ColorUtils(double d2) {
                return Rgb.IsEnabledMessage(d, d2);
            }
        }, f, f2, new TransferParameters(d, 1.0d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 96, null), i);
    }

    public Rgb(Rgb rgb, float[] fArr, WhitePoint whitePoint) {
        this(rgb.getColorUtilsCompanion(), rgb.WakelockPlusApiCompanioncodec2, whitePoint, fArr, rgb.WakelockPlusApiCodec, rgb.ColorUtils, rgb.ToggleMessageCompanion, rgb.Messages_gKt, rgb.WakelockPlusApiCompanionExternalSyntheticLambda1, -1);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float[] IsEnabledMessage(float[] p0) {
        p0[0] = (float) this.FlutterError.ColorUtils(p0[0]);
        p0[1] = (float) this.FlutterError.ColorUtils(p0[1]);
        p0[2] = (float) this.FlutterError.ColorUtils(p0[2]);
        return ColorSpaceKt.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, p0);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long IsEnabledMessageCompanion(float p0, float p1, float p2) {
        float fColorUtils = (float) this.FlutterError.ColorUtils(p0);
        float fColorUtils2 = (float) this.FlutterError.ColorUtils(p1);
        float fColorUtils3 = (float) this.FlutterError.ColorUtils(p2);
        return (((long) Float.floatToRawIntBits(ColorSpaceKt.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, fColorUtils, fColorUtils2, fColorUtils3))) << 32) | (((long) Float.floatToRawIntBits(ColorSpaceKt.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0, fColorUtils, fColorUtils2, fColorUtils3))) & KeyboardMap.kValueMask);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float IsEnabledMessage(float p0, float p1, float p2) {
        return ColorSpaceKt.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, (float) this.FlutterError.ColorUtils(p0), (float) this.FlutterError.ColorUtils(p1), (float) this.FlutterError.ColorUtils(p2));
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long IsEnabledMessage(float p0, float p1, float p2, float p3, ColorSpace p4) {
        return ColorKt.IsEnabledMessage((float) this.ToggleMessage.ColorUtils(ColorSpaceKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion, p0, p1, p2)), (float) this.ToggleMessage.ColorUtils(ColorSpaceKt.ColorUtils(this.ColorUtilsCompanion, p0, p1, p2)), (float) this.ToggleMessage.ColorUtils(ColorSpaceKt.ColorUtilsCompanion(this.ColorUtilsCompanion, p0, p1, p2)), p3, p4);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float[] ColorUtilsCompanion(float[] p0) {
        ColorSpaceKt.ColorUtilsCompanion(this.ColorUtilsCompanion, p0);
        p0[0] = (float) this.ToggleMessage.ColorUtils(p0[0]);
        p0[1] = (float) this.ToggleMessage.ColorUtils(p0[1]);
        p0[2] = (float) this.ToggleMessage.ColorUtils(p0[2]);
        return p0;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || getClass() != p0.getClass() || !super.equals(p0)) {
            return false;
        }
        Rgb rgb = (Rgb) p0;
        if (Float.compare(rgb.ToggleMessageCompanion, this.ToggleMessageCompanion) != 0 || Float.compare(rgb.Messages_gKt, this.Messages_gKt) != 0 || !Intrinsics.areEqual(this.ArtificialStackFrames, rgb.ArtificialStackFrames) || !Arrays.equals(this.WakelockPlusApiCompanioncodec2, rgb.WakelockPlusApiCompanioncodec2)) {
            return false;
        }
        TransferParameters transferParameters = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (transferParameters != null) {
            return Intrinsics.areEqual(transferParameters, rgb.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
        if (rgb.WakelockPlusApiCompanionExternalSyntheticLambda1 == null) {
            return true;
        }
        if (Intrinsics.areEqual(this.WakelockPlusApiCodec, rgb.WakelockPlusApiCodec)) {
            return Intrinsics.areEqual(this.ColorUtils, rgb.ColorUtils);
        }
        return false;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final int hashCode() {
        int iHashCode = super.hashCode();
        int iHashCode2 = this.ArtificialStackFrames.hashCode();
        int iHashCode3 = Arrays.hashCode(this.WakelockPlusApiCompanioncodec2);
        float f = this.ToggleMessageCompanion;
        int iFloatToIntBits = f == 0.0f ? 0 : Float.floatToIntBits(f);
        float f2 = this.Messages_gKt;
        int iFloatToIntBits2 = f2 == 0.0f ? 0 : Float.floatToIntBits(f2);
        TransferParameters transferParameters = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int iHashCode4 = (((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iFloatToIntBits) * 31) + iFloatToIntBits2) * 31) + (transferParameters != null ? transferParameters.hashCode() : 0);
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == null) {
            return (((iHashCode4 * 31) + this.WakelockPlusApiCodec.hashCode()) * 31) + this.ColorUtils.hashCode();
        }
        return iHashCode4;
    }

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.colorspace.Rgb$Companion_, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0007\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0007\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Rgb$Companion_;", "", "<init>", "()V", "", "p0", "", "ColorUtils", "([F)F", "", "Landroidx/compose/ui/graphics/colorspace/DoubleFunction;", "p1", "p2", "", "(DLandroidx/compose/ui/graphics/colorspace/DoubleFunction;Landroidx/compose/ui/graphics/colorspace/DoubleFunction;)Z", "IsEnabledMessage", "Landroidx/compose/ui/graphics/colorspace/DoubleFunction;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static final /* synthetic */ float[] ColorUtilsCompanion(float[] fArr) {
            float[] fArr2 = new float[6];
            if (fArr.length == 9) {
                float f = fArr[0];
                float f2 = fArr[1];
                float f3 = f + f2 + fArr[2];
                fArr2[0] = f / f3;
                fArr2[1] = f2 / f3;
                float f4 = fArr[3];
                float f5 = fArr[4];
                float f6 = f4 + f5 + fArr[5];
                fArr2[2] = f4 / f6;
                fArr2[3] = f5 / f6;
                float f7 = fArr[6];
                float f8 = fArr[7];
                float f9 = f7 + f8 + fArr[8];
                fArr2[4] = f7 / f9;
                fArr2[5] = f8 / f9;
            } else {
                ArraysKt.copyInto$default(fArr, fArr2, 0, 0, 6, 6, (Object) null);
            }
            return fArr2;
        }

        private static boolean ColorUtils(double p0, DoubleFunction p1, DoubleFunction p2) {
            return Math.abs(p1.ColorUtils(p0) - p2.ColorUtils(p0)) <= 0.001d;
        }

        private static float ColorUtils(float[] p0) {
            float f = p0[0];
            float f2 = p0[1];
            float f3 = p0[2];
            float f4 = p0[3];
            float f5 = p0[4];
            float f6 = p0[5];
            float f7 = ((((((f * f4) + (f2 * f5)) + (f3 * f6)) - (f4 * f5)) - (f2 * f3)) - (f * f6)) * 0.5f;
            return f7 < 0.0f ? -f7 : f7;
        }

        public static final /* synthetic */ float[] ColorUtils(float[] fArr, WhitePoint whitePoint) {
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            float f4 = fArr[3];
            float f5 = fArr[4];
            float f6 = fArr[5];
            float isEnabledMessage = whitePoint.getIsEnabledMessage();
            float flutterError = whitePoint.getFlutterError();
            float f7 = 1.0f - f;
            float f8 = f7 / f2;
            float f9 = 1.0f - f3;
            float f10 = 1.0f - f5;
            float f11 = (1.0f - isEnabledMessage) / flutterError;
            float f12 = f / f2;
            float f13 = (f3 / f4) - f12;
            float f14 = (isEnabledMessage / flutterError) - f12;
            float f15 = (f9 / f4) - f8;
            float f16 = (f5 / f6) - f12;
            float f17 = (((f11 - f8) * f13) - (f14 * f15)) / ((((f10 / f6) - f8) * f13) - (f15 * f16));
            float f18 = (f14 - (f16 * f17)) / f13;
            float f19 = (1.0f - f18) - f17;
            float f20 = f19 / f2;
            float f21 = f18 / f4;
            float f22 = f17 / f6;
            return new float[]{f * f20, f19, f20 * (f7 - f2), f3 * f21, f18, f21 * (f9 - f4), f5 * f22, f17, f22 * (f10 - f6)};
        }

        public static final /* synthetic */ boolean IsEnabledMessage(Companion companion, float[] fArr, WhitePoint whitePoint, DoubleFunction doubleFunction, DoubleFunction doubleFunction2, float f, float f2, int i) {
            if (i == 0) {
                return true;
            }
            ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
            if (!ColorSpaceKt.FlutterError(fArr, ColorSpaces.ICustomTabsCallbackDefault())) {
                return false;
            }
            Illuminant illuminant = Illuminant.INSTANCE;
            if (!ColorSpaceKt.IsEnabledMessage(whitePoint, Illuminant.FlutterError()) || f != 0.0f || f2 != 1.0f) {
                return false;
            }
            ColorSpaces colorSpaces2 = ColorSpaces.INSTANCE;
            Rgb rgbICustomTabsCallback = ColorSpaces.ICustomTabsCallback();
            for (double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE; d <= 1.0d; d += 0.00392156862745098d) {
                if (!ColorUtils(d, doubleFunction, rgbICustomTabsCallback.getWakelockPlusApiCodec()) || !ColorUtils(d, doubleFunction2, rgbICustomTabsCallback.getColorUtils())) {
                    return false;
                }
            }
            return true;
        }

        public static final /* synthetic */ boolean FlutterError(Companion companion, float[] fArr, float f, float f2) {
            float f3;
            float fColorUtils = ColorUtils(fArr);
            ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
            if (fColorUtils / ColorUtils(ColorSpaces.ArtificialStackFrames()) > 0.9f) {
                ColorSpaces colorSpaces2 = ColorSpaces.INSTANCE;
                float[] fArrICustomTabsCallbackDefault = ColorSpaces.ICustomTabsCallbackDefault();
                float f4 = fArr[0];
                float f5 = fArrICustomTabsCallbackDefault[0];
                float f6 = f4 - f5;
                float f7 = fArr[1];
                float f8 = fArrICustomTabsCallbackDefault[1];
                float f9 = f7 - f8;
                float f10 = fArr[2];
                float f11 = fArrICustomTabsCallbackDefault[2];
                float f12 = fArr[3];
                float f13 = fArrICustomTabsCallbackDefault[3];
                float f14 = fArr[4];
                float f15 = fArrICustomTabsCallbackDefault[4];
                float f16 = fArr[5];
                float f17 = fArrICustomTabsCallbackDefault[5];
                float[] fArr2 = {f6, f9, f10 - f11, f12 - f13, f14 - f15, f16 - f17};
                float f18 = (f6 * (f8 - f17)) - (f9 * (f5 - f15));
                f3 = 0.0f;
                if (f18 >= 0.0f && ((f5 - f11) * fArr2[1]) - ((f8 - f13) * fArr2[0]) >= 0.0f) {
                    float f19 = fArr2[2];
                    float f20 = fArr2[3];
                    if (((f13 - f8) * f19) - ((f11 - f5) * f20) >= 0.0f && ((f11 - f15) * f20) - ((f13 - f17) * f19) >= 0.0f) {
                        float f21 = fArr2[4];
                        float f22 = fArr2[5];
                        if (((f17 - f13) * f21) - ((f15 - f11) * f22) >= 0.0f && ((f15 - f5) * f22) - ((f17 - f8) * f21) >= 0.0f) {
                            return true;
                        }
                    }
                }
            } else {
                f3 = 0.0f;
            }
            return f < f3 && f2 > 1.0f;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ double ColorUtils(double d, double d2) {
        if (d2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d2 = 0.0d;
        }
        return Math.pow(d2, 1.0d / d);
    }

    public static /* synthetic */ double IsEnabledMessage(double d, double d2) {
        if (d2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d2 = 0.0d;
        }
        return Math.pow(d2, d);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final boolean getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from getter */
    public final WhitePoint getArtificialStackFrames() {
        return this.ArtificialStackFrames;
    }

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from getter */
    public final float[] getWakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from getter */
    public final TransferParameters getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from getter */
    public final float[] getWakelockPlusApiCompanioncodec2() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
    public final DoubleFunction getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final DoubleFunction getToggleMessage() {
        return this.ToggleMessage;
    }

    public final Function1<Double, Double> Messages_gKt() {
        return this.WakelockPlusApiCompanion;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float IsEnabledMessage(int p0) {
        return this.ToggleMessageCompanion;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float FlutterError(int p0) {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final float[] getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final DoubleFunction getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final DoubleFunction getFlutterError() {
        return this.FlutterError;
    }

    public final Function1<Double, Double> ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
