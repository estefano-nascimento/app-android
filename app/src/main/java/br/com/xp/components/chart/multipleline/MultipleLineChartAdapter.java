package br.com.xp.components.chart.multipleline;

import android.graphics.RectF;
import br.com.xp.components.chart.adapter.SimpleChartAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0014\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\r\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\r\u0010\u0014J\u001d\u0010\r\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001a"}, d2 = {"Lbr/com/xp/components/chart/multipleline/MultipleLineChartAdapter;", "Lbr/com/xp/components/chart/adapter/SimpleChartAdapter;", "<init>", "()V", "", "ColorUtilsCompanion", "()I", "p0", "IsEnabledMessageCompanion", "(I)I", "", "", "", "IsEnabledMessage", "(Ljava/util/List;)V", "", "FlutterError", "()Z", "WakelockPlusApiCompanion", "", "(I)F", "p1", "(II)F", "Landroid/graphics/RectF;", "ColorUtils", "()Landroid/graphics/RectF;", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MultipleLineChartAdapter extends SimpleChartAdapter {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private List<float[]> IsEnabledMessageCompanion = new ArrayList();

    @Override // br.com.xp.components.chart.adapter.SimpleChartAdapter
    public final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int size = this.IsEnabledMessageCompanion.size();
        int i4 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return size;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int length = this.IsEnabledMessageCompanion.get(p0).length;
        int i4 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return length;
    }

    public final void IsEnabledMessage(List<float[]> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = p0;
        IsEnabledMessage();
        int i4 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 11 / 0;
        }
    }

    @Override // br.com.xp.components.chart.adapter.SimpleChartAdapter
    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        if (i3 != 0) {
            int i4 = 35 / 0;
        }
        return zWakelockPlusApiCompanion;
    }

    private final boolean WakelockPlusApiCompanion() {
        int i = 2 % 2;
        Iterator<T> it = this.IsEnabledMessageCompanion.iterator();
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            for (float f : (float[]) it.next()) {
                int i4 = IsEnabledMessage + 49;
                int i5 = i4 % 128;
                IsEnabledMessageCompanion = i5;
                int i6 = i4 % 2;
                if (f < 0.0f) {
                    int i7 = i5 + 35;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                    return true;
                }
            }
        }
    }

    public final float IsEnabledMessage(int p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        float f = this.IsEnabledMessageCompanion.get(p0)[p1];
        int i4 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 77 / 0;
        }
        return f;
    }

    @Override // br.com.xp.components.chart.adapter.SimpleChartAdapter
    public final RectF ColorUtils() {
        float fMin;
        float fMax;
        int i = 2 % 2;
        boolean zFlutterError = FlutterError();
        float fMin2 = Float.MAX_VALUE;
        if (zFlutterError) {
            int i2 = IsEnabledMessage + 123;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            fMin = IsEnabledMessageCompanion();
        } else {
            fMin = Float.MAX_VALUE;
        }
        float fMax2 = -3.4028235E38f;
        Object obj = null;
        if (zFlutterError) {
            int i4 = IsEnabledMessageCompanion + 91;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            fMax = fMin;
        } else {
            fMax = -3.4028235E38f;
        }
        for (float[] fArr : this.IsEnabledMessageCompanion) {
            int length = fArr.length;
            int i5 = IsEnabledMessage + 41;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 0;
            int i8 = 0;
            while (i7 < length) {
                int i9 = IsEnabledMessage + 93;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                float f = fArr[i7];
                float f2 = i8;
                fMin2 = Math.min(fMin2, f2);
                fMax2 = Math.max(fMax2, f2);
                fMin = Math.min(fMin, f);
                fMax = Math.max(fMax, f);
                i7++;
                i8++;
            }
        }
        RectF rectFIsEnabledMessage = IsEnabledMessage(fMin2, fMin, fMax2, fMax);
        Intrinsics.checkNotNullExpressionValue(rectFIsEnabledMessage, "");
        int i11 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i11 % 128;
        if (i11 % 2 != 0) {
            return rectFIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.components.chart.adapter.SimpleChartAdapter
    @Deprecated(message = "This method is deprecated for MultipleLineChartAdapter", replaceWith = @ReplaceWith(expression = "getYofIndex()", imports = {}))
    public final float IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        return i2 % 2 == 0 ? 1.0f : 0.0f;
    }
}
