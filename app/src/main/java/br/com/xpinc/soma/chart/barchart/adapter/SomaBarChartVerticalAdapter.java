package br.com.xpinc.soma.chart.barchart.adapter;

import android.graphics.RectF;
import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineVO;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u001a\u0010\n\u001a\u00020\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\r\u001a\u00020\u00148WX\u0097\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u0015\u001a\u0004\b\f\u0010\u0016"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartVerticalAdapter;", "Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;", "", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineVO;", "p0", "", "p1", "<init>", "(Ljava/util/List;F)V", "", "FlutterError", "(I)F", "IsEnabledMessageCompanion", "IsEnabledMessage", "Ljava/util/List;", "()Ljava/util/List;", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "ToggleMessageCompanion", "()F", "Landroid/graphics/RectF;", "Lkotlin/Lazy;", "()Landroid/graphics/RectF;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBarChartVerticalAdapter extends SomaBarChartAdapter {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<SomaBarChartLineVO> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    public SomaBarChartVerticalAdapter(List<SomaBarChartLineVO> list, float f) {
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessageCompanion = list;
        this.FlutterError = f;
        WakelockPlusApiCompanion();
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartVerticalAdapter$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 123;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                RectF rectFFlutterError = SomaBarChartVerticalAdapter.FlutterError(this.ColorUtilsCompanion);
                int i4 = FlutterError + 35;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return rectFFlutterError;
            }
        });
    }

    @Override // br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter
    public final RectF IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        RectF rectF = (RectF) this.IsEnabledMessage.getValue();
        int i3 = ColorUtilsCompanion + 59;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return rectF;
    }

    private static final RectF IsEnabledMessageCompanion(SomaBarChartVerticalAdapter somaBarChartVerticalAdapter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaBarChartVerticalAdapter, "");
        float fColorUtilsCompanion = somaBarChartVerticalAdapter.ColorUtilsCompanion();
        int iMessages_gKt = somaBarChartVerticalAdapter.Messages_gKt();
        float fMin = Float.MAX_VALUE;
        float fMax = -3.4028235E38f;
        int i2 = 0;
        float fMax2 = fColorUtilsCompanion;
        while (i2 < iMessages_gKt) {
            int i3 = ColorUtilsCompanion + 69;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            float fIsEnabledMessageCompanion = somaBarChartVerticalAdapter.IsEnabledMessageCompanion(i2);
            fMin = Math.min(fMin, fIsEnabledMessageCompanion);
            fMax = Math.max(fMax, fIsEnabledMessageCompanion);
            float fFlutterError = somaBarChartVerticalAdapter.FlutterError(i2);
            fColorUtilsCompanion = Math.min(fColorUtilsCompanion, fFlutterError);
            fMax2 = Math.max(fMax2, fFlutterError);
            i2++;
            int i5 = ColorUtilsCompanion + 119;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        return new RectF(fMin, fColorUtilsCompanion, fMax, fMax2);
    }

    @Override // br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter
    public final float FlutterError(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaBarChartLineVO somaBarChartLineVO = ColorUtils().get(p0);
        if (i3 != 0) {
            return somaBarChartLineVO.getValue();
        }
        somaBarChartLineVO.getValue();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter
    public final float IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        float f = p0;
        int i4 = i3 + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return f;
    }

    @Override // br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter
    public final float ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        float f = this.FlutterError;
        int i4 = i2 + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return f;
        }
        throw null;
    }

    @Override // br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter
    public final List<SomaBarChartLineVO> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        List<SomaBarChartLineVO> list = this.IsEnabledMessageCompanion;
        int i4 = i3 + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public static /* synthetic */ RectF FlutterError(SomaBarChartVerticalAdapter somaBarChartVerticalAdapter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RectF rectFIsEnabledMessageCompanion = IsEnabledMessageCompanion(somaBarChartVerticalAdapter);
        int i4 = ColorUtilsCompanion + 125;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return rectFIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
