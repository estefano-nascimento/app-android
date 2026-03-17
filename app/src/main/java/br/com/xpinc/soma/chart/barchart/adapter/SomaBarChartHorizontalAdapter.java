package br.com.xpinc.soma.chart.barchart.adapter;

import android.graphics.RectF;
import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineVO;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\f\u001a\u00020\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0011\u001a\u00020\u00178WX\u0097\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\f\u0010\u0019"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartHorizontalAdapter;", "Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;", "", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineVO;", "p0", "", "p1", "<init>", "(Ljava/util/List;F)V", "", "FlutterError", "(I)F", "IsEnabledMessageCompanion", "", "WakelockPlusApiCompanion", "()V", "Ljava/util/List;", "IsEnabledMessage", "()Ljava/util/List;", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "ToggleMessageCompanion", "()F", "Landroid/graphics/RectF;", "Lkotlin/Lazy;", "()Landroid/graphics/RectF;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBarChartHorizontalAdapter extends SomaBarChartAdapter {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<SomaBarChartLineVO> ColorUtils;

    public SomaBarChartHorizontalAdapter(List<SomaBarChartLineVO> list, float f) {
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtils = list;
        this.IsEnabledMessageCompanion = f;
        WakelockPlusApiCompanion();
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartHorizontalAdapter$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                RectF rectFColorUtils;
                int i = 2 % 2;
                int i2 = ColorUtils + 53;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    rectFColorUtils = SomaBarChartHorizontalAdapter.ColorUtils(this.IsEnabledMessageCompanion);
                    int i3 = 62 / 0;
                } else {
                    rectFColorUtils = SomaBarChartHorizontalAdapter.ColorUtils(this.IsEnabledMessageCompanion);
                }
                int i4 = ColorUtils + 77;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return rectFColorUtils;
            }
        });
    }

    @Override // br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter
    public final RectF IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RectF rectF = (RectF) this.IsEnabledMessage.getValue();
        int i4 = ColorUtilsCompanion + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return rectF;
    }

    private static final RectF IsEnabledMessageCompanion(SomaBarChartHorizontalAdapter somaBarChartHorizontalAdapter) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaBarChartHorizontalAdapter, "");
        float fColorUtilsCompanion = somaBarChartHorizontalAdapter.ColorUtilsCompanion();
        int iMessages_gKt = somaBarChartHorizontalAdapter.Messages_gKt();
        int i4 = ColorUtilsCompanion + 111;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 3;
        }
        float fMin = Float.MAX_VALUE;
        float fMax = -3.4028235E38f;
        float fMax2 = fColorUtilsCompanion;
        for (int i6 = 0; i6 < iMessages_gKt; i6++) {
            float fIsEnabledMessageCompanion = somaBarChartHorizontalAdapter.IsEnabledMessageCompanion(i6);
            fColorUtilsCompanion = Math.min(fColorUtilsCompanion, fIsEnabledMessageCompanion);
            fMax2 = Math.max(fMax2, fIsEnabledMessageCompanion);
            float fFlutterError = somaBarChartHorizontalAdapter.FlutterError(i6);
            fMin = Math.min(fMin, fFlutterError);
            fMax = Math.max(fMax, fFlutterError);
        }
        return new RectF(fColorUtilsCompanion, fMin, fMax2, fMax);
    }

    @Override // br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter
    public final float IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        float value = ColorUtils().get(p0).getValue();
        int i4 = FlutterError + 51;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return value;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter
    protected final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.WakelockPlusApiCompanion();
        FlutterError(CollectionsKt.reversed(ColorUtils()));
        int i4 = ColorUtilsCompanion + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter
    public final float FlutterError(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        ColorUtilsCompanion = i3 % 128;
        float f = p0;
        if (i3 % 2 == 0) {
            int i4 = 88 / 0;
        }
        int i5 = i2 + 17;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    @Override // br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter
    public final float ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter
    public final List<SomaBarChartLineVO> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RectF ColorUtils(SomaBarChartHorizontalAdapter somaBarChartHorizontalAdapter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RectF rectFIsEnabledMessageCompanion = IsEnabledMessageCompanion(somaBarChartHorizontalAdapter);
        if (i3 != 0) {
            int i4 = 43 / 0;
        }
        return rectFIsEnabledMessageCompanion;
    }
}
