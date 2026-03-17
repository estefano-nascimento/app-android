package br.com.xp.xpcharts.chart.scale;

import android.graphics.RectF;
import br.com.xp.xpcharts.chart.adapter.ChartAdapter;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\rR\u0017\u0010\u0010\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\f\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000fR\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u000f"}, d2 = {"Lbr/com/xp/xpcharts/chart/scale/ScaleHelper;", "", "Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;", "p0", "Landroid/graphics/RectF;", "p1", "", "p2", "", "p3", "<init>", "(Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;Landroid/graphics/RectF;FZ)V", "IsEnabledMessageCompanion", "(F)F", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "()F", "", "ColorUtils", "I", "IsEnabledMessage", "WakelockPlusApiCompanion", "ToggleMessage", "ToggleMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScaleHelper {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final float IsEnabledMessage;

    public ScaleHelper(ChartAdapter chartAdapter, RectF rectF, float f, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(chartAdapter, "");
        Intrinsics.checkNotNullParameter(rectF, "");
        float f2 = rectF.left;
        float f3 = rectF.top;
        f = z ? 0.0f : f;
        float fWidth = rectF.width() - f;
        this.ColorUtilsCompanion = fWidth;
        float fHeight = rectF.height() - f;
        this.FlutterError = fHeight;
        this.IsEnabledMessageCompanion = chartAdapter.IsEnabledMessageCompanion();
        RectF rectFColorUtilsCompanion = chartAdapter.ColorUtilsCompanion();
        int i2 = -1;
        if (rectFColorUtilsCompanion.width() == 0.0f) {
            int i3 = Messages_gKt + 31;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 17 / 0;
            }
            int i5 = 2 % 2;
            i = -1;
        } else {
            i = 0;
        }
        float f4 = i;
        if (rectFColorUtilsCompanion.height() == 0.0f) {
            int i6 = Messages_gKt + 49;
            WakelockPlusApi = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 2;
            }
        } else {
            i2 = 0;
        }
        rectFColorUtilsCompanion.inset(f4, i2);
        float f5 = rectFColorUtilsCompanion.left;
        float f6 = rectFColorUtilsCompanion.right;
        float f7 = rectFColorUtilsCompanion.top;
        float f8 = rectFColorUtilsCompanion.bottom;
        float f9 = fWidth / (f6 - f5);
        this.ColorUtils = f9;
        float f10 = f / 2.0f;
        this.ToggleMessage = (f2 - (f5 * f9)) + f10;
        float f11 = fHeight / (f8 - f7);
        this.IsEnabledMessage = f11;
        this.WakelockPlusApiCompanion = (f7 * f11) + f3 + f10;
        int i8 = WakelockPlusApi + 25;
        Messages_gKt = i8 % 128;
        int i9 = i8 % 2;
    }

    public final float FlutterError(float p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        float f = this.FlutterError;
        return i3 != 0 ? (f % (p0 % this.IsEnabledMessage)) * this.WakelockPlusApiCompanion : (f - (p0 * this.IsEnabledMessage)) + this.WakelockPlusApiCompanion;
    }

    public final float IsEnabledMessageCompanion(float p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 71;
        Messages_gKt = i3 % 128;
        float f = (i3 % 2 != 0 ? p0 / this.ColorUtils : p0 * this.ColorUtils) + this.ToggleMessage;
        int i4 = i2 + 11;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return f;
    }

    public final float ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
