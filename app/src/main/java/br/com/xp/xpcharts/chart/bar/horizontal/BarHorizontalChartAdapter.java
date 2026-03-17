package br.com.xp.xpcharts.chart.bar.horizontal;

import android.graphics.RectF;
import br.com.xp.xpcharts.chart.adapter.ChartAdapter;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\u00020\u00028\u0006@\u0007X\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u000b\u001a\u00020\u00028\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u0010\u0010\r\"\u0004\b\u0010\u0010\u000fR*\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0015R\u0014\u0010\u0014\u001a\u00020\u00168WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0017"}, d2 = {"Lbr/com/xp/xpcharts/chart/bar/horizontal/BarHorizontalChartAdapter;", "Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;", "", "p0", "p1", "p2", "<init>", "(FFF)V", "", "WakelockPlusApiCompanion", "()Ljava/lang/Float;", "ColorUtilsCompanion", "(I)F", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "(F)V", "ColorUtils", "FlutterError", "ToggleMessageCompanion", "()F", "IsEnabledMessage", "()I", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BarHorizontalChartAdapter extends ChartAdapter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private float ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private float ColorUtils;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BarHorizontalChartAdapter(float f, float f2, float f3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ToggleMessageCompanion + 63;
            int i3 = i2 % 128;
            WakelockPlusApi = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 87;
            ToggleMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            int i7 = 2 % 2;
            f2 = -100.0f;
        }
        if ((i & 4) != 0) {
            int i8 = WakelockPlusApi + 77;
            ToggleMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i9 = 2 % 2;
            f3 = 100.0f;
        }
        this(f, f2, f3);
    }

    public final /* synthetic */ Object getItem(int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 85;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        Float fWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        int i5 = WakelockPlusApi + 109;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return fWakelockPlusApiCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public BarHorizontalChartAdapter(float f, float f2, float f3) {
        this.IsEnabledMessageCompanion = f2;
        this.ColorUtilsCompanion = f3;
        this.ColorUtils = f;
    }

    public final void IsEnabledMessage(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils = f;
        ColorUtils();
        int i4 = ToggleMessageCompanion + 123;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public final RectF ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        RectF rectFFlutterError = FlutterError(this.IsEnabledMessageCompanion, 1.0f, this.ColorUtilsCompanion, 0.0f);
        int i4 = ToggleMessageCompanion + 39;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return rectFFlutterError;
    }

    private Float WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Float fValueOf = Float.valueOf(this.ColorUtils);
        int i4 = ToggleMessageCompanion + 47;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return fValueOf;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/xpcharts/chart/bar/horizontal/BarHorizontalChartAdapter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void ColorUtils(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 47;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.ColorUtilsCompanion = f;
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 45;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessageCompanion(float f) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        this.IsEnabledMessageCompanion = f;
        int i5 = i3 + 73;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public final float ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 1;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 75;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 1.0f;
    }

    public final float ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        throw null;
    }

    @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 97;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 59;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 1;
    }

    public BarHorizontalChartAdapter() {
        this(0.0f, 0.0f, 0.0f, 7, null);
    }

    static {
        int i = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
