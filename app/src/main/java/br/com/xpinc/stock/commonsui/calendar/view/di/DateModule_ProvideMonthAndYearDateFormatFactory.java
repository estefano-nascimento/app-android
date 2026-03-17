package br.com.xpinc.stock.commonsui.calendar.view.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.text.SimpleDateFormat;
import java.util.Locale;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DateModule_ProvideMonthAndYearDateFormatFactory implements Factory<SimpleDateFormat> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Locale> ColorUtils;
    private final DateModule ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        SimpleDateFormat simpleDateFormatIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            simpleDateFormatIsEnabledMessage = IsEnabledMessage();
            int i3 = 78 / 0;
        } else {
            simpleDateFormatIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return simpleDateFormatIsEnabledMessage;
    }

    private DateModule_ProvideMonthAndYearDateFormatFactory(DateModule dateModule, Provider<Locale> provider) {
        this.ColorUtilsCompanion = dateModule;
        this.ColorUtils = provider;
    }

    private SimpleDateFormat IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SimpleDateFormat simpleDateFormatColorUtils = ColorUtils(this.ColorUtilsCompanion, this.ColorUtils.get());
        int i4 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return simpleDateFormatColorUtils;
        }
        throw null;
    }

    public static DateModule_ProvideMonthAndYearDateFormatFactory FlutterError(DateModule dateModule, Provider<Locale> provider) {
        int i = 2 % 2;
        DateModule_ProvideMonthAndYearDateFormatFactory dateModule_ProvideMonthAndYearDateFormatFactory = new DateModule_ProvideMonthAndYearDateFormatFactory(dateModule, provider);
        int i2 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return dateModule_ProvideMonthAndYearDateFormatFactory;
        }
        throw null;
    }

    private static SimpleDateFormat ColorUtils(DateModule dateModule, Locale locale) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) Preconditions.IsEnabledMessage(dateModule.IsEnabledMessageCompanion(locale), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return simpleDateFormat;
        }
        throw null;
    }
}
