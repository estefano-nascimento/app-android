package br.com.xpinc.stock.commonsui.calendar.component.presentation;

import br.com.xpinc.stock.commonsui.calendar.component.data.model.CalendarVO;
import br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u000fJ5\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\b\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarViewPresenter;", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarAdapter$CalendarClearList;", "", "Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/CalendarVO;", "IsEnabledMessageCompanion", "()Ljava/util/List;", "", "p0", "p1", "p2", "p3", "ColorUtils", "(IIII)Ljava/util/List;", "Ljava/util/Date;", "IsEnabledMessage", "(Ljava/util/Date;Ljava/util/Date;)Ljava/util/List;", "ColorUtilsCompanion", "FlutterError", "(Ljava/util/List;Ljava/util/Date;Ljava/util/Date;)Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CalendarViewPresenter extends CalendarAdapter.CalendarClearList {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    List<CalendarVO> ColorUtils(int p0, int p1, int p2, int p3);

    List<CalendarVO> ColorUtilsCompanion(Date p0, Date p1);

    List<CalendarVO> FlutterError(List<CalendarVO> p0, Date p1, Date p2);

    List<CalendarVO> IsEnabledMessage(Date p0, Date p1);

    List<CalendarVO> IsEnabledMessageCompanion();
}
