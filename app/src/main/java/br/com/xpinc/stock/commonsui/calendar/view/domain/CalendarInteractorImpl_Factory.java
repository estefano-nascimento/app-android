package br.com.xpinc.stock.commonsui.calendar.view.domain;

import br.com.xpinc.stock.commonsui.calendar.view.data.CalendarRepository;
import dagger.internal.Factory;
import java.text.SimpleDateFormat;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class CalendarInteractorImpl_Factory implements Factory<CalendarInteractorImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<SimpleDateFormat> ColorUtils;
    private final Provider<CalendarRepository> FlutterError;
    private final Provider<SimpleDateFormat> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CalendarInteractorImpl calendarInteractorImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return calendarInteractorImplColorUtilsCompanion;
    }

    private CalendarInteractorImpl_Factory(Provider<SimpleDateFormat> provider, Provider<SimpleDateFormat> provider2, Provider<CalendarRepository> provider3) {
        this.IsEnabledMessage = provider;
        this.ColorUtils = provider2;
        this.FlutterError = provider3;
    }

    private CalendarInteractorImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        CalendarInteractorImpl calendarInteractorImpl = new CalendarInteractorImpl(this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return calendarInteractorImpl;
        }
        throw null;
    }

    public static CalendarInteractorImpl_Factory ColorUtils(Provider<SimpleDateFormat> provider, Provider<SimpleDateFormat> provider2, Provider<CalendarRepository> provider3) {
        int i = 2 % 2;
        CalendarInteractorImpl_Factory calendarInteractorImpl_Factory = new CalendarInteractorImpl_Factory(provider, provider2, provider3);
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return calendarInteractorImpl_Factory;
        }
        throw null;
    }
}
