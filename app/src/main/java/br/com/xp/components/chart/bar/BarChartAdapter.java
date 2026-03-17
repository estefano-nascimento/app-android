package br.com.xp.components.chart.bar;

import android.graphics.RectF;
import br.com.xp.components.chart.adapter.SimpleChartAdapter;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\b\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0013J\u000f\u0010\u0010\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0010\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001a"}, d2 = {"Lbr/com/xp/components/chart/bar/BarChartAdapter;", "Lbr/com/xp/components/chart/adapter/SimpleChartAdapter;", "", "Lbr/com/xp/components/chart/bar/BarChartItem;", "p0", "<init>", "(Ljava/util/List;)V", "", "ColorUtilsCompanion", "()I", "IsEnabledMessageCompanion", "(I)Lbr/com/xp/components/chart/bar/BarChartItem;", "", "IsEnabledMessage", "(I)F", "", "FlutterError", "(I)Ljava/lang/String;", "", "(I)Z", "()Z", "Landroid/graphics/RectF;", "ColorUtils", "()Landroid/graphics/RectF;", "Messages_gKt", "()F", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BarChartAdapter extends SimpleChartAdapter {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final List<BarChartItem> ColorUtils;

    public BarChartAdapter(List<BarChartItem> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtils = list;
    }

    public final /* synthetic */ Object getItem(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 51;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        BarChartItem barChartItemIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
        int i5 = FlutterError + 61;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return barChartItemIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Override // br.com.xp.components.chart.adapter.SimpleChartAdapter
    public final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils.size();
        }
        this.ColorUtils.size();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private BarChartItem IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils.get(p0);
        }
        this.ColorUtils.get(p0);
        throw null;
    }

    @Override // br.com.xp.components.chart.adapter.SimpleChartAdapter
    public final float IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.get(p0).ColorUtils();
            throw null;
        }
        float fColorUtils = this.ColorUtils.get(p0).ColorUtils();
        int i3 = IsEnabledMessageCompanion + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return fColorUtils;
    }

    public final String FlutterError(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = this.ColorUtils.get(p0).ColorUtilsCompanion();
        int i4 = FlutterError + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return strColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.ColorUtils.get(p0).IsEnabledMessage();
            throw null;
        }
        boolean zIsEnabledMessage = this.ColorUtils.get(p0).IsEnabledMessage();
        int i3 = FlutterError + 29;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return zIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.components.chart.adapter.SimpleChartAdapter
    public final RectF ColorUtils() {
        float fMin;
        int i = 2 % 2;
        int iColorUtilsCompanion = ColorUtilsCompanion();
        boolean zFlutterError = FlutterError();
        float fMin2 = Float.MAX_VALUE;
        if (!(!zFlutterError)) {
            fMin = IsEnabledMessageCompanion();
        } else {
            int i2 = IsEnabledMessageCompanion + 25;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            fMin = Float.MAX_VALUE;
        }
        float fMax = -3.4028235E38f;
        float fMax2 = zFlutterError ? fMin : -3.4028235E38f;
        for (int i4 = 0; i4 < iColorUtilsCompanion; i4++) {
            float fColorUtils = ColorUtils(i4);
            fMin2 = Math.min(fMin2, fColorUtils);
            fMax = Math.max(fMax, fColorUtils);
            float fIsEnabledMessage = IsEnabledMessage(i4);
            if (ColorUtilsCompanion(i4)) {
                int i5 = FlutterError + 111;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                fMin = Math.min(fMin, fIsEnabledMessage);
                fMax2 = Math.max(fMax2, fIsEnabledMessage);
            }
        }
        RectF rectFIsEnabledMessage = IsEnabledMessage(fMin2, fMin, fMax, fMax2);
        Intrinsics.checkNotNullExpressionValue(rectFIsEnabledMessage, "");
        return rectFIsEnabledMessage;
    }

    public final float Messages_gKt() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.iterator();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Iterator<T> it = this.ColorUtils.iterator();
        float fMax = -3.4028235E38f;
        while (it.hasNext()) {
            int i3 = IsEnabledMessageCompanion + 83;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            fMax = Math.max(((BarChartItem) it.next()).ColorUtils(), fMax);
        }
        return fMax;
    }

    @Override // br.com.xp.components.chart.adapter.SimpleChartAdapter
    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 39;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 43 / 0;
        }
        return true;
    }
}
