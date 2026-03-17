package br.com.xpinc.stock.commonsui.calendar.component.presentation;

import androidx.databinding.BindingAdapter;
import br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/BindingAdapters;", "", "<init>", "()V", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/XPCalendarView;", "p0", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarAdapter$OnDateSelected;", "p1", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/XPCalendarView;Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarAdapter$OnDateSelected;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapters {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    public static final BindingAdapters INSTANCE = new BindingAdapters();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    private BindingAdapters() {
    }

    @BindingAdapter({"onDateSelected"})
    @JvmStatic
    public static final void IsEnabledMessageCompanion(XPCalendarView p0, CalendarAdapter.OnDateSelected p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            p0.setDateSelectListener(p1);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            p0.setDateSelectListener(p1);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    static {
        int i = ColorUtils + 29;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
