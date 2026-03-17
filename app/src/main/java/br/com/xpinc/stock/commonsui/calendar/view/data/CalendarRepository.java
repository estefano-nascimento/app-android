package br.com.xpinc.stock.commonsui.calendar.view.data;

import java.util.Date;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J>\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000bH&JH\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000bH&¨\u0006\u000f"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/view/data/CalendarRepository;", "", "getDateRangeYear", "Lkotlin/Pair;", "Ljava/util/Date;", "initialDate", "", "initialTimeUnit", "endDate", "endTimeUnit", "isCurrent", "", "getDateRangeMonth", "getFirstOfMonth", "getLastOfMonth", "commonsui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CalendarRepository {
    Pair<Date, Date> IsEnabledMessageCompanion(int i, int i2, int i3, int i4, boolean z, boolean z2);

    Pair<Date, Date> IsEnabledMessageCompanion(int i, int i2, boolean z);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 1;
        private static int FlutterError;

        public static /* synthetic */ Pair FlutterError(CalendarRepository calendarRepository, int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 83;
            FlutterError = i3 % 128;
            return i3 % 2 != 0 ? calendarRepository.IsEnabledMessageCompanion(i, 0, true) : calendarRepository.IsEnabledMessageCompanion(i, 1, false);
        }

        public static /* synthetic */ Pair FlutterError(CalendarRepository calendarRepository) {
            int i = 2 % 2;
            int i2 = ColorUtils + 75;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Pair<Date, Date> pairIsEnabledMessageCompanion = calendarRepository.IsEnabledMessageCompanion(0, 5, 1, 2, false, true);
            int i4 = ColorUtils + 113;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return pairIsEnabledMessageCompanion;
        }
    }
}
