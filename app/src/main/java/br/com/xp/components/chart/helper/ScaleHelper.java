package br.com.xp.components.chart.helper;

import android.graphics.RectF;
import br.com.xp.components.chart.adapter.SimpleChartAdapter;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\rR\u0011\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0011\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u0011\u0010\f\u001a\u00020\u00128\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010"}, d2 = {"Lbr/com/xp/components/chart/helper/ScaleHelper;", "", "Lbr/com/xp/components/chart/adapter/SimpleChartAdapter;", "p0", "Landroid/graphics/RectF;", "p1", "", "p2", "", "p3", "<init>", "(Lbr/com/xp/components/chart/adapter/SimpleChartAdapter;Landroid/graphics/RectF;FZ)V", "IsEnabledMessageCompanion", "(F)F", "IsEnabledMessage", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "", "FlutterError", "I", "ToggleMessage", "ToggleMessageCompanion", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScaleHelper {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final float ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;
    private final float IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final float ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final float FlutterError;

    public ScaleHelper(SimpleChartAdapter simpleChartAdapter, RectF rectF, float f, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(simpleChartAdapter, "");
        Intrinsics.checkNotNullParameter(rectF, "");
        float f2 = rectF.left;
        float f3 = rectF.top;
        f = z ? 0.0f : f;
        float fWidth = rectF.width() - f;
        this.ColorUtilsCompanion = fWidth;
        float fHeight = rectF.height() - f;
        this.ColorUtils = fHeight;
        this.IsEnabledMessageCompanion = simpleChartAdapter.ColorUtilsCompanion();
        RectF rectFColorUtils = simpleChartAdapter.ColorUtils();
        Intrinsics.checkNotNullExpressionValue(rectFColorUtils, "");
        int i2 = 0;
        if (rectFColorUtils.width() == 0.0f) {
            int i3 = ToggleMessageCompanion + 121;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            i = -1;
        } else {
            i = 0;
        }
        float f4 = i;
        if (rectFColorUtils.height() == 0.0f) {
            i2 = -1;
        } else {
            int i6 = WakelockPlusApiCompanion + 121;
            ToggleMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 2;
            }
        }
        rectFColorUtils.inset(f4, i2);
        float f5 = rectFColorUtils.left;
        float f6 = rectFColorUtils.top;
        float f7 = rectFColorUtils.right;
        float f8 = rectFColorUtils.bottom;
        float f9 = fWidth / (f7 - f5);
        this.IsEnabledMessage = f9;
        float f10 = f / 2.0f;
        this.ToggleMessageCompanion = (f2 - (f5 * f9)) + f10;
        float f11 = fHeight / (f8 - f6);
        this.FlutterError = f11;
        this.ToggleMessage = (f6 * f11) + f3 + f10;
    }

    public final float IsEnabledMessage(float p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 17;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        float f = (this.ColorUtils - (p0 * this.FlutterError)) + this.ToggleMessage;
        int i5 = i2 + 89;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 69 / 0;
        }
        return f;
    }

    public final float IsEnabledMessageCompanion(float p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        float f = (p0 * this.IsEnabledMessage) + this.ToggleMessageCompanion;
        int i5 = i3 + 67;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }
}
