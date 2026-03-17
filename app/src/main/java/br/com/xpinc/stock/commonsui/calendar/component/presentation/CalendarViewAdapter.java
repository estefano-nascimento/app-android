package br.com.xpinc.stock.commonsui.calendar.component.presentation;

import android.graphics.RectF;
import br.com.xpinc.stock.commonsui.calendar.component.data.model.DayVO;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0007\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u000eJ\u0017\u0010\n\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0010R6\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00118\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0007\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarViewAdapter;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/adapter/SimpleChartAdapter;", "<init>", "()V", "", "IsEnabledMessageCompanion", "()I", "ColorUtilsCompanion", "ColorUtils", "Landroid/graphics/RectF;", "IsEnabledMessage", "()Landroid/graphics/RectF;", "p0", "Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/DayVO;", "(I)Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/DayVO;", "", "(I)F", "", "Ljava/util/List;", "FlutterError", "()Ljava/util/List;", "(Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CalendarViewAdapter extends SimpleChartAdapter {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private List<DayVO> ColorUtilsCompanion = new ArrayList();

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtils = i2 % 128;
        return i2 % 2 == 0 ? 82 : 7;
    }

    public final void ColorUtilsCompanion(List<DayVO> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(list, "");
            this.ColorUtilsCompanion = list;
            WakelockPlusApiCompanion();
            int i3 = 19 / 0;
        } else {
            Intrinsics.checkNotNullParameter(list, "");
            this.ColorUtilsCompanion = list;
            WakelockPlusApiCompanion();
        }
        int i4 = IsEnabledMessage + 85;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iCeil = (int) Math.ceil(((double) this.ColorUtilsCompanion.size()) / 7.0d);
        int i4 = IsEnabledMessage + 79;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return iCeil;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
    public final RectF IsEnabledMessage() {
        int i = 2 % 2;
        RectF rectF = new RectF(0.0f, ColorUtilsCompanion() - 1, 6.0f, 0.0f);
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return rectF;
    }

    public final DayVO ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DayVO dayVO = (DayVO) CollectionsKt.getOrNull(this.ColorUtilsCompanion, p0);
        if (dayVO != null) {
            return dayVO;
        }
        DayVO dayVO2 = new DayVO("", false, false, 0L, 8, null);
        int i4 = IsEnabledMessage + 63;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return dayVO2;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
    public final float IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        float f = p0;
        if (i2 % 2 != 0) {
            int i3 = 84 / 0;
        }
        return f;
    }

    public final List<DayVO> FlutterError() {
        List<DayVO> list;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 119;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            list = this.ColorUtilsCompanion;
            int i4 = 68 / 0;
        } else {
            list = this.ColorUtilsCompanion;
        }
        int i5 = i2 + 73;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public static int ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return 7;
        }
        throw null;
    }
}
