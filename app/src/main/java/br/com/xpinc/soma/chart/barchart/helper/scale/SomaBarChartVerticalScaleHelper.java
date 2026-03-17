package br.com.xpinc.soma.chart.barchart.helper.scale;

import android.graphics.RectF;
import br.com.xpinc.credit.servicecore.R;
import br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter;
import br.com.xpinc.soma.chart.barchart.helper.SomaBarChartScaleHelper;
import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLabelStyle;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.ui.common.PresentationObserver;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0015\b\u0000\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0012\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0010\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0010\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010 \u001a\u0004\b\u0018\u0010!R\u0014\u0010\u0016\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\"R\u001a\u0010\u0012\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001b\u0010\"\u001a\u0004\b#\u0010\u001cR\u001a\u0010\u0018\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b$\u0010\u001cR\u001a\u0010\u0014\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0018\u0010\"\u001a\u0004\b%\u0010\u001cR\u001a\u0010&\u001a\u00020\t8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u001b\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b+\u0010\u001cR\u001a\u0010*\u001a\u00020\f8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0014\u0010,\u001a\u0004\b-\u0010.R*\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00178\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010/\u001a\u0004\b0\u00101\"\u0004\b\u0018\u00102"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/helper/scale/SomaBarChartVerticalScaleHelper;", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;", "Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;", "p0", "", "p1", "p2", "p3", "p4", "", "p5", "p6", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;", "p7", "<init>", "(Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;FFFFZFLbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;)V", "ColorUtils", "(F)F", "IsEnabledMessageCompanion", "", "FlutterError", "(I)F", "IsEnabledMessage", "Landroid/graphics/RectF;", "ColorUtilsCompanion", "(I)Landroid/graphics/RectF;", "(FI)F", "WakelockPlusApiCompanion", "()F", "", "ToggleMessage", "()V", "Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;", "()Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;", CoreConstants.Wrapper.Type.FLUTTER, "ICustomTabsCallback", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApi", "Z", "CoroutineDebuggingKt", "()Z", "ToggleMessageCompanion", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;", "ArtificialStackFrames", "()Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;", "Landroid/graphics/RectF;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Landroid/graphics/RectF;", "(Landroid/graphics/RectF;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBarChartVerticalScaleHelper extends SomaBarChartScaleHelper {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final float IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SomaBarChartLabelStyle ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private RectF ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SomaBarChartAdapter ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final float WakelockPlusApiCompanion;
    private final boolean WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        float fFlutterError;
        int i7 = ~i6;
        int i8 = ~i4;
        int i9 = (~(i7 | i2)) | (~(i7 | i8));
        int i10 = ~i2;
        int i11 = (~(i4 | i10 | i6)) | i9;
        int i12 = ~(i8 | i10);
        int i13 = i2 + i6 + i + ((-1228711472) * i3) + ((-141981132) * i5);
        int i14 = i13 * i13;
        int i15 = (((-639131287) * i2) - 2072313856) + (1118068377 * i6) + (i11 * (-1268883816)) + ((-1757199664) * i9) + ((-1268883816) * i12) + ((-1908015104) * i) + ((-287309824) * i3) + ((-1573388288) * i5) + ((-2138374144) * i14);
        int i16 = ((i2 * (-646461497)) - 273503129) + (i6 * (-646460521)) + (i11 * 488) + (i9 * (-976)) + (i12 * 488) + (i * (-646461009)) + (i3 * 1623110960) + (i5 * (-2035004020)) + (i14 * 33882112);
        int i17 = i15 + (i16 * i16 * (-1051394048));
        if (i17 == 1) {
            return FlutterError(objArr);
        }
        if (i17 != 2) {
            return i17 != 3 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
        }
        SomaBarChartVerticalScaleHelper somaBarChartVerticalScaleHelper = (SomaBarChartVerticalScaleHelper) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i18 = 2 % 2;
        int i19 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        Messages_gKt = i19 % 128;
        int i20 = i19 % 2;
        if (((Boolean) SomaBarChartAdapter.ColorUtils(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), -1935953823, 1935953823, new Object[]{somaBarChartVerticalScaleHelper.ColorUtilsCompanion(), Integer.valueOf(iIntValue)})).booleanValue() || !somaBarChartVerticalScaleHelper.CoroutineDebuggingKt()) {
            fFlutterError = somaBarChartVerticalScaleHelper.ColorUtilsCompanion().FlutterError(iIntValue);
        } else {
            int i21 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
            Messages_gKt = i21 % 128;
            int i22 = i21 % 2;
            fFlutterError = somaBarChartVerticalScaleHelper.ColorUtilsCompanion().WakelockPlusApi();
        }
        float fIsEnabledMessageCompanion = fFlutterError >= 0.0f ? somaBarChartVerticalScaleHelper.IsEnabledMessageCompanion(somaBarChartVerticalScaleHelper.ColorUtilsCompanion().ColorUtilsCompanion()) - somaBarChartVerticalScaleHelper.WakelockPlusApiCompanion() : somaBarChartVerticalScaleHelper.IsEnabledMessageCompanion(somaBarChartVerticalScaleHelper.ColorUtilsCompanion().ColorUtilsCompanion()) + somaBarChartVerticalScaleHelper.WakelockPlusApiCompanion();
        int i23 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        Messages_gKt = i23 % 128;
        int i24 = i23 % 2;
        return Float.valueOf(fIsEnabledMessageCompanion);
    }

    public SomaBarChartVerticalScaleHelper(SomaBarChartAdapter somaBarChartAdapter, float f, float f2, float f3, float f4, boolean z, float f5, SomaBarChartLabelStyle somaBarChartLabelStyle) {
        Intrinsics.checkNotNullParameter(somaBarChartAdapter, "");
        Intrinsics.checkNotNullParameter(somaBarChartLabelStyle, "");
        this.ColorUtils = somaBarChartAdapter;
        this.IsEnabledMessage = f;
        this.IsEnabledMessageCompanion = f2;
        this.ColorUtilsCompanion = f3;
        this.FlutterError = f4;
        this.WakelockPlusApi = z;
        this.WakelockPlusApiCompanion = f5;
        this.ToggleMessageCompanion = somaBarChartLabelStyle;
        this.ToggleMessage = new RectF();
    }

    @Override // br.com.xpinc.soma.chart.barchart.helper.SomaBarChartScaleHelper
    public final void ColorUtilsCompanion(RectF rectF) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rectF, "");
        this.ToggleMessage = rectF;
        IsEnabledMessageCompanion(R.raw.IsEnabledMessage(), -1392920125, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1392920126, new Object[]{this});
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.soma.chart.barchart.helper.SomaBarChartScaleHelper
    public final float ColorUtils(float p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        float fFlutterError = (p0 * FlutterError()) + Messages_gKt();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return fFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.soma.chart.barchart.helper.SomaBarChartScaleHelper
    public final float IsEnabledMessageCompanion(float p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        float fIsEnabledMessage = (IsEnabledMessage() - (p0 * WakelockPlusApi())) + ToggleMessageCompanion() + (ICustomTabsCallback() / 2.0f);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return fIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private float FlutterError(int p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(ColorUtilsCompanion().IsEnabledMessageCompanion(p0)) % (((Float) IsEnabledMessageCompanion(R.raw.IsEnabledMessage(), -1584374497, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1584374500, new Object[]{this})).floatValue() / 2.0f);
        }
        return ColorUtils(ColorUtilsCompanion().IsEnabledMessageCompanion(p0)) - (((Float) IsEnabledMessageCompanion(R.raw.IsEnabledMessage(), -1584374497, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1584374500, new Object[]{this})).floatValue() / 2.0f);
    }

    private static final float IsEnabledMessage(SomaBarChartVerticalScaleHelper somaBarChartVerticalScaleHelper, float f) {
        float fWakelockPlusApiCompanionExternalSyntheticLambda1;
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            float fIsEnabledMessageCompanion = somaBarChartVerticalScaleHelper.IsEnabledMessageCompanion(f);
            if (fIsEnabledMessageCompanion >= somaBarChartVerticalScaleHelper.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
                Messages_gKt = i3 % 128;
                fWakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 2 != 0 ? fIsEnabledMessageCompanion % somaBarChartVerticalScaleHelper.WakelockPlusApiCompanionExternalSyntheticLambda1() : fIsEnabledMessageCompanion - somaBarChartVerticalScaleHelper.WakelockPlusApiCompanionExternalSyntheticLambda1();
            } else {
                fWakelockPlusApiCompanionExternalSyntheticLambda1 = somaBarChartVerticalScaleHelper.WakelockPlusApiCompanionExternalSyntheticLambda1() - fIsEnabledMessageCompanion;
            }
            int i4 = Messages_gKt + 91;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            if (i4 % 2 != 0) {
                return fWakelockPlusApiCompanionExternalSyntheticLambda1;
            }
            obj.hashCode();
            throw null;
        }
        somaBarChartVerticalScaleHelper.IsEnabledMessageCompanion(f);
        somaBarChartVerticalScaleHelper.WakelockPlusApiCompanionExternalSyntheticLambda1();
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private float IsEnabledMessageCompanion(int r14) {
        /*
            r13 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.chart.barchart.helper.scale.SomaBarChartVerticalScaleHelper.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 47
            int r2 = r1 % 128
            br.com.xpinc.soma.chart.barchart.helper.scale.SomaBarChartVerticalScaleHelper.Messages_gKt = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            r4 = 0
            if (r1 != 0) goto L94
            br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter r1 = r13.ColorUtilsCompanion()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r14)
            java.lang.Object[] r12 = new java.lang.Object[r0]
            r12[r3] = r1
            r12[r2] = r5
            int r6 = com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion()
            int r7 = com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion()
            int r9 = com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion()
            int r8 = com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion()
            r11 = 1935953823(0x73644f9f, float:1.8088663E31)
            r10 = -1935953823(0xffffffff8c9bb061, float:-2.3987686E-31)
            java.lang.Object r1 = br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter.ColorUtils(r6, r7, r8, r9, r10, r11, r12)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L42
            goto L5c
        L42:
            int r1 = br.com.xpinc.soma.chart.barchart.helper.scale.SomaBarChartVerticalScaleHelper.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 69
            int r2 = r1 % 128
            br.com.xpinc.soma.chart.barchart.helper.scale.SomaBarChartVerticalScaleHelper.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L8d
            boolean r1 = r13.CoroutineDebuggingKt()
            if (r1 == 0) goto L5c
            br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter r14 = r13.ColorUtilsCompanion()
            float r14 = r14.WakelockPlusApi()
            goto L64
        L5c:
            br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter r1 = r13.ColorUtilsCompanion()
            float r14 = r1.FlutterError(r14)
        L64:
            r1 = 0
            int r1 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r1 < 0) goto L77
            int r1 = br.com.xpinc.soma.chart.barchart.helper.scale.SomaBarChartVerticalScaleHelper.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.soma.chart.barchart.helper.scale.SomaBarChartVerticalScaleHelper.Messages_gKt = r2
            int r1 = r1 % r0
            float r14 = IsEnabledMessage(r13, r14)
            goto L8c
        L77:
            float r14 = r13.IsEnabledMessageCompanion(r14)
            float r1 = r13.WakelockPlusApiCompanionExternalSyntheticLambda1()
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 * r2
            float r14 = r14 + r1
            int r1 = br.com.xpinc.soma.chart.barchart.helper.scale.SomaBarChartVerticalScaleHelper.Messages_gKt
            int r1 = r1 + 65
            int r2 = r1 % 128
            br.com.xpinc.soma.chart.barchart.helper.scale.SomaBarChartVerticalScaleHelper.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
        L8c:
            return r14
        L8d:
            r13.CoroutineDebuggingKt()
            r4.hashCode()
            throw r4
        L94:
            br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter r1 = r13.ColorUtilsCompanion()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object[] r11 = new java.lang.Object[r0]
            r11[r3] = r1
            r11[r2] = r14
            int r5 = com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion()
            int r6 = com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion()
            int r8 = com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion()
            int r7 = com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion()
            r10 = 1935953823(0x73644f9f, float:1.8088663E31)
            r9 = -1935953823(0xffffffff8c9bb061, float:-2.3987686E-31)
            java.lang.Object r14 = br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter.ColorUtils(r5, r6, r7, r8, r9, r10, r11)
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            r14.booleanValue()
            r4.hashCode()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.chart.barchart.helper.scale.SomaBarChartVerticalScaleHelper.IsEnabledMessageCompanion(int):float");
    }

    private float IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        float fColorUtils = ColorUtils(ColorUtilsCompanion().IsEnabledMessageCompanion(p0)) + (((Float) IsEnabledMessageCompanion(R.raw.IsEnabledMessage(), -1584374497, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1584374500, new Object[]{this})).floatValue() / 2.0f);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return fColorUtils;
    }

    @Override // br.com.xpinc.soma.chart.barchart.helper.SomaBarChartScaleHelper
    public final RectF ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        float fFloatValue = ((Float) IsEnabledMessageCompanion(R.raw.IsEnabledMessage(), -1029406711, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1029406713, new Object[]{this, Integer.valueOf(p0)})).floatValue();
        RectF rectF = new RectF(FlutterError(p0), ((Float) IsEnabledMessageCompanion(R.raw.IsEnabledMessage(), -866027587, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 866027587, new Object[]{this, Float.valueOf(fFloatValue), Integer.valueOf(p0)})).floatValue(), IsEnabledMessage(p0), fFloatValue);
        int i2 = Messages_gKt + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return rectF;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        float fFloatValue;
        SomaBarChartVerticalScaleHelper somaBarChartVerticalScaleHelper = (SomaBarChartVerticalScaleHelper) objArr[0];
        float fFloatValue2 = ((Number) objArr[1]).floatValue();
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        float fIsEnabledMessageCompanion = somaBarChartVerticalScaleHelper.IsEnabledMessageCompanion(iIntValue);
        float fMax = Math.max(fIsEnabledMessageCompanion, fFloatValue2) - Math.min(fIsEnabledMessageCompanion, fFloatValue2);
        if (fMax >= ((Float) IsEnabledMessageCompanion(R.raw.IsEnabledMessage(), -1584374497, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1584374500, new Object[]{somaBarChartVerticalScaleHelper})).floatValue()) {
            int i4 = Messages_gKt + 105;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            if (i4 % 2 != 0) {
                return Float.valueOf(fIsEnabledMessageCompanion);
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (somaBarChartVerticalScaleHelper.ColorUtilsCompanion().FlutterError(iIntValue) >= 0.0f) {
            int i5 = Messages_gKt + 9;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            if (i5 % 2 == 0) {
                fFloatValue = fIsEnabledMessageCompanion % (((Float) IsEnabledMessageCompanion(R.raw.IsEnabledMessage(), -1584374497, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1584374500, new Object[]{somaBarChartVerticalScaleHelper})).floatValue() / fMax);
            } else {
                fFloatValue = fIsEnabledMessageCompanion - (((Float) IsEnabledMessageCompanion(R.raw.IsEnabledMessage(), -1584374497, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1584374500, new Object[]{somaBarChartVerticalScaleHelper})).floatValue() + fMax);
            }
        } else {
            fFloatValue = fIsEnabledMessageCompanion + (((Float) IsEnabledMessageCompanion(R.raw.IsEnabledMessage(), -1584374497, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1584374500, new Object[]{somaBarChartVerticalScaleHelper})).floatValue() - fMax);
        }
        return Float.valueOf(fFloatValue);
    }

    private final float WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        int i4 = WhenMappings.$EnumSwitchMapping$0[ArtificialStackFrames().ordinal()];
        if (i4 != 1) {
            int i5 = Messages_gKt + 49;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            if (i5 % 2 != 0 ? i4 != 2 : i4 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return WakelockPlusApiCompanionExternalSyntheticLambda1() * 2.0f;
        }
        return WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        float fWakelockPlusApiCompanionExternalSyntheticLambda1;
        float f;
        SomaBarChartVerticalScaleHelper somaBarChartVerticalScaleHelper = (SomaBarChartVerticalScaleHelper) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        if (somaBarChartVerticalScaleHelper.ArtificialStackFrames() == SomaBarChartLabelStyle.IsEnabledMessage) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            fWakelockPlusApiCompanionExternalSyntheticLambda1 = somaBarChartVerticalScaleHelper.WakelockPlusApiCompanionExternalSyntheticLambda1() * 2.0f;
        } else {
            fWakelockPlusApiCompanionExternalSyntheticLambda1 = (somaBarChartVerticalScaleHelper.WakelockPlusApiCompanionExternalSyntheticLambda1() * 2.0f) + somaBarChartVerticalScaleHelper.WakelockPlusApiCompanioncodec2();
            int i6 = Messages_gKt + 21;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
            int i7 = i6 % 2;
        }
        somaBarChartVerticalScaleHelper.ColorUtilsCompanion(somaBarChartVerticalScaleHelper.WakelockPlusApiCompanionExternalSyntheticLambda0().width());
        somaBarChartVerticalScaleHelper.FlutterError((somaBarChartVerticalScaleHelper.WakelockPlusApiCompanionExternalSyntheticLambda0().height() - fWakelockPlusApiCompanionExternalSyntheticLambda1) - somaBarChartVerticalScaleHelper.ICustomTabsCallback());
        RectF rectFIsEnabledMessageCompanion = somaBarChartVerticalScaleHelper.ColorUtilsCompanion().IsEnabledMessageCompanion();
        if (rectFIsEnabledMessageCompanion.width() == 0.0f) {
            int i8 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
            Messages_gKt = i8 % 128;
            if (i8 % 2 != 0) {
                throw null;
            }
            f = -1.0f;
        } else {
            int i9 = Messages_gKt + 51;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i9 % 128;
            int i10 = i9 % 2;
            f = 0.0f;
        }
        rectFIsEnabledMessageCompanion.inset(f, rectFIsEnabledMessageCompanion.height() == 0.0f ? -1.0f : 0.0f);
        float f2 = rectFIsEnabledMessageCompanion.left;
        float f3 = rectFIsEnabledMessageCompanion.right;
        float f4 = rectFIsEnabledMessageCompanion.top;
        float f5 = rectFIsEnabledMessageCompanion.bottom;
        somaBarChartVerticalScaleHelper.IsEnabledMessage(somaBarChartVerticalScaleHelper.ColorUtils() / (f3 - f2));
        somaBarChartVerticalScaleHelper.WakelockPlusApiCompanion(somaBarChartVerticalScaleHelper.WakelockPlusApiCompanionExternalSyntheticLambda0().left - (f2 * somaBarChartVerticalScaleHelper.FlutterError()));
        somaBarChartVerticalScaleHelper.Messages_gKt(somaBarChartVerticalScaleHelper.IsEnabledMessage() / (f5 - f4));
        somaBarChartVerticalScaleHelper.ToggleMessageCompanion((f4 * somaBarChartVerticalScaleHelper.WakelockPlusApi()) + somaBarChartVerticalScaleHelper.WakelockPlusApiCompanionExternalSyntheticLambda0().top + ((somaBarChartVerticalScaleHelper.ICustomTabsCallback() - ((Float) IsEnabledMessageCompanion(R.raw.IsEnabledMessage(), -1584374497, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1584374500, new Object[]{somaBarChartVerticalScaleHelper})).floatValue()) / 2.0f));
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SomaBarChartVerticalScaleHelper somaBarChartVerticalScaleHelper = (SomaBarChartVerticalScaleHelper) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        float f = somaBarChartVerticalScaleHelper.ColorUtilsCompanion;
        int i5 = i2 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return Float.valueOf(f);
        }
        int i6 = 7 / 0;
        return Float.valueOf(f);
    }

    private float ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        float f = this.IsEnabledMessageCompanion;
        int i5 = i3 + 67;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    private boolean CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.WakelockPlusApi;
        int i4 = i3 + 65;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    private float WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        float f = this.WakelockPlusApiCompanion;
        int i4 = i2 + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return f;
        }
        throw null;
    }

    private float WakelockPlusApiCodec() {
        return ((Float) IsEnabledMessageCompanion(R.raw.IsEnabledMessage(), -1584374497, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1584374500, new Object[]{this})).floatValue();
    }

    private SomaBarChartLabelStyle ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        SomaBarChartLabelStyle somaBarChartLabelStyle = this.ToggleMessageCompanion;
        int i5 = i3 + 51;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return somaBarChartLabelStyle;
    }

    private RectF WakelockPlusApiCompanionExternalSyntheticLambda0() {
        RectF rectF;
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            rectF = this.ToggleMessage;
            int i4 = 35 / 0;
        } else {
            rectF = this.ToggleMessage;
        }
        int i5 = i2 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return rectF;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private float ColorUtils(int p0) {
        return ((Float) IsEnabledMessageCompanion(R.raw.IsEnabledMessage(), -1029406711, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1029406713, new Object[]{this, Integer.valueOf(p0)})).floatValue();
    }

    private float WakelockPlusApiCompanionExternalSyntheticLambda1() {
        float f;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 != 0) {
            f = this.FlutterError;
            int i4 = 98 / 0;
        } else {
            f = this.FlutterError;
        }
        int i5 = i3 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 69 / 0;
        }
        return f;
    }

    @Override // br.com.xpinc.soma.chart.barchart.helper.SomaBarChartScaleHelper
    public final SomaBarChartAdapter ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[SomaBarChartLabelStyle.values().length];
            try {
                iArr[SomaBarChartLabelStyle.IsEnabledMessageCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SomaBarChartLabelStyle.IsEnabledMessage.ordinal()] = 2;
                int i = IsEnabledMessageCompanion + 75;
                FlutterError = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = FlutterError + 103;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        }
    }

    private final float ColorUtilsCompanion(float p0, int p1) {
        return ((Float) IsEnabledMessageCompanion(R.raw.IsEnabledMessage(), -866027587, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 866027587, new Object[]{this, Float.valueOf(p0), Integer.valueOf(p1)})).floatValue();
    }

    private final void ToggleMessage() {
        IsEnabledMessageCompanion(R.raw.IsEnabledMessage(), -1392920125, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1392920126, new Object[]{this});
    }
}
