package br.com.xpinc.stock.commonsui.booking.di;

import br.com.xpinc.stock.commonsui.booking.presentation.view.StockBookingFragment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StockBookingFragmentModule_ProvideBookingThemeFactory implements Factory<Integer> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<StockBookingFragment> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        Integer numColorUtils = ColorUtils();
        int i3 = IsEnabledMessageCompanion + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return numColorUtils;
    }

    private StockBookingFragmentModule_ProvideBookingThemeFactory(Provider<StockBookingFragment> provider) {
        this.IsEnabledMessage = provider;
    }

    private Integer ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Integer.valueOf(IsEnabledMessageCompanion(this.IsEnabledMessage.get()));
            throw null;
        }
        Integer numValueOf = Integer.valueOf(IsEnabledMessageCompanion(this.IsEnabledMessage.get()));
        int i3 = FlutterError + 89;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return numValueOf;
    }

    public static StockBookingFragmentModule_ProvideBookingThemeFactory ColorUtils(Provider<StockBookingFragment> provider) {
        int i = 2 % 2;
        StockBookingFragmentModule_ProvideBookingThemeFactory stockBookingFragmentModule_ProvideBookingThemeFactory = new StockBookingFragmentModule_ProvideBookingThemeFactory(provider);
        int i2 = IsEnabledMessageCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return stockBookingFragmentModule_ProvideBookingThemeFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static int IsEnabledMessageCompanion(StockBookingFragment stockBookingFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            StockBookingFragmentModule.IsEnabledMessage(stockBookingFragment);
            throw null;
        }
        int iIsEnabledMessage = StockBookingFragmentModule.IsEnabledMessage(stockBookingFragment);
        int i3 = FlutterError + 39;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 17 / 0;
        }
        return iIsEnabledMessage;
    }
}
