package br.com.xpinc.stock.commonsui.calendar.component.domain;

import br.com.xpinc.stock.commonsui.calendar.component.data.model.CalendarVO;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007JG\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00030\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH&¢\u0006\u0004\b\u0006\u0010\rJ7\u0010\u000e\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00030\u00022\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H&¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0003H&¢\u0006\u0004\b\u0006\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/domain/CalendarViewInteractor;", "", "Lkotlin/Pair;", "", "Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/CalendarVO;", "Ljava/util/Date;", "ColorUtilsCompanion", "()Lkotlin/Pair;", "", "p0", "p1", "p2", "p3", "(IIII)Lkotlin/Pair;", "ColorUtils", "(Ljava/util/Date;Ljava/util/Date;)Lkotlin/Pair;", "(Ljava/util/Date;Ljava/util/Date;Ljava/util/List;)Lkotlin/Pair;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CalendarViewInteractor {
    Pair<List<CalendarVO>, List<Date>> ColorUtils(Date p0, Date p1);

    Pair<List<CalendarVO>, List<Date>> ColorUtilsCompanion();

    Pair<List<CalendarVO>, List<Date>> ColorUtilsCompanion(int p0, int p1, int p2, int p3);

    Pair<Integer, List<CalendarVO>> ColorUtilsCompanion(Date p0, Date p1, List<? extends Date> p2);
}
