package br.com.xpinc.stock.widget.xpviewcomponents.chart.helper;

import android.graphics.RectF;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\rR\u0011\u0010\u0010\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0011\u0010\u000e\u001a\u00020\u00138\u0006¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScaleHelper;", "", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/adapter/SimpleChartAdapter;", "p0", "Landroid/graphics/RectF;", "p1", "", "p2", "", "p3", "<init>", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/adapter/SimpleChartAdapter;Landroid/graphics/RectF;FZ)V", "FlutterError", "(F)F", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "ColorUtils", "ColorUtilsCompanion", "", "I", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Messages_gKt", "ToggleMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScaleHelper {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final float ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final float ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final float FlutterError;

    public ScaleHelper(SimpleChartAdapter simpleChartAdapter, RectF rectF, float f, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(simpleChartAdapter, "");
        Intrinsics.checkNotNullParameter(rectF, "");
        float f2 = rectF.left;
        float f3 = rectF.top;
        if (z) {
            int i2 = ToggleMessageCompanion + 13;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            f = 0.0f;
        }
        float fWidth = rectF.width() - f;
        this.IsEnabledMessage = fWidth;
        float fHeight = rectF.height() - f;
        this.ColorUtilsCompanion = fHeight;
        this.IsEnabledMessageCompanion = simpleChartAdapter.IsEnabledMessageCompanion();
        RectF rectFIsEnabledMessage = simpleChartAdapter.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(rectFIsEnabledMessage, "");
        int i5 = -1;
        if (rectFIsEnabledMessage.width() == 0.0f) {
            i = -1;
        } else {
            int i6 = 2 % 2;
            i = 0;
        }
        float f4 = i;
        if (rectFIsEnabledMessage.height() == 0.0f) {
            int i7 = ToggleMessageCompanion + 33;
            ToggleMessage = i7 % 128;
            if (i7 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        } else {
            i5 = 0;
        }
        rectFIsEnabledMessage.inset(f4, i5);
        float f5 = rectFIsEnabledMessage.left;
        float f6 = rectFIsEnabledMessage.top;
        float f7 = rectFIsEnabledMessage.right;
        float f8 = rectFIsEnabledMessage.bottom;
        float f9 = fWidth / (f7 - f5);
        this.ColorUtils = f9;
        float f10 = f / 2.0f;
        this.ToggleMessageCompanion = (f2 - (f5 * f9)) + f10;
        float f11 = fHeight / (f8 - f6);
        this.FlutterError = f11;
        this.ToggleMessage = (f6 * f11) + f3 + f10;
    }

    public final float IsEnabledMessageCompanion(float p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 63;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        float f = this.ColorUtilsCompanion;
        return i3 == 0 ? (f / (p0 - this.FlutterError)) % this.ToggleMessage : (f - (p0 * this.FlutterError)) + this.ToggleMessage;
    }

    public final float FlutterError(float p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        float f = this.ColorUtils;
        return i3 != 0 ? (p0 + f) / this.ToggleMessageCompanion : (p0 * f) + this.ToggleMessageCompanion;
    }
}
