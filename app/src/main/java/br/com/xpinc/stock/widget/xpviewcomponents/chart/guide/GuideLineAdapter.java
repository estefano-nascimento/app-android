package br.com.xpinc.stock.widget.xpviewcomponents.chart.guide;

import android.graphics.RectF;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0012J\u0017\u0010\r\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u0014R\u0016\u0010\u000f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0015R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/guide/GuideLineAdapter;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/adapter/SimpleChartAdapter;", "<init>", "()V", "", "p0", "", "", "p1", "", "FlutterError", "(ILjava/util/List;)V", "Landroid/graphics/RectF;", "IsEnabledMessage", "()Landroid/graphics/RectF;", "IsEnabledMessageCompanion", "()I", "ColorUtilsCompanion", "(I)Ljava/lang/String;", "", "(I)F", "I", "ColorUtils", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GuideLineAdapter extends SimpleChartAdapter {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private List<String> ColorUtils = new ArrayList();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    public final void FlutterError(int p0, List<String> p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p1, "");
            this.IsEnabledMessageCompanion = p0;
            this.ColorUtils = p1;
            WakelockPlusApiCompanion();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p1, "");
        this.IsEnabledMessageCompanion = p0;
        this.ColorUtils = p1;
        WakelockPlusApiCompanion();
        int i3 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
    public final RectF IsEnabledMessage() {
        float fFloatValue;
        float fFloatValue2;
        int i = 2 % 2;
        List<String> list = this.ColorUtils;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int i2 = IsEnabledMessage + 93;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                arrayList.add(Float.valueOf(Float.parseFloat((String) it.next())));
                int i3 = 65 / 0;
            } else {
                arrayList.add(Float.valueOf(Float.parseFloat((String) it.next())));
            }
        }
        Float fMinOrNull = CollectionsKt.minOrNull((Iterable<? extends Float>) arrayList);
        Object obj = null;
        if (fMinOrNull != null) {
            int i4 = ColorUtilsCompanion + 95;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                fMinOrNull.floatValue();
                throw null;
            }
            fFloatValue = fMinOrNull.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        float f = this.IsEnabledMessageCompanion;
        List<String> list2 = this.ColorUtils;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            int i5 = ColorUtilsCompanion + 101;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                arrayList2.add(Float.valueOf(Float.parseFloat((String) it2.next())));
                throw null;
            }
            arrayList2.add(Float.valueOf(Float.parseFloat((String) it2.next())));
        }
        Float fMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Float>) arrayList2);
        if (fMaxOrNull != null) {
            int i6 = IsEnabledMessage + 83;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                fMaxOrNull.floatValue();
                obj.hashCode();
                throw null;
            }
            fFloatValue2 = fMaxOrNull.floatValue();
        } else {
            fFloatValue2 = 0.0f;
        }
        return new RectF(0.0f, fFloatValue, f, fFloatValue2);
    }

    public final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils.size();
        }
        this.ColorUtils.size();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.get(p0);
            throw null;
        }
        String str = this.ColorUtils.get(p0);
        int i3 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
    public final float IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return Float.parseFloat(this.ColorUtils.get(p0));
        }
        Float.parseFloat(this.ColorUtils.get(p0));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
    public final int IsEnabledMessageCompanion() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 97;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 != 0) {
            i = this.IsEnabledMessageCompanion;
            int i5 = 78 / 0;
        } else {
            i = this.IsEnabledMessageCompanion;
        }
        int i6 = i4 + 79;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }
}
