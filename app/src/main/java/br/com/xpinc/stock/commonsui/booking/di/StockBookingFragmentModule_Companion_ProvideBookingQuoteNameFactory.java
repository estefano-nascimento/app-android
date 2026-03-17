package br.com.xpinc.stock.commonsui.booking.di;

import br.com.xpinc.stock.commonsui.booking.di.StockBookingFragmentModule;
import br.com.xpinc.stock.commonsui.booking.presentation.view.StockBookingFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockBookingFragmentModule_Companion_ProvideBookingQuoteNameFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final StockBookingFragmentModule.Companion ColorUtilsCompanion;
    private final Provider<StockBookingFragment> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessage;
    }

    private String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.IsEnabledMessage.get());
        }
        IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.IsEnabledMessage.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String IsEnabledMessageCompanion(StockBookingFragmentModule.Companion companion, StockBookingFragment stockBookingFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(stockBookingFragment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
