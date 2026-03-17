package br.com.xpinc.stock.commonsui.calendar.view.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class DateModule_ProvideLocalDateFactory implements Factory<Date> {
    private static int ColorUtils = 0;
    private static final DateModule_ProvideLocalDateFactory ColorUtilsCompanion = new DateModule_ProvideLocalDateFactory();
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Date dateIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 70 / 0;
        }
        return dateIsEnabledMessageCompanion;
    }

    static {
        int i = IsEnabledMessage + 19;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static Date IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Date dateColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 91 / 0;
        }
        return dateColorUtils;
    }

    private static Date ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Date date = (Date) Preconditions.IsEnabledMessage(DateModule.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 27;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return date;
        }
        throw null;
    }

    public static DateModule_ProvideLocalDateFactory FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
