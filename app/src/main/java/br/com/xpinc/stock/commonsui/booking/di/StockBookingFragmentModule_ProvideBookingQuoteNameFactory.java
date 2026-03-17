package br.com.xpinc.stock.commonsui.booking.di;

import br.com.xpinc.stock.commonsui.booking.presentation.view.StockBookingFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StockBookingFragmentModule_ProvideBookingQuoteNameFactory implements Factory<String> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<StockBookingFragment> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return strIsEnabledMessageCompanion;
    }

    private StockBookingFragmentModule_ProvideBookingQuoteNameFactory(Provider<StockBookingFragment> provider) {
        this.FlutterError = provider;
    }

    private String IsEnabledMessageCompanion() {
        String strColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            strColorUtilsCompanion = ColorUtilsCompanion(this.FlutterError.get());
            int i3 = 78 / 0;
        } else {
            strColorUtilsCompanion = ColorUtilsCompanion(this.FlutterError.get());
        }
        int i4 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    public static StockBookingFragmentModule_ProvideBookingQuoteNameFactory IsEnabledMessageCompanion(Provider<StockBookingFragment> provider) {
        int i = 2 % 2;
        StockBookingFragmentModule_ProvideBookingQuoteNameFactory stockBookingFragmentModule_ProvideBookingQuoteNameFactory = new StockBookingFragmentModule_ProvideBookingQuoteNameFactory(provider);
        int i2 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockBookingFragmentModule_ProvideBookingQuoteNameFactory;
    }

    private static String ColorUtilsCompanion(StockBookingFragment stockBookingFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(StockBookingFragmentModule.FlutterError(stockBookingFragment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 9 / 0;
        }
        return str;
    }
}
