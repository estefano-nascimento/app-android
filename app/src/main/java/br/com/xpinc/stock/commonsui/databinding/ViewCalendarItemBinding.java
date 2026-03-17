package br.com.xpinc.stock.commonsui.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.commonsui.calendar.component.data.model.CalendarVO;
import br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView;
import br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarViewAdapter;
import br.com.xpinc.stock.commonsui.calendar.component.presentation.IndexSelectedChangeListener;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubEndListener;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubStartListener;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewCalendarItemBinding extends ViewDataBinding {
    public final CalendarView ColorUtils;

    @Bindable
    protected CalendarViewAdapter ColorUtilsCompanion;

    @Bindable
    protected OnScrubEndListener FlutterError;

    @Bindable
    protected OnScrubStartListener IsEnabledMessage;

    @Bindable
    protected IndexSelectedChangeListener IsEnabledMessageCompanion;

    @Bindable
    protected CalendarVO WakelockPlusApi;

    public abstract void ColorUtils(IndexSelectedChangeListener indexSelectedChangeListener);

    public abstract void ColorUtils(OnScrubStartListener onScrubStartListener);

    public abstract void ColorUtilsCompanion(CalendarVO calendarVO);

    public abstract void ColorUtilsCompanion(CalendarViewAdapter calendarViewAdapter);

    public abstract void IsEnabledMessage(OnScrubEndListener onScrubEndListener);

    protected ViewCalendarItemBinding(Object obj, View view, CalendarView calendarView) {
        super(obj, view, 0);
        this.ColorUtils = calendarView;
    }
}
