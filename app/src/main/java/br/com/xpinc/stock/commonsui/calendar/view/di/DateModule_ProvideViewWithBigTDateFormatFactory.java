package br.com.xpinc.stock.commonsui.calendar.view.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.text.SimpleDateFormat;
import java.util.Locale;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DateModule_ProvideViewWithBigTDateFormatFactory implements Factory<SimpleDateFormat> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Locale> FlutterError;
    private final DateModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SimpleDateFormat simpleDateFormatFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return simpleDateFormatFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private DateModule_ProvideViewWithBigTDateFormatFactory(DateModule dateModule, Provider<Locale> provider) {
        this.IsEnabledMessageCompanion = dateModule;
        this.FlutterError = provider;
    }

    private SimpleDateFormat FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils(this.IsEnabledMessageCompanion, this.FlutterError.get());
            obj.hashCode();
            throw null;
        }
        SimpleDateFormat simpleDateFormatColorUtils = ColorUtils(this.IsEnabledMessageCompanion, this.FlutterError.get());
        int i3 = ColorUtilsCompanion + 55;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return simpleDateFormatColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    public static DateModule_ProvideViewWithBigTDateFormatFactory FlutterError(DateModule dateModule, Provider<Locale> provider) {
        int i = 2 % 2;
        DateModule_ProvideViewWithBigTDateFormatFactory dateModule_ProvideViewWithBigTDateFormatFactory = new DateModule_ProvideViewWithBigTDateFormatFactory(dateModule, provider);
        int i2 = ColorUtilsCompanion + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return dateModule_ProvideViewWithBigTDateFormatFactory;
    }

    public static SimpleDateFormat ColorUtils(DateModule dateModule, Locale locale) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) Preconditions.IsEnabledMessage(dateModule.Messages_gKt(locale), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 29;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return simpleDateFormat;
    }
}
