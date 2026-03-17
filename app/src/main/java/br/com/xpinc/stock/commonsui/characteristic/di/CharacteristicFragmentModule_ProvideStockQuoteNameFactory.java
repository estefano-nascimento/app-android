package br.com.xpinc.stock.commonsui.characteristic.di;

import br.com.xpinc.stock.commonsui.characteristic.presentation.view.StockCharacteristicFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class CharacteristicFragmentModule_ProvideStockQuoteNameFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<StockCharacteristicFragment> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 23;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    private CharacteristicFragmentModule_ProvideStockQuoteNameFactory(Provider<StockCharacteristicFragment> provider) {
        this.FlutterError = provider;
    }

    private String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError.get());
        int i4 = IsEnabledMessageCompanion + 85;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    public static CharacteristicFragmentModule_ProvideStockQuoteNameFactory ColorUtilsCompanion(Provider<StockCharacteristicFragment> provider) {
        int i = 2 % 2;
        CharacteristicFragmentModule_ProvideStockQuoteNameFactory characteristicFragmentModule_ProvideStockQuoteNameFactory = new CharacteristicFragmentModule_ProvideStockQuoteNameFactory(provider);
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return characteristicFragmentModule_ProvideStockQuoteNameFactory;
        }
        throw null;
    }

    private static String IsEnabledMessageCompanion(StockCharacteristicFragment stockCharacteristicFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(CharacteristicFragmentModule.ColorUtilsCompanion(stockCharacteristicFragment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (String) objIsEnabledMessage;
        }
        throw null;
    }
}
