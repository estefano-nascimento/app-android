package br.com.xpinc.soma.chart.barchart.helper;

import android.graphics.RectF;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter;
import br.com.xpinc.soma.chart.barchart.helper.scale.SomaBarChartHorizontalScaleHelper;
import br.com.xpinc.soma.chart.barchart.helper.scale.SomaBarChartVerticalScaleHelper;
import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLabelStyle;
import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartOrientation;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b \u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\f\u001a\u00020\u00118'X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0012R\u0016\u0010\b\u001a\u00020\u000b8&@'X¦\u000e¢\u0006\u0006\"\u0004\b\f\u0010\u0010R\"\u0010\u000f\u001a\u00020\u00048\u0005@\u0005X\u0085\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0006\u0010\t\"\u0004\b\f\u0010\u0014R\"\u0010\u0015\u001a\u00020\u00048\u0005@\u0005X\u0085\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0013\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0015\u0010\u0014R\"\u0010\u0006\u001a\u00020\u00048\u0005@\u0005X\u0085\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0015\u0010\t\"\u0004\b\u000f\u0010\u0014R\"\u0010\u0017\u001a\u00020\u00048\u0005@\u0005X\u0085\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u0014R\"\u0010\u0019\u001a\u00020\u00048\u0005@\u0005X\u0085\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0016\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00048\u0005@\u0005X\u0085\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u0019\u0010\u0014"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;", "", "<init>", "()V", "", "p0", "ColorUtils", "(F)F", "IsEnabledMessageCompanion", "()F", "", "Landroid/graphics/RectF;", "ColorUtilsCompanion", "(I)Landroid/graphics/RectF;", "", "IsEnabledMessage", "(Landroid/graphics/RectF;)V", "Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;", "()Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;", CoreConstants.Wrapper.Type.FLUTTER, "(F)V", "FlutterError", "Messages_gKt", "WakelockPlusApiCompanion", "WakelockPlusApi", "ToggleMessageCompanion", "Companion", "SomaBarChartScaleHelperFactory"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SomaBarChartScaleHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private float ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private float FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private float ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private float IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private float Messages_gKt;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~(i3 | i4 | i);
        int i8 = ~i3;
        int i9 = ~i4;
        int i10 = ~(i8 | i9);
        int i11 = ~i;
        int i12 = (~(i8 | i11)) | i10 | (~(i9 | i11));
        int i13 = i11 | i10;
        int i14 = i3 + i4 + i2 + (105149790 * i5) + ((-719480883) * i6);
        int i15 = i14 * i14;
        int i16 = (i3 * (-424837635)) + 281018368 + ((-424837635) * i4) + (1798143484 * i7) + (i12 * (-1798143484)) + ((-1798143484) * i13) + (2071986176 * i2) + ((-654311424) * i5) + (1702887424 * i6) + ((-155189248) * i15);
        int i17 = (i3 * 910058005) + 1460508013 + (i4 * 910058005) + (i7 * (-484)) + (i12 * 484) + (i13 * 484) + (i2 * 910058489) + (i5 * (-759332242)) + (i6 * (-1121784475)) + (i15 * 1086324736);
        return i16 + ((i17 * i17) * (-1925185536)) != 1 ? ColorUtils(objArr) : FlutterError(objArr);
    }

    public abstract float ColorUtils(float p0);

    public abstract RectF ColorUtilsCompanion(int p0);

    public abstract SomaBarChartAdapter ColorUtilsCompanion();

    public abstract void ColorUtilsCompanion(RectF rectF);

    public abstract float IsEnabledMessageCompanion(float p0);

    public float IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        float fColorUtils = ColorUtils(ColorUtilsCompanion().ColorUtilsCompanion());
        int i4 = WakelockPlusApi + 117;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return fColorUtils;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SomaBarChartScaleHelper somaBarChartScaleHelper = (SomaBarChartScaleHelper) objArr[0];
        RectF rectF = (RectF) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rectF, "");
        somaBarChartScaleHelper.ColorUtilsCompanion(rectF);
        int i4 = ToggleMessage + 111;
        WakelockPlusApi = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001e"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper$SomaBarChartScaleHelperFactory;", "", "Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;", "p0", "", "p1", "p2", "p3", "p4", "", "p5", "p6", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;", "p7", "<init>", "(Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;FFFFZFLbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;)V", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartOrientation;", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;", "IsEnabledMessage", "(Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartOrientation;)Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;", "ColorUtils", "Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "ToggleMessageCompanion", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "WakelockPlusApiCompanion", "Z", "Messages_gKt", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SomaBarChartScaleHelperFactory {
        private static int ToggleMessage = 0;
        private static int WakelockPlusApi = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final SomaBarChartAdapter IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final SomaBarChartLabelStyle WakelockPlusApiCompanion;
        private final float FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final float ColorUtilsCompanion;
        private final float IsEnabledMessageCompanion;
        private final float Messages_gKt;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        private final float ColorUtils;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private final boolean ToggleMessageCompanion;

        public SomaBarChartScaleHelperFactory(SomaBarChartAdapter somaBarChartAdapter, float f, float f2, float f3, float f4, boolean z, float f5, SomaBarChartLabelStyle somaBarChartLabelStyle) {
            Intrinsics.checkNotNullParameter(somaBarChartAdapter, "");
            Intrinsics.checkNotNullParameter(somaBarChartLabelStyle, "");
            this.IsEnabledMessage = somaBarChartAdapter;
            this.FlutterError = f;
            this.ColorUtils = f2;
            this.ColorUtilsCompanion = f3;
            this.IsEnabledMessageCompanion = f4;
            this.ToggleMessageCompanion = z;
            this.Messages_gKt = f5;
            this.WakelockPlusApiCompanion = somaBarChartLabelStyle;
        }

        public final SomaBarChartScaleHelper IsEnabledMessage(SomaBarChartOrientation p0) {
            SomaBarChartVerticalScaleHelper somaBarChartVerticalScaleHelper;
            int i;
            int i2 = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            int i3 = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
            if (i3 == 1) {
                somaBarChartVerticalScaleHelper = new SomaBarChartVerticalScaleHelper(this.IsEnabledMessage, this.FlutterError, this.ColorUtils, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.ToggleMessageCompanion, this.Messages_gKt, this.WakelockPlusApiCompanion);
                i = WakelockPlusApi + 107;
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                somaBarChartVerticalScaleHelper = new SomaBarChartHorizontalScaleHelper(this.IsEnabledMessage, this.FlutterError, this.ColorUtils, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.ToggleMessageCompanion, this.Messages_gKt, this.WakelockPlusApiCompanion);
                i = WakelockPlusApi + 113;
            }
            ToggleMessage = i % 128;
            int i4 = i % 2;
            return somaBarChartVerticalScaleHelper;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            static {
                int[] iArr = new int[SomaBarChartOrientation.values().length];
                try {
                    iArr[SomaBarChartOrientation.IsEnabledMessage.ordinal()] = 1;
                    int i = IsEnabledMessageCompanion + 35;
                    ColorUtils = i % 128;
                    int i2 = i % 2;
                    int i3 = 2 % 2;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SomaBarChartOrientation.IsEnabledMessageCompanion.ordinal()] = 2;
                    int i4 = ColorUtils + 77;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 2 % 2;
                    }
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SomaBarChartScaleHelper somaBarChartScaleHelper = (SomaBarChartScaleHelper) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 5;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        float f = somaBarChartScaleHelper.Messages_gKt;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 75;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return Float.valueOf(f);
        }
        throw null;
    }

    public final void IsEnabledMessage(RectF p0) {
        IsEnabledMessage(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -1058137013, 1058137013, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{this, p0}, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils());
    }

    public final void ToggleMessageCompanion(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 31;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        this.Messages_gKt = f;
        int i5 = i2 + 99;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void Messages_gKt(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        this.ToggleMessageCompanion = f;
        if (i4 != 0) {
            int i5 = 9 / 0;
        }
        int i6 = i3 + 69;
        WakelockPlusApi = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void WakelockPlusApiCompanion(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        this.WakelockPlusApiCompanion = f;
        int i5 = i3 + 15;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void IsEnabledMessage(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 73;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        this.ColorUtils = f;
        int i5 = i2 + 109;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void ColorUtilsCompanion(float f) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        this.IsEnabledMessage = f;
        int i5 = i3 + 67;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void FlutterError(float f) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = f;
        if (i3 == 0) {
            int i4 = 83 / 0;
        }
    }

    protected final float ToggleMessageCompanion() {
        return ((Float) IsEnabledMessage(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -1846649670, 1846649671, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{this}, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils())).floatValue();
    }

    public final float WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        float f = this.ToggleMessageCompanion;
        if (i3 != 0) {
            int i4 = 15 / 0;
        }
        return f;
    }

    protected final float Messages_gKt() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 27;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        float f = this.WakelockPlusApiCompanion;
        int i5 = i2 + 7;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final float FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils;
        }
        throw null;
    }

    public final float ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage;
        }
        throw null;
    }

    public final float IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 103;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        float f = this.FlutterError;
        int i5 = i2 + 89;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    static {
        int i = ToggleMessageCompanion + 33;
        Messages_gKt = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
