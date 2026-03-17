package br.com.xpinc.stock.commonsui.calendar.component.presentation;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\t\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarItemView;", "p0", "<init>", "(Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarItemView;)V", "FlutterError", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarItemView;", "()Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarItemView;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CalendarItemView IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolder(CalendarItemView calendarItemView) {
        super(calendarItemView);
        Intrinsics.checkNotNullParameter(calendarItemView, "");
        this.IsEnabledMessageCompanion = calendarItemView;
    }

    public final CalendarItemView FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessageCompanion;
        }
        throw null;
    }
}
