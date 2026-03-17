package br.com.xpinc.stock.commonsui.calendar.view.presentation;

import android.content.res.Resources;
import br.com.xpinc.stock.commonsui.calendar.view.domain.CalendarInteractor;
import dagger.internal.Factory;
import java.text.SimpleDateFormat;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class CalendarViewModel_Factory implements Factory<CalendarViewModel> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<SimpleDateFormat> ColorUtilsCompanion;
    private final Provider<Resources> IsEnabledMessage;
    private final Provider<CalendarInteractor> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        CalendarViewModel calendarViewModelFlutterError = FlutterError();
        int i3 = FlutterError + 55;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return calendarViewModelFlutterError;
    }

    private CalendarViewModel_Factory(Provider<SimpleDateFormat> provider, Provider<CalendarInteractor> provider2, Provider<Resources> provider3) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.IsEnabledMessage = provider3;
    }

    private CalendarViewModel FlutterError() {
        int i = 2 % 2;
        CalendarViewModel calendarViewModel = new CalendarViewModel(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return calendarViewModel;
    }

    public static CalendarViewModel_Factory IsEnabledMessage(Provider<SimpleDateFormat> provider, Provider<CalendarInteractor> provider2, Provider<Resources> provider3) {
        int i = 2 % 2;
        CalendarViewModel_Factory calendarViewModel_Factory = new CalendarViewModel_Factory(provider, provider2, provider3);
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return calendarViewModel_Factory;
    }
}
