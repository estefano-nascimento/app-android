package br.com.xpinc.stock.commonsui.calendar.view.data;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class CalendarRepositoryImp_Factory implements Factory<CalendarRepositoryImp> {
    private static final CalendarRepositoryImp_Factory ColorUtils = new CalendarRepositoryImp_Factory();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CalendarRepositoryImp calendarRepositoryImpIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return calendarRepositoryImpIsEnabledMessageCompanion;
    }

    static {
        int i = FlutterError + 101;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private static CalendarRepositoryImp IsEnabledMessageCompanion() {
        int i = 2 % 2;
        CalendarRepositoryImp calendarRepositoryImp = new CalendarRepositoryImp();
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 97 / 0;
        }
        return calendarRepositoryImp;
    }

    public static CalendarRepositoryImp_Factory ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 5;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        CalendarRepositoryImp_Factory calendarRepositoryImp_Factory = ColorUtils;
        int i5 = i2 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return calendarRepositoryImp_Factory;
        }
        throw null;
    }
}
