package br.com.xpinc.stock.commonsui.calendar.view.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.text.SimpleDateFormat;
import java.util.Locale;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class DateModule_ProvideViewRequestDateFormatFactory implements Factory<SimpleDateFormat> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Locale> ColorUtils;
    private final DateModule FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SimpleDateFormat simpleDateFormatIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return simpleDateFormatIsEnabledMessageCompanion;
    }

    private SimpleDateFormat IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SimpleDateFormat simpleDateFormatFlutterError = FlutterError(this.FlutterError, this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return simpleDateFormatFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static SimpleDateFormat FlutterError(DateModule dateModule, Locale locale) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) Preconditions.IsEnabledMessage(dateModule.WakelockPlusApi(locale), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 84 / 0;
        }
        return simpleDateFormat;
    }
}
