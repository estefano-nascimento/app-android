package br.com.xpinc.stock.commonsui.calendar.view.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.text.SimpleDateFormat;
import java.util.Locale;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DateModule_ProvideYearDateFormatFactory implements Factory<SimpleDateFormat> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final DateModule ColorUtils;
    private final Provider<Locale> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private DateModule_ProvideYearDateFormatFactory(DateModule dateModule, Provider<Locale> provider) {
        this.ColorUtils = dateModule;
        this.IsEnabledMessage = provider;
    }

    private SimpleDateFormat FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SimpleDateFormat simpleDateFormatFlutterError = FlutterError(this.ColorUtils, this.IsEnabledMessage.get());
        int i4 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 10 / 0;
        }
        return simpleDateFormatFlutterError;
    }

    public static DateModule_ProvideYearDateFormatFactory IsEnabledMessage(DateModule dateModule, Provider<Locale> provider) {
        int i = 2 % 2;
        DateModule_ProvideYearDateFormatFactory dateModule_ProvideYearDateFormatFactory = new DateModule_ProvideYearDateFormatFactory(dateModule, provider);
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 79 / 0;
        }
        return dateModule_ProvideYearDateFormatFactory;
    }

    private static SimpleDateFormat FlutterError(DateModule dateModule, Locale locale) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) Preconditions.IsEnabledMessage(dateModule.ToggleMessage(locale), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 25 / 0;
        }
        return simpleDateFormat;
    }
}
