package br.com.xpinc.stock.commonsui.calendar.component.presentation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commonsui.R;
import br.com.xpinc.stock.commonsui.calendar.component.data.model.CalendarVO;
import br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter;
import br.com.xpinc.stock.commonsui.databinding.XpViewCalendarBinding;
import br.com.xpinc.stock.widget.xpviewcomponents.sticky.StickHeaderItemDecoration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0011¢\u0006\u0004\b\u000f\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0012J\u001b\u0010\u0019\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020)8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b*\u0010+"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/XPCalendarView;", "Landroid/widget/LinearLayout;", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/ViewCalendar;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "initialDate", "initialTimeUnit", "endDate", "endTimeUnit", "", "setDateRange", "(IIII)V", "Ljava/util/Date;", "(Ljava/util/Date;Ljava/util/Date;)V", "setRangeSelected", "minDate", "setSelectableRange", "", "Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/CalendarVO;", "vos", "setCalendarVOS", "(Ljava/util/List;)V", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarAdapter$OnDateSelected;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setDateSelectListener", "(Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarAdapter$OnDateSelected;)V", "p0", "FlutterError", "(I)V", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarViewPresenter;", "presenter", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarViewPresenter;", "getPresenter", "()Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarViewPresenter;", "setPresenter", "(Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarViewPresenter;)V", "Lbr/com/xpinc/stock/commonsui/databinding/XpViewCalendarBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/commonsui/databinding/XpViewCalendarBinding;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPCalendarView extends LinearLayout implements ViewCalendar {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final XpViewCalendarBinding IsEnabledMessageCompanion;
    private CalendarViewPresenter presenter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPCalendarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.presenter = new CalendarViewPresenterImp(this, null, null, 6, null);
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        XpViewCalendarBinding xpViewCalendarBinding = (XpViewCalendarBinding) DataBindingUtil.inflate((LayoutInflater) systemService, R.layout.WakelockPlusApiCompanion, this, true);
        this.IsEnabledMessageCompanion = xpViewCalendarBinding;
        xpViewCalendarBinding.IsEnabledMessageCompanion.setLayoutManager(new ScrollLayoutManager(context));
        CalendarAdapter calendarAdapter = new CalendarAdapter(attributeSet, this.presenter);
        xpViewCalendarBinding.IsEnabledMessageCompanion.setAdapter(calendarAdapter);
        xpViewCalendarBinding.IsEnabledMessageCompanion.addItemDecoration(new StickHeaderItemDecoration(calendarAdapter));
        RecyclerView.Adapter adapter = xpViewCalendarBinding.IsEnabledMessageCompanion.getAdapter();
        Intrinsics.checkNotNull(adapter, "");
        ((CalendarAdapter) adapter).IsEnabledMessage(this.presenter.IsEnabledMessageCompanion());
    }

    public final void setDateRange(int initialDate, int initialTimeUnit, int endDate, int endTimeUnit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            RecyclerView.Adapter adapter = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getAdapter();
            Intrinsics.checkNotNull(adapter, "");
            ((CalendarAdapter) adapter).IsEnabledMessage(this.presenter.ColorUtils(initialDate, initialTimeUnit, endDate, endTimeUnit));
        } else {
            RecyclerView.Adapter adapter2 = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getAdapter();
            Intrinsics.checkNotNull(adapter2, "");
            ((CalendarAdapter) adapter2).IsEnabledMessage(this.presenter.ColorUtils(initialDate, initialTimeUnit, endDate, endTimeUnit));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setDateRange(Date initialDate, Date endDate) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(initialDate, "");
        Intrinsics.checkNotNullParameter(endDate, "");
        RecyclerView.Adapter adapter = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getAdapter();
        Intrinsics.checkNotNull(adapter, "");
        ((CalendarAdapter) adapter).IsEnabledMessage(this.presenter.IsEnabledMessage(initialDate, endDate));
        int i4 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setRangeSelected(Date initialDate, Date endDate) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(initialDate, "");
            Intrinsics.checkNotNullParameter(endDate, "");
            RecyclerView.Adapter adapter = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getAdapter();
            Intrinsics.checkNotNull(adapter, "");
            ((CalendarAdapter) adapter).IsEnabledMessage(this.presenter.ColorUtilsCompanion(initialDate, endDate));
            return;
        }
        Intrinsics.checkNotNullParameter(initialDate, "");
        Intrinsics.checkNotNullParameter(endDate, "");
        RecyclerView.Adapter adapter2 = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getAdapter();
        Intrinsics.checkNotNull(adapter2, "");
        ((CalendarAdapter) adapter2).IsEnabledMessage(this.presenter.ColorUtilsCompanion(initialDate, endDate));
        throw null;
    }

    public final void setSelectableRange(Date minDate, Date endDate) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(minDate, "");
        RecyclerView.Adapter adapter = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getAdapter();
        Intrinsics.checkNotNull(adapter, "");
        CalendarViewPresenter calendarViewPresenter = this.presenter;
        RecyclerView.Adapter adapter2 = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getAdapter();
        Intrinsics.checkNotNull(adapter2, "");
        ((CalendarAdapter) adapter).IsEnabledMessage(calendarViewPresenter.FlutterError(((CalendarAdapter) adapter2).FlutterError(), minDate, endDate));
        int i4 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 20 / 0;
        }
    }

    public final void setCalendarVOS(List<CalendarVO> vos) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(vos, "");
            RecyclerView.Adapter adapter = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getAdapter();
            Intrinsics.checkNotNull(adapter, "");
            ((CalendarAdapter) adapter).IsEnabledMessage(vos);
            return;
        }
        Intrinsics.checkNotNullParameter(vos, "");
        RecyclerView.Adapter adapter2 = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getAdapter();
        Intrinsics.checkNotNull(adapter2, "");
        ((CalendarAdapter) adapter2).IsEnabledMessage(vos);
        throw null;
    }

    public final void setDateSelectListener(CalendarAdapter.OnDateSelected onDateSelected) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(onDateSelected, "");
            RecyclerView.Adapter adapter = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getAdapter();
            Intrinsics.checkNotNull(adapter, "");
            ((CalendarAdapter) adapter).ColorUtilsCompanion(onDateSelected);
            return;
        }
        Intrinsics.checkNotNullParameter(onDateSelected, "");
        RecyclerView.Adapter adapter2 = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getAdapter();
        Intrinsics.checkNotNull(adapter2, "");
        ((CalendarAdapter) adapter2).ColorUtilsCompanion(onDateSelected);
        throw null;
    }

    @Override // br.com.xpinc.stock.commonsui.calendar.component.presentation.ViewCalendar
    public final void FlutterError(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.smoothScrollToPosition(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.smoothScrollToPosition(p0);
        int i3 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setPresenter(CalendarViewPresenter calendarViewPresenter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(calendarViewPresenter, "");
        this.presenter = calendarViewPresenter;
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final CalendarViewPresenter getPresenter() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        CalendarViewPresenter calendarViewPresenter = this.presenter;
        int i5 = i3 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return calendarViewPresenter;
        }
        throw null;
    }
}
