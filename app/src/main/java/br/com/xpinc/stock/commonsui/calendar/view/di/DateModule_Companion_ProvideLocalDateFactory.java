package br.com.xpinc.stock.commonsui.calendar.view.di;

import br.com.xpinc.stock.commonsui.calendar.view.di.DateModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.Date;

/* JADX INFO: loaded from: classes8.dex */
public final class DateModule_Companion_ProvideLocalDateFactory implements Factory<Date> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final DateModule.Companion ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        Date dateFlutterError = FlutterError();
        int i3 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 2 / 0;
        }
        return dateFlutterError;
    }

    private Date FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Date dateColorUtils = ColorUtils(this.ColorUtils);
        int i4 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return dateColorUtils;
    }

    private static Date ColorUtils(DateModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Date date = (Date) Preconditions.IsEnabledMessage(companion.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return date;
    }
}
