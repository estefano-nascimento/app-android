package br.com.xpinc.stock.commonsui.calendar.view.di;

import br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class CalendarInstanceModule_ProvidesInstanceFactory implements Factory<XPCalendarDialog> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final CalendarInstanceModule FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPCalendarDialog xPCalendarDialogColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 115;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return xPCalendarDialogColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private CalendarInstanceModule_ProvidesInstanceFactory(CalendarInstanceModule calendarInstanceModule) {
        this.FlutterError = calendarInstanceModule;
    }

    private XPCalendarDialog ColorUtilsCompanion() {
        XPCalendarDialog xPCalendarDialogFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            xPCalendarDialogFlutterError = FlutterError(this.FlutterError);
            int i3 = 76 / 0;
        } else {
            xPCalendarDialogFlutterError = FlutterError(this.FlutterError);
        }
        int i4 = ColorUtilsCompanion + 21;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return xPCalendarDialogFlutterError;
    }

    public static CalendarInstanceModule_ProvidesInstanceFactory ColorUtilsCompanion(CalendarInstanceModule calendarInstanceModule) {
        int i = 2 % 2;
        CalendarInstanceModule_ProvidesInstanceFactory calendarInstanceModule_ProvidesInstanceFactory = new CalendarInstanceModule_ProvidesInstanceFactory(calendarInstanceModule);
        int i2 = ColorUtils + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 74 / 0;
        }
        return calendarInstanceModule_ProvidesInstanceFactory;
    }

    private static XPCalendarDialog FlutterError(CalendarInstanceModule calendarInstanceModule) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        XPCalendarDialog xPCalendarDialog = (XPCalendarDialog) Preconditions.IsEnabledMessage(calendarInstanceModule.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 15;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return xPCalendarDialog;
    }
}
