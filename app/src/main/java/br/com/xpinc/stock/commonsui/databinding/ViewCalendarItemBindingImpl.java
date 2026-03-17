package br.com.xpinc.stock.commonsui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.commonsui.BR;
import br.com.xpinc.stock.commonsui.calendar.component.data.model.CalendarVO;
import br.com.xpinc.stock.commonsui.calendar.component.data.model.DayVO;
import br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView;
import br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarViewAdapter;
import br.com.xpinc.stock.commonsui.calendar.component.presentation.IndexSelectedChangeListener;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubEndListener;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubStartListener;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ViewCalendarItemBindingImpl extends ViewCalendarItemBinding {
    private static int ArtificialStackFrames = 1;
    private static final ViewDataBinding.IncludedLayouts ToggleMessage = null;
    private static final SparseIntArray ToggleMessageCompanion = null;
    private static int WakelockPlusApiCompanion;
    private long Messages_gKt;

    public ViewCalendarItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 1, ToggleMessage, ToggleMessageCompanion));
    }

    private ViewCalendarItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (CalendarView) objArr[0]);
        this.Messages_gKt = -1L;
        this.ColorUtils.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Messages_gKt = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.Messages_gKt != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ArtificialStackFrames + 113;
        WakelockPlusApiCompanion = i3 % 128;
        Object obj2 = null;
        if (i3 % 2 != 0) {
            int i4 = BR.Messages_gKt;
            obj2.hashCode();
            throw null;
        }
        if (BR.Messages_gKt == i) {
            ColorUtilsCompanion((CalendarVO) obj);
        } else if (BR.ColorUtils == i) {
            int i5 = WakelockPlusApiCompanion + 105;
            ArtificialStackFrames = i5 % 128;
            int i6 = i5 % 2;
            ColorUtils((IndexSelectedChangeListener) obj);
        } else if (BR.IsEnabledMessage == i) {
            ColorUtilsCompanion((CalendarViewAdapter) obj);
        } else if (BR.FlutterError == i) {
            ColorUtils((OnScrubStartListener) obj);
            int i7 = WakelockPlusApiCompanion + 89;
            ArtificialStackFrames = i7 % 128;
            int i8 = i7 % 2;
        } else {
            if (BR.ColorUtilsCompanion != i) {
                int i9 = ArtificialStackFrames + 21;
                WakelockPlusApiCompanion = i9 % 128;
                int i10 = i9 % 2;
                return false;
            }
            int i11 = WakelockPlusApiCompanion + 49;
            ArtificialStackFrames = i11 % 128;
            if (i11 % 2 == 0) {
                IsEnabledMessage((OnScrubEndListener) obj);
                obj2.hashCode();
                throw null;
            }
            IsEnabledMessage((OnScrubEndListener) obj);
        }
        return true;
    }

    @Override // br.com.xpinc.stock.commonsui.databinding.ViewCalendarItemBinding
    public final void ColorUtilsCompanion(CalendarVO calendarVO) {
        this.WakelockPlusApi = calendarVO;
        synchronized (this) {
            this.Messages_gKt |= 1;
        }
        notifyPropertyChanged(BR.Messages_gKt);
        super.requestRebind();
    }

    @Override // br.com.xpinc.stock.commonsui.databinding.ViewCalendarItemBinding
    public final void ColorUtils(IndexSelectedChangeListener indexSelectedChangeListener) {
        this.IsEnabledMessageCompanion = indexSelectedChangeListener;
        synchronized (this) {
            this.Messages_gKt |= 2;
        }
        notifyPropertyChanged(BR.ColorUtils);
        super.requestRebind();
    }

    @Override // br.com.xpinc.stock.commonsui.databinding.ViewCalendarItemBinding
    public final void ColorUtilsCompanion(CalendarViewAdapter calendarViewAdapter) {
        this.ColorUtilsCompanion = calendarViewAdapter;
        synchronized (this) {
            this.Messages_gKt |= 4;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // br.com.xpinc.stock.commonsui.databinding.ViewCalendarItemBinding
    public final void ColorUtils(OnScrubStartListener onScrubStartListener) {
        this.IsEnabledMessage = onScrubStartListener;
        synchronized (this) {
            this.Messages_gKt |= 8;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // br.com.xpinc.stock.commonsui.databinding.ViewCalendarItemBinding
    public final void IsEnabledMessage(OnScrubEndListener onScrubEndListener) {
        this.FlutterError = onScrubEndListener;
        synchronized (this) {
            this.Messages_gKt |= 16;
        }
        notifyPropertyChanged(BR.ColorUtilsCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        ArrayList<Integer> rangeSelected;
        List<DayVO> days;
        ArrayList<Integer> daysSelected;
        synchronized (this) {
            j = this.Messages_gKt;
            this.Messages_gKt = 0L;
        }
        CalendarVO calendarVO = this.WakelockPlusApi;
        IndexSelectedChangeListener indexSelectedChangeListener = this.IsEnabledMessageCompanion;
        CalendarViewAdapter calendarViewAdapter = this.ColorUtilsCompanion;
        OnScrubStartListener onScrubStartListener = this.IsEnabledMessage;
        OnScrubEndListener onScrubEndListener = this.FlutterError;
        long j2 = 33 & j;
        if (j2 == 0 || calendarVO == null) {
            rangeSelected = null;
            days = null;
            daysSelected = null;
        } else {
            rangeSelected = calendarVO.getRangeSelected();
            daysSelected = calendarVO.getDaysSelected();
            days = calendarVO.getDays();
        }
        if ((36 & j) != 0) {
            CalendarView.setAdapter(this.ColorUtils, calendarViewAdapter);
        }
        if (j2 != 0) {
            CalendarView.setDays(this.ColorUtils, days);
            CalendarView.setIndexSelected(this.ColorUtils, daysSelected);
            CalendarView.setRangeSelected(this.ColorUtils, rangeSelected);
        }
        if ((34 & j) != 0) {
            CalendarView.setIndexListener(this.ColorUtils, indexSelectedChangeListener);
        }
        if ((j & 56) != 0) {
            CalendarView.setOnScrubed(this.ColorUtils, onScrubStartListener, onScrubEndListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanion + 115;
        ArtificialStackFrames = i4 % 128;
        return true ^ (i4 % 2 != 0);
    }
}
