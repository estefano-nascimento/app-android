package br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline;

import android.graphics.RectF;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0014\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u0011J\u000f\u0010\u000e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u000e\u0010\u0013R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/multipleline/MultipleLineChartAdapter;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/adapter/SimpleChartAdapter;", "<init>", "()V", "", "IsEnabledMessageCompanion", "()I", "p0", "(I)I", "", "I_", "()Z", "ColorUtilsCompanion", "", "IsEnabledMessage", "(I)F", "p1", "(II)F", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;", "", "", "Ljava/util/List;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MultipleLineChartAdapter extends SimpleChartAdapter {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private List<float[]> ColorUtils = new ArrayList();

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int size = this.ColorUtils.size();
        int i4 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    public final int IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int length = this.ColorUtils.get(p0).length;
        int i4 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return length;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
    public final boolean I_() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private final boolean ColorUtilsCompanion() {
        Iterator it;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            it = this.ColorUtils.iterator();
            int i3 = 37 / 0;
        } else {
            it = this.ColorUtils.iterator();
        }
        while (it.hasNext()) {
            int i4 = ColorUtilsCompanion + 31;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            float[] fArr = (float[]) it.next();
            int length = fArr.length;
            for (int i6 = 0; i6 < length; i6++) {
                int i7 = ColorUtilsCompanion + 61;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    if (fArr[i6] < 2.0f) {
                        return true;
                    }
                } else if (fArr[i6] < 0.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public final float IsEnabledMessage(int p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            float f = this.ColorUtils.get(p0)[p1];
            obj.hashCode();
            throw null;
        }
        float f2 = this.ColorUtils.get(p0)[p1];
        int i3 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return f2;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
    public final RectF IsEnabledMessage() {
        float fMax;
        int i = 2 % 2;
        boolean zI_ = I_();
        float fMin = Float.MAX_VALUE;
        float fH_ = zI_ ? H_() : Float.MAX_VALUE;
        float fMax2 = -3.4028235E38f;
        if (!zI_) {
            fMax = -3.4028235E38f;
        } else {
            int i2 = ColorUtilsCompanion + 125;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            fMax = fH_;
        }
        int i4 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        for (float[] fArr : this.ColorUtils) {
            int length = fArr.length;
            int i6 = 0;
            int i7 = 0;
            while (i6 < length) {
                int i8 = ColorUtilsCompanion + 93;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 == 0) {
                    float f = fArr[i6];
                    float f2 = i7;
                    fMin = Math.min(fMin, f2);
                    fMax2 = Math.max(fMax2, f2);
                    fH_ = Math.min(fH_, f);
                    fMax = Math.max(fMax, f);
                    i6 += 2;
                    i7 += 7;
                } else {
                    float f3 = fArr[i6];
                    float f4 = i7;
                    fMin = Math.min(fMin, f4);
                    fMax2 = Math.max(fMax2, f4);
                    fH_ = Math.min(fH_, f3);
                    fMax = Math.max(fMax, f3);
                    i6++;
                    i7++;
                }
            }
        }
        RectF rectFColorUtilsCompanion = ColorUtilsCompanion(fMin, fH_, fMax2, fMax);
        Intrinsics.checkNotNullExpressionValue(rectFColorUtilsCompanion, "");
        return rectFColorUtilsCompanion;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
    @Deprecated(message = "This method is deprecated for MultipleLineChartAdapter", replaceWith = @ReplaceWith(expression = "getYofIndex()", imports = {}))
    public final float IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 7;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0.0f;
    }
}
