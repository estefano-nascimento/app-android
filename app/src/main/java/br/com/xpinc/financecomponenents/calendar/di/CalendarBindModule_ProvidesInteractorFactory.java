package br.com.xpinc.financecomponenents.calendar.di;

import br.com.xpinc.financecomponenents.calendar.XPCalendarDialog;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class CalendarBindModule_ProvidesInteractorFactory implements Factory<XPCalendarDialog> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final CalendarBindModule FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPCalendarDialog xPCalendarDialogIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 0;
        }
        return xPCalendarDialogIsEnabledMessage;
    }

    private XPCalendarDialog IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.FlutterError);
        }
        ColorUtilsCompanion(this.FlutterError);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static XPCalendarDialog ColorUtilsCompanion(CalendarBindModule calendarBindModule) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        XPCalendarDialog xPCalendarDialog = (XPCalendarDialog) Preconditions.IsEnabledMessage(calendarBindModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 10 / 0;
        }
        return xPCalendarDialog;
    }
}
