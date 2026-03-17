package br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter;

import android.graphics.RectF;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartAdapter;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0005\u001a\u0004\u0018\u00010\u00128\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0013\u0010\u0016R(\u0010\u0019\u001a\u0004\u0018\u00010\f2\b\u0010\b\u001a\u0004\u0018\u00010\f8\u0006@GX\u0087\u000e¢\u0006\f\n\u0004\b\n\u0010\u0017\"\u0004\b\u0013\u0010\u0018"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/adapter/MaxLengthChartAdapter;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/LineChartAdapter;", "<init>", "()V", "Landroid/graphics/RectF;", "IsEnabledMessage", "()Landroid/graphics/RectF;", "", "p0", "", "ColorUtils", "([F)V", "", "H_", "()F", "", "I_", "()Z", "", "ColorUtilsCompanion", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "(Ljava/lang/Integer;)V", "Ljava/lang/Float;", "(Ljava/lang/Float;)V", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class MaxLengthChartAdapter extends LineChartAdapter {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Integer IsEnabledMessage;

    public final void ColorUtilsCompanion(Float f) {
        boolean z;
        int i = 2 % 2;
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, f)) {
            int i2 = IsEnabledMessage + 13;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                this.IsEnabledMessageCompanion = f;
                int length = Messages_gKt().length;
                throw null;
            }
            this.IsEnabledMessageCompanion = f;
            if (Messages_gKt().length == 0) {
                int i3 = IsEnabledMessage + 29;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                z = true;
            } else {
                int i5 = IsEnabledMessage + 85;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                z = false;
            }
            if (!z) {
                WakelockPlusApiCompanion();
                int i7 = IsEnabledMessageCompanion + 19;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
            }
        }
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
    public RectF IsEnabledMessage() {
        float fCoerceAtLeast;
        int i = 2 % 2;
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        boolean zI_ = I_();
        float fCoerceAtMost = Float.MAX_VALUE;
        float fH_ = zI_ ? H_() : Float.MAX_VALUE;
        int i2 = 0;
        float fIntValue = -3.4028235E38f;
        if (zI_) {
            int i3 = IsEnabledMessage + 9;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 34 / 0;
            }
            fCoerceAtLeast = fH_;
        } else {
            fCoerceAtLeast = -3.4028235E38f;
        }
        while (i2 < iIsEnabledMessageCompanion) {
            int i5 = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                float fColorUtils = ColorUtils(i2);
                fCoerceAtMost = RangesKt.coerceAtMost(fCoerceAtMost, fColorUtils);
                fIntValue = RangesKt.coerceAtLeast(fIntValue, fColorUtils);
                float fIsEnabledMessage = IsEnabledMessage(i2);
                fH_ = RangesKt.coerceAtMost(fH_, fIsEnabledMessage);
                fCoerceAtLeast = RangesKt.coerceAtLeast(fCoerceAtLeast, fIsEnabledMessage);
                i2 += 47;
            } else {
                float fColorUtils2 = ColorUtils(i2);
                fCoerceAtMost = RangesKt.coerceAtMost(fCoerceAtMost, fColorUtils2);
                fIntValue = RangesKt.coerceAtLeast(fIntValue, fColorUtils2);
                float fIsEnabledMessage2 = IsEnabledMessage(i2);
                fH_ = RangesKt.coerceAtMost(fH_, fIsEnabledMessage2);
                fCoerceAtLeast = RangesKt.coerceAtLeast(fCoerceAtLeast, fIsEnabledMessage2);
                i2++;
            }
        }
        Integer num = this.IsEnabledMessage;
        if (num != null) {
            int i6 = IsEnabledMessageCompanion + 105;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                num.intValue();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            fIntValue = num.intValue();
        }
        RectF rectFColorUtilsCompanion = ColorUtilsCompanion(fCoerceAtMost, fH_, fIntValue, fCoerceAtLeast);
        Intrinsics.checkNotNullExpressionValue(rectFColorUtilsCompanion, "");
        return rectFColorUtilsCompanion;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartAdapter
    public final void ColorUtils(float[] p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj = null;
        if (!Arrays.equals(Messages_gKt(), p0)) {
            int i4 = IsEnabledMessageCompanion + 61;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            super.ColorUtils(p0);
            if (i5 == 0) {
                obj.hashCode();
                throw null;
            }
        }
        int i6 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
    public final float H_() {
        int i = 2 % 2;
        Float f = this.IsEnabledMessageCompanion;
        if (f == null) {
            float fH_ = super.H_();
            int i2 = IsEnabledMessage + 21;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return fH_;
        }
        int i4 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return f.floatValue();
        }
        f.floatValue();
        throw null;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartAdapter, br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
    public final boolean I_() {
        int i = 2 % 2;
        if (this.IsEnabledMessageCompanion != null) {
            int i2 = IsEnabledMessage + 53;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        boolean zI_ = super.I_();
        int i3 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return zI_;
    }

    public final void ColorUtilsCompanion(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = num;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Integer num = this.IsEnabledMessage;
        if (i3 == 0) {
            int i4 = 50 / 0;
        }
        return num;
    }
}
