package br.com.xpinc.stock.commonsui.characteristic.di;

import br.com.xpinc.stock.commonsui.characteristic.presentation.view.StockCharacteristicFragment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class CharacteristicFragmentModule_ProvideStockCharacteristicThemeFactory implements Factory<Integer> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<StockCharacteristicFragment> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        Integer numFlutterError;
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            numFlutterError = FlutterError();
            int i3 = 72 / 0;
        } else {
            numFlutterError = FlutterError();
        }
        int i4 = FlutterError + 13;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return numFlutterError;
        }
        throw null;
    }

    private CharacteristicFragmentModule_ProvideStockCharacteristicThemeFactory(Provider<StockCharacteristicFragment> provider) {
        this.ColorUtils = provider;
    }

    private Integer FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Integer numValueOf = Integer.valueOf(IsEnabledMessage(this.ColorUtils.get()));
        int i4 = FlutterError + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return numValueOf;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static CharacteristicFragmentModule_ProvideStockCharacteristicThemeFactory IsEnabledMessage(Provider<StockCharacteristicFragment> provider) {
        int i = 2 % 2;
        CharacteristicFragmentModule_ProvideStockCharacteristicThemeFactory characteristicFragmentModule_ProvideStockCharacteristicThemeFactory = new CharacteristicFragmentModule_ProvideStockCharacteristicThemeFactory(provider);
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return characteristicFragmentModule_ProvideStockCharacteristicThemeFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static int IsEnabledMessage(StockCharacteristicFragment stockCharacteristicFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = CharacteristicFragmentModule.IsEnabledMessage(stockCharacteristicFragment);
        int i4 = IsEnabledMessage + 55;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iIsEnabledMessage;
    }
}
