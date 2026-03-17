package br.com.xpinc.stock.commonsui.calendar.view.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.text.SimpleDateFormat;
import java.util.Locale;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class DateModule_ProvideViewDateTimeFormatFactory implements Factory<SimpleDateFormat> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Locale> ColorUtils;
    private final DateModule ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        SimpleDateFormat simpleDateFormatIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessageCompanion + 13;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 11 / 0;
        }
        return simpleDateFormatIsEnabledMessage;
    }

    private SimpleDateFormat IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SimpleDateFormat simpleDateFormatColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion, this.ColorUtils.get());
        int i4 = IsEnabledMessageCompanion + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return simpleDateFormatColorUtilsCompanion;
        }
        throw null;
    }

    private static SimpleDateFormat ColorUtilsCompanion(DateModule dateModule, Locale locale) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) Preconditions.IsEnabledMessage(dateModule.FlutterError(locale), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
        int i5 = FlutterError + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return simpleDateFormat;
        }
        throw null;
    }
}
