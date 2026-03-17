package br.com.xpinc.stock.commonsui.calendar.component.presentation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import br.com.xpinc.stock.commonsui.R;
import br.com.xpinc.stock.commonsui.databinding.ViewCalendarItemBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/stock/commonsui/databinding/ViewCalendarItemBinding;", "IsEnabledMessage", "Lbr/com/xpinc/stock/commonsui/databinding/ViewCalendarItemBinding;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/commonsui/databinding/ViewCalendarItemBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CalendarItemView extends LinearLayout {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewCalendarItemBinding IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ViewCalendarItemBinding viewCalendarItemBinding = (ViewCalendarItemBinding) DataBindingUtil.inflate((LayoutInflater) systemService, R.layout.ToggleMessageCompanion, this, true);
        this.IsEnabledMessageCompanion = viewCalendarItemBinding;
        viewCalendarItemBinding.ColorUtilsCompanion(new CalendarViewAdapter());
        CalendarView.setAttrs$default(viewCalendarItemBinding.ColorUtils, attributeSet, 0, 2, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CalendarItemView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 21;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 89;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final ViewCalendarItemBinding IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 87;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ViewCalendarItemBinding viewCalendarItemBinding = this.IsEnabledMessageCompanion;
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 28 / 0;
        }
        return viewCalendarItemBinding;
    }
}
