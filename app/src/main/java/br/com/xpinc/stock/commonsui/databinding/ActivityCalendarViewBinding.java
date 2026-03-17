package br.com.xpinc.stock.commonsui.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commonsui.calendar.component.presentation.XPCalendarView;
import br.com.xpinc.stock.commonsui.calendar.view.presentation.CalendarViewModel;
import br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityCalendarViewBinding extends ViewDataBinding {
    public final TextView ColorUtils;
    public final XPButtonStock ColorUtilsCompanion;

    @Bindable
    protected CalendarViewModel FlutterError;
    public final XPCalendarView IsEnabledMessage;
    public final RecyclerView IsEnabledMessageCompanion;
    public final TextView Messages_gKt;
    public final View ToggleMessage;
    public final TextView ToggleMessageCompanion;
    public final TextView WakelockPlusApi;
    public final TextView WakelockPlusApiCompanion;

    public abstract void FlutterError(CalendarViewModel calendarViewModel);

    protected ActivityCalendarViewBinding(Object obj, View view, XPButtonStock xPButtonStock, XPCalendarView xPCalendarView, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view2) {
        super(obj, view, 3);
        this.ColorUtilsCompanion = xPButtonStock;
        this.IsEnabledMessage = xPCalendarView;
        this.IsEnabledMessageCompanion = recyclerView;
        this.ColorUtils = textView;
        this.WakelockPlusApiCompanion = textView2;
        this.ToggleMessageCompanion = textView3;
        this.WakelockPlusApi = textView4;
        this.Messages_gKt = textView5;
        this.ToggleMessage = view2;
    }
}
