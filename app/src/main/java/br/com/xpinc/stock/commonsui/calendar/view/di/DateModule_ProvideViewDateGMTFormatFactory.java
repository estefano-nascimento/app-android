package br.com.xpinc.stock.commonsui.calendar.view.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.text.SimpleDateFormat;
import java.util.Locale;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class DateModule_ProvideViewDateGMTFormatFactory implements Factory<SimpleDateFormat> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Locale> ColorUtils;
    private final DateModule ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SimpleDateFormat simpleDateFormatColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 43;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return simpleDateFormatColorUtilsCompanion;
    }

    private SimpleDateFormat ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(this.ColorUtilsCompanion, this.ColorUtils.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SimpleDateFormat simpleDateFormatColorUtils = ColorUtils(this.ColorUtilsCompanion, this.ColorUtils.get());
        int i3 = FlutterError + 61;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 48 / 0;
        }
        return simpleDateFormatColorUtils;
    }

    private static SimpleDateFormat ColorUtils(DateModule dateModule, Locale locale) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) Preconditions.IsEnabledMessage(dateModule.IsEnabledMessage(locale), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 81;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return simpleDateFormat;
    }
}
