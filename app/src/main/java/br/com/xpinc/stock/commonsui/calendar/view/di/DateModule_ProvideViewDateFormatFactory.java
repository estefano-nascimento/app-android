package br.com.xpinc.stock.commonsui.calendar.view.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.text.SimpleDateFormat;
import java.util.Locale;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DateModule_ProvideViewDateFormatFactory implements Factory<SimpleDateFormat> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Locale> FlutterError;
    private final DateModule IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SimpleDateFormat simpleDateFormatColorUtils = ColorUtils();
        int i4 = ColorUtils + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return simpleDateFormatColorUtils;
        }
        throw null;
    }

    private DateModule_ProvideViewDateFormatFactory(DateModule dateModule, Provider<Locale> provider) {
        this.IsEnabledMessage = dateModule;
        this.FlutterError = provider;
    }

    private SimpleDateFormat ColorUtils() {
        SimpleDateFormat simpleDateFormatIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            simpleDateFormatIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage, this.FlutterError.get());
            int i3 = 97 / 0;
        } else {
            simpleDateFormatIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage, this.FlutterError.get());
        }
        int i4 = ColorUtilsCompanion + 97;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return simpleDateFormatIsEnabledMessage;
    }

    public static DateModule_ProvideViewDateFormatFactory FlutterError(DateModule dateModule, Provider<Locale> provider) {
        int i = 2 % 2;
        DateModule_ProvideViewDateFormatFactory dateModule_ProvideViewDateFormatFactory = new DateModule_ProvideViewDateFormatFactory(dateModule, provider);
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return dateModule_ProvideViewDateFormatFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SimpleDateFormat IsEnabledMessage(DateModule dateModule, Locale locale) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(dateModule.ColorUtilsCompanion(locale), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (SimpleDateFormat) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
