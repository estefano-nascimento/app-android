package br.com.xpinc.stock.commonsui.calendar.component.data;

import java.util.Date;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J5\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/data/CalendarViewRepository;", "", "", "p0", "p1", "p2", "p3", "", "Ljava/util/Date;", "ColorUtils", "(IIII)Ljava/util/List;", "IsEnabledMessageCompanion", "(Ljava/util/Date;Ljava/util/Date;)Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CalendarViewRepository {
    List<Date> ColorUtils(int p0, int p1, int p2, int p3);

    List<Date> IsEnabledMessageCompanion(Date p0, Date p1);
}
