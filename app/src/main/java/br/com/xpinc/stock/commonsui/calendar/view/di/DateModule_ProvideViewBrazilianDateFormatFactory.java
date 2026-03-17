package br.com.xpinc.stock.commonsui.calendar.view.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.text.SimpleDateFormat;
import java.util.Locale;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DateModule_ProvideViewBrazilianDateFormatFactory implements Factory<SimpleDateFormat> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Locale> ColorUtils;
    private final DateModule ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private DateModule_ProvideViewBrazilianDateFormatFactory(DateModule dateModule, Provider<Locale> provider) {
        this.ColorUtilsCompanion = dateModule;
        this.ColorUtils = provider;
    }

    private SimpleDateFormat ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(this.ColorUtilsCompanion, this.ColorUtils.get());
        }
        int i3 = 41 / 0;
        return ColorUtils(this.ColorUtilsCompanion, this.ColorUtils.get());
    }

    public static DateModule_ProvideViewBrazilianDateFormatFactory ColorUtils(DateModule dateModule, Provider<Locale> provider) {
        int i = 2 % 2;
        DateModule_ProvideViewBrazilianDateFormatFactory dateModule_ProvideViewBrazilianDateFormatFactory = new DateModule_ProvideViewBrazilianDateFormatFactory(dateModule, provider);
        int i2 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return dateModule_ProvideViewBrazilianDateFormatFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static SimpleDateFormat ColorUtils(DateModule dateModule, Locale locale) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(dateModule.ColorUtils(locale), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) objIsEnabledMessage;
        int i4 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return simpleDateFormat;
    }
}
