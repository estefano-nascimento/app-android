package br.com.xpinc.soma.chart.barchart.helper.scale;

import android.graphics.RectF;
import br.com.xpinc.mobile.soma.textfield.SomaXpContactInfoView$$ExternalSyntheticLambda0;
import br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter;
import br.com.xpinc.soma.chart.barchart.helper.SomaBarChartScaleHelper;
import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLabelStyle;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.ui.common.PresentationObserver;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0000\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0010\u0010\u0016J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0012\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0012\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b\u0019\u0010 R\u001a\u0010\u0017\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0017\u0010!\u001a\u0004\b\"\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u0013R\u001a\u0010\u0010\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001d\u0010!\u001a\u0004\b%\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0012\u0010!\u001a\u0004\b&\u0010\u0013R\u001a\u0010+\u001a\u00020\t8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010#\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010\u0013R\u001a\u00100\u001a\u00020\f8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0019\u0010-\u001a\u0004\b.\u0010/R*\u0010'\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00188\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u00101\u001a\u0004\b2\u00103\"\u0004\b\u0019\u00104R\u0014\u0010\u001d\u001a\u00020\u00048CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0013R\u0014\u0010\"\u001a\u00020\u00048CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u0013"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/helper/scale/SomaBarChartHorizontalScaleHelper;", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;", "Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;", "p0", "", "p1", "p2", "p3", "p4", "", "p5", "p6", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;", "p7", "<init>", "(Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;FFFFZFLbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;)V", "ColorUtils", "(F)F", "IsEnabledMessageCompanion", "()F", "", "FlutterError", "(I)F", "IsEnabledMessage", "Landroid/graphics/RectF;", "ColorUtilsCompanion", "(I)Landroid/graphics/RectF;", "(FFF)F", "", "WakelockPlusApiCompanion", "()V", "Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;", "()Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;", CoreConstants.Wrapper.Type.FLUTTER, "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApi", "_BOUNDARY", "CoroutineDebuggingKt", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ToggleMessage", "Z", "_CREATION", "()Z", "ToggleMessageCompanion", "ICustomTabsCallback", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;", "WakelockPlusApiCodec", "()Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;", "Messages_gKt", "Landroid/graphics/RectF;", "ArtificialStackFrames", "()Landroid/graphics/RectF;", "(Landroid/graphics/RectF;)V", "WakelockPlusApiCompanioncodec2"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBarChartHorizontalScaleHelper extends SomaBarChartScaleHelper {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SomaBarChartAdapter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SomaBarChartLabelStyle Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private RectF ToggleMessage;
    private final float IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final float WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final float ColorUtils;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~(i7 | i3);
        int i9 = ~i3;
        int i10 = ~((~i4) | i9);
        int i11 = ~(i9 | i5);
        int i12 = i10 | i11;
        int i13 = (~(i4 | i7)) | i11 | i8;
        int i14 = i3 + i5 + i2 + ((-168536539) * i) + (1787681333 * i6);
        int i15 = i14 * i14;
        int i16 = ((-1349843359) * i3) + 1460535296 + ((-923239215) * i5) + ((-1716058528) * i8) + (i12 * (-1289454384)) + ((-1289454384) * i13) + (366215168 * i2) + (1604583424 * i) + (216268800 * i6) + (1778253824 * i15);
        int i17 = (i3 * (-925914073)) + 175428941 + (i5 * (-925912777)) + (i8 * (-864)) + (i12 * 432) + (i13 * 432) + (i2 * (-925913209)) + (i * 1252505731) + (i6 * 30625011) + (i15 * (-2030960640));
        int i18 = i16 + (i17 * i17 * 899809280);
        if (i18 == 1) {
            return ColorUtils(objArr);
        }
        if (i18 == 2) {
            return IsEnabledMessage(objArr);
        }
        if (i18 == 3) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i18 != 4) {
            SomaBarChartHorizontalScaleHelper somaBarChartHorizontalScaleHelper = (SomaBarChartHorizontalScaleHelper) objArr[0];
            int iIntValue = ((Number) objArr[1]).intValue();
            int i19 = 2 % 2;
            RectF rectF = new RectF(somaBarChartHorizontalScaleHelper.FlutterError(iIntValue), somaBarChartHorizontalScaleHelper.IsEnabledMessage(iIntValue), ((Float) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{somaBarChartHorizontalScaleHelper, Integer.valueOf(iIntValue)}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1489275797, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1489275800, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).floatValue(), somaBarChartHorizontalScaleHelper.IsEnabledMessageCompanion(iIntValue));
            int i20 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
            Messages_gKt = i20 % 128;
            int i21 = i20 % 2;
            return rectF;
        }
        SomaBarChartHorizontalScaleHelper somaBarChartHorizontalScaleHelper2 = (SomaBarChartHorizontalScaleHelper) objArr[0];
        int i22 = 2 % 2;
        int i23 = Messages_gKt;
        int i24 = i23 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i24 % 128;
        int i25 = i24 % 2;
        float f = somaBarChartHorizontalScaleHelper2.ColorUtilsCompanion;
        int i26 = i23 + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i26 % 128;
        int i27 = i26 % 2;
        return Float.valueOf(f);
    }

    public SomaBarChartHorizontalScaleHelper(SomaBarChartAdapter somaBarChartAdapter, float f, float f2, float f3, float f4, boolean z, float f5, SomaBarChartLabelStyle somaBarChartLabelStyle) {
        Intrinsics.checkNotNullParameter(somaBarChartAdapter, "");
        Intrinsics.checkNotNullParameter(somaBarChartLabelStyle, "");
        this.IsEnabledMessageCompanion = somaBarChartAdapter;
        this.IsEnabledMessage = f;
        this.FlutterError = f2;
        this.ColorUtils = f3;
        this.ColorUtilsCompanion = f4;
        this.ToggleMessageCompanion = z;
        this.WakelockPlusApi = f5;
        this.Messages_gKt = somaBarChartLabelStyle;
        this.ToggleMessage = new RectF();
    }

    @Override // br.com.xpinc.soma.chart.barchart.helper.SomaBarChartScaleHelper
    public final void ColorUtilsCompanion(RectF rectF) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rectF, "");
        this.ToggleMessage = rectF;
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 386589392, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -386589391, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final float ToggleMessage() {
        float fFloatValue;
        float fICustomTabsCallback;
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCodec();
            SomaBarChartLabelStyle somaBarChartLabelStyle = SomaBarChartLabelStyle.IsEnabledMessage;
            throw null;
        }
        if (WakelockPlusApiCodec() == SomaBarChartLabelStyle.IsEnabledMessage) {
            fFloatValue = ((Float) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -755987170, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 755987174, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).floatValue() * 2.0f;
            fICustomTabsCallback = ICustomTabsCallback() / 2.0f;
        } else {
            float fFloatValue2 = ((Float) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -755987170, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 755987174, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).floatValue() * 2.0f;
            float fICustomTabsCallback2 = ICustomTabsCallback();
            int i3 = Messages_gKt + 115;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            fFloatValue = fFloatValue2;
            fICustomTabsCallback = fICustomTabsCallback2;
        }
        return fFloatValue + fICustomTabsCallback;
    }

    private final float WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        int i4 = WhenMappings.$EnumSwitchMapping$0[WakelockPlusApiCodec().ordinal()];
        if (i4 == 1) {
            return ((Float) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -755987170, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 755987174, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).floatValue();
        }
        if (i4 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i5 = Messages_gKt + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            return ((Float) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -755987170, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 755987174, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).floatValue() - (ICustomTabsCallback() + 1.0f);
        }
        return ((Float) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -755987170, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 755987174, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).floatValue() + (ICustomTabsCallback() / 2.0f);
    }

    @Override // br.com.xpinc.soma.chart.barchart.helper.SomaBarChartScaleHelper
    public final float ColorUtils(float p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        float fFlutterError = (p0 * FlutterError()) + Messages_gKt();
        int i4 = Messages_gKt + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 80 / 0;
        }
        return fFlutterError;
    }

    @Override // br.com.xpinc.soma.chart.barchart.helper.SomaBarChartScaleHelper
    public final float IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        if (!(!ColorUtilsCompanion().FlutterError())) {
            return (ArtificialStackFrames().width() * (ColorUtilsCompanion().ColorUtilsCompanion() / 100.0f)) + ((Float) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1137705277, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1137705275, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).floatValue();
        }
        float fColorUtils = ColorUtils(ColorUtilsCompanion().ColorUtilsCompanion());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 4 % 5;
        }
        return fColorUtils;
    }

    @Override // br.com.xpinc.soma.chart.barchart.helper.SomaBarChartScaleHelper
    public final float IsEnabledMessageCompanion(float p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 101;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        float fIsEnabledMessage = (IsEnabledMessage() - (p0 * WakelockPlusApi())) + ToggleMessageCompanion();
        int i4 = Messages_gKt + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return fIsEnabledMessage;
    }

    private static /* synthetic */ float FlutterError(SomaBarChartHorizontalScaleHelper somaBarChartHorizontalScaleHelper, float f, float f2) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        float fColorUtils = ColorUtils(somaBarChartHorizontalScaleHelper, f, f2, 0.0f);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return fColorUtils;
    }

    private static final float ColorUtils(SomaBarChartHorizontalScaleHelper somaBarChartHorizontalScaleHelper, float f, float f2, float f3) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0 ? f - f2 < somaBarChartHorizontalScaleHelper.CoroutineDebuggingKt() : f - f2 < somaBarChartHorizontalScaleHelper.CoroutineDebuggingKt()) {
            f2 = (f - somaBarChartHorizontalScaleHelper.CoroutineDebuggingKt()) - f3;
        }
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private float FlutterError(int r20) {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.chart.barchart.helper.scale.SomaBarChartHorizontalScaleHelper.FlutterError(int):float");
    }

    private float IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        float fIsEnabledMessageCompanion = IsEnabledMessageCompanion(ColorUtilsCompanion().FlutterError(p0)) + (CoroutineDebuggingKt() / 2.0f);
        int i4 = Messages_gKt + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return fIsEnabledMessageCompanion;
    }

    private static /* synthetic */ float ColorUtilsCompanion(SomaBarChartHorizontalScaleHelper somaBarChartHorizontalScaleHelper, float f, float f2) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        return FlutterError(somaBarChartHorizontalScaleHelper, f, f2, i2 % 2 == 0 ? 1.0f : 0.0f);
    }

    private static final float FlutterError(SomaBarChartHorizontalScaleHelper somaBarChartHorizontalScaleHelper, float f, float f2, float f3) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0 ? f2 - f < somaBarChartHorizontalScaleHelper.CoroutineDebuggingKt() : f2 % f < somaBarChartHorizontalScaleHelper.CoroutineDebuggingKt()) {
            f2 = f + somaBarChartHorizontalScaleHelper.CoroutineDebuggingKt() + f3;
        }
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return f2;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        float fIsEnabledMessageCompanion;
        float fFloatValue;
        float fFlutterError;
        SomaBarChartHorizontalScaleHelper somaBarChartHorizontalScaleHelper = (SomaBarChartHorizontalScaleHelper) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            ((Boolean) SomaBarChartAdapter.ColorUtils(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), -1935953823, 1935953823, new Object[]{somaBarChartHorizontalScaleHelper.ColorUtilsCompanion(), Integer.valueOf(iIntValue)})).booleanValue();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (((Boolean) SomaBarChartAdapter.ColorUtils(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), -1935953823, 1935953823, new Object[]{somaBarChartHorizontalScaleHelper.ColorUtilsCompanion(), Integer.valueOf(iIntValue)})).booleanValue() || !somaBarChartHorizontalScaleHelper._CREATION()) {
            fIsEnabledMessageCompanion = somaBarChartHorizontalScaleHelper.ColorUtilsCompanion().IsEnabledMessageCompanion(iIntValue);
        } else {
            fIsEnabledMessageCompanion = somaBarChartHorizontalScaleHelper.ColorUtilsCompanion().WakelockPlusApi();
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
        }
        if (fIsEnabledMessageCompanion < 0.0f) {
            int i5 = Messages_gKt + 15;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            int i6 = i5 % 2;
            return Float.valueOf(somaBarChartHorizontalScaleHelper.IsEnabledMessageCompanion() - somaBarChartHorizontalScaleHelper.WakelockPlusApiCompanioncodec2());
        }
        float fFlutterError2 = somaBarChartHorizontalScaleHelper.FlutterError(iIntValue);
        if (somaBarChartHorizontalScaleHelper.ColorUtilsCompanion().FlutterError()) {
            fFlutterError = ColorUtilsCompanion(somaBarChartHorizontalScaleHelper, fFlutterError2, somaBarChartHorizontalScaleHelper.IsEnabledMessageCompanion() + IsEnabledMessage(somaBarChartHorizontalScaleHelper.ArtificialStackFrames().right, somaBarChartHorizontalScaleHelper.IsEnabledMessageCompanion(), fIsEnabledMessageCompanion));
        } else {
            if (somaBarChartHorizontalScaleHelper.ColorUtilsCompanion().FlutterError()) {
                fFloatValue = ((Float) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{somaBarChartHorizontalScaleHelper}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1137705277, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1137705275, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).floatValue();
            } else {
                fFloatValue = ((Float) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{somaBarChartHorizontalScaleHelper}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -755987170, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 755987174, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).floatValue() + somaBarChartHorizontalScaleHelper.CoroutineDebuggingKt();
            }
            fFlutterError = FlutterError(somaBarChartHorizontalScaleHelper, fFlutterError2, somaBarChartHorizontalScaleHelper.ColorUtils(fIsEnabledMessageCompanion) + fFloatValue, somaBarChartHorizontalScaleHelper.WakelockPlusApiCompanioncodec2());
            int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
        }
        return Float.valueOf(fFlutterError);
    }

    private float IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        float fIsEnabledMessageCompanion = IsEnabledMessageCompanion(ColorUtilsCompanion().FlutterError(p0)) - (CoroutineDebuggingKt() / 2.0f);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return fIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SomaBarChartHorizontalScaleHelper somaBarChartHorizontalScaleHelper = (SomaBarChartHorizontalScaleHelper) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        float fToggleMessage = somaBarChartHorizontalScaleHelper.ToggleMessage();
        somaBarChartHorizontalScaleHelper.ColorUtilsCompanion((somaBarChartHorizontalScaleHelper.ArtificialStackFrames().width() - fToggleMessage) - ((Float) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{somaBarChartHorizontalScaleHelper}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1137705277, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1137705275, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).floatValue());
        somaBarChartHorizontalScaleHelper.FlutterError(somaBarChartHorizontalScaleHelper.ArtificialStackFrames().height() - somaBarChartHorizontalScaleHelper._BOUNDARY());
        RectF rectFIsEnabledMessageCompanion = somaBarChartHorizontalScaleHelper.ColorUtilsCompanion().IsEnabledMessageCompanion();
        float f = 0.0f;
        float f2 = rectFIsEnabledMessageCompanion.width() == 0.0f ? -1.0f : 0.0f;
        if (rectFIsEnabledMessageCompanion.height() == 0.0f) {
            int i4 = Messages_gKt + 35;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 80 / 0;
            }
            f = -1.0f;
        }
        rectFIsEnabledMessageCompanion.inset(f2, f);
        float f3 = rectFIsEnabledMessageCompanion.left;
        float f4 = rectFIsEnabledMessageCompanion.right;
        float f5 = rectFIsEnabledMessageCompanion.top;
        float f6 = rectFIsEnabledMessageCompanion.bottom;
        somaBarChartHorizontalScaleHelper.IsEnabledMessage(somaBarChartHorizontalScaleHelper.ColorUtils() / (f4 - f3));
        somaBarChartHorizontalScaleHelper.WakelockPlusApiCompanion(((((Float) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{somaBarChartHorizontalScaleHelper}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1137705277, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1137705275, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).floatValue() - (f3 * somaBarChartHorizontalScaleHelper.FlutterError())) - (somaBarChartHorizontalScaleHelper.CoroutineDebuggingKt() / 2.0f)) + fToggleMessage);
        somaBarChartHorizontalScaleHelper.Messages_gKt(somaBarChartHorizontalScaleHelper.IsEnabledMessage() / (f6 - f5));
        somaBarChartHorizontalScaleHelper.ToggleMessageCompanion((((f5 * somaBarChartHorizontalScaleHelper.WakelockPlusApi()) + somaBarChartHorizontalScaleHelper.ArtificialStackFrames().top) + somaBarChartHorizontalScaleHelper._BOUNDARY()) - somaBarChartHorizontalScaleHelper.CoroutineDebuggingKt());
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SomaBarChartHorizontalScaleHelper somaBarChartHorizontalScaleHelper = (SomaBarChartHorizontalScaleHelper) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        float f = somaBarChartHorizontalScaleHelper.IsEnabledMessage;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return Float.valueOf(f);
    }

    private float _BOUNDARY() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        float f = this.FlutterError;
        int i4 = i3 + 101;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return f;
        }
        throw null;
    }

    private boolean _CREATION() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 25;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.ToggleMessageCompanion;
        int i5 = i2 + 33;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    private float ICustomTabsCallback() {
        float f;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 7;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            f = this.WakelockPlusApi;
            int i4 = 98 / 0;
        } else {
            f = this.WakelockPlusApi;
        }
        int i5 = i2 + 65;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 18 / 0;
        }
        return f;
    }

    private float ColorUtils(int p0) {
        return ((Float) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this, Integer.valueOf(p0)}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1489275797, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1489275800, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).floatValue();
    }

    @Override // br.com.xpinc.soma.chart.barchart.helper.SomaBarChartScaleHelper
    public final RectF ColorUtilsCompanion(int p0) {
        return (RectF) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this, Integer.valueOf(p0)}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -614070195, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 614070195, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    private float CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        float f = this.ColorUtils;
        int i5 = i3 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    private SomaBarChartLabelStyle WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 17;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        SomaBarChartLabelStyle somaBarChartLabelStyle = this.Messages_gKt;
        int i4 = i2 + 89;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return somaBarChartLabelStyle;
    }

    private float WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return ((Float) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1137705277, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1137705275, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).floatValue();
    }

    private RectF ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ToggleMessage;
        }
        throw null;
    }

    private float WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return ((Float) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -755987170, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 755987174, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion())).floatValue();
    }

    @Override // br.com.xpinc.soma.chart.barchart.helper.SomaBarChartScaleHelper
    public final SomaBarChartAdapter ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 7;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        SomaBarChartAdapter somaBarChartAdapter = this.IsEnabledMessageCompanion;
        int i5 = i2 + 93;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return somaBarChartAdapter;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        static {
            int[] iArr = new int[SomaBarChartLabelStyle.values().length];
            try {
                iArr[SomaBarChartLabelStyle.IsEnabledMessageCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SomaBarChartLabelStyle.IsEnabledMessage.ordinal()] = 2;
                int i = ColorUtilsCompanion + 43;
                ColorUtils = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = ColorUtils + 79;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static float IsEnabledMessage(float p0, float p1, float p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 43;
        Messages_gKt = i3 % 128;
        float f = p0 - p1;
        float f2 = i3 % 2 != 0 ? f + (p2 - 100.0f) : f * (p2 / 100.0f);
        int i4 = i2 + 59;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return f2;
    }

    private final void WakelockPlusApiCompanion() {
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 386589392, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -386589391, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }
}
