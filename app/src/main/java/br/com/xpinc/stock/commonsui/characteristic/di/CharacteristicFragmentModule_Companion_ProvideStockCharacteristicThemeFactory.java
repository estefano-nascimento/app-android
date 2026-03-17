package br.com.xpinc.stock.commonsui.characteristic.di;

import br.com.xpinc.stock.commonsui.characteristic.di.CharacteristicFragmentModule;
import br.com.xpinc.stock.commonsui.characteristic.presentation.view.StockCharacteristicFragment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class CharacteristicFragmentModule_Companion_ProvideStockCharacteristicThemeFactory implements Factory<Integer> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<StockCharacteristicFragment> ColorUtilsCompanion;
    private final CharacteristicFragmentModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Integer numIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return numIsEnabledMessage;
        }
        throw null;
    }

    private Integer IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Integer.valueOf(IsEnabledMessageCompanion(this.IsEnabledMessage, this.ColorUtilsCompanion.get()));
            throw null;
        }
        Integer numValueOf = Integer.valueOf(IsEnabledMessageCompanion(this.IsEnabledMessage, this.ColorUtilsCompanion.get()));
        int i3 = IsEnabledMessageCompanion + 77;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return numValueOf;
    }

    private static int IsEnabledMessageCompanion(CharacteristicFragmentModule.Companion companion, StockCharacteristicFragment stockCharacteristicFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = companion.IsEnabledMessage(stockCharacteristicFragment);
        int i4 = FlutterError + 9;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 35 / 0;
        }
        return iIsEnabledMessage;
    }
}
