package br.com.xpinc.stock.commonsui.booking.di;

import br.com.xpinc.stock.commonsui.booking.di.StockBookingFragmentModule;
import br.com.xpinc.stock.commonsui.booking.presentation.view.StockBookingFragment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockBookingFragmentModule_Companion_ProvideBookingThemeFactory implements Factory<Integer> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<StockBookingFragment> ColorUtilsCompanion;
    private final StockBookingFragmentModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer numFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return numFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private Integer FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer numValueOf = Integer.valueOf(IsEnabledMessageCompanion(this.FlutterError, this.ColorUtilsCompanion.get()));
        int i4 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return numValueOf;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static int IsEnabledMessageCompanion(StockBookingFragmentModule.Companion companion, StockBookingFragment stockBookingFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return companion.IsEnabledMessageCompanion(stockBookingFragment);
        }
        companion.IsEnabledMessageCompanion(stockBookingFragment);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
