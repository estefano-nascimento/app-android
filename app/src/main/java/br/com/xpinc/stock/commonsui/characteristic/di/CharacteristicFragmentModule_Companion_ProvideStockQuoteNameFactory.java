package br.com.xpinc.stock.commonsui.characteristic.di;

import br.com.xpinc.stock.commonsui.characteristic.di.CharacteristicFragmentModule;
import br.com.xpinc.stock.commonsui.characteristic.presentation.view.StockCharacteristicFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class CharacteristicFragmentModule_Companion_ProvideStockQuoteNameFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<StockCharacteristicFragment> ColorUtils;
    private final CharacteristicFragmentModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.FlutterError, this.ColorUtils.get());
        }
        int i3 = 21 / 0;
        return ColorUtilsCompanion(this.FlutterError, this.ColorUtils.get());
    }

    private static String ColorUtilsCompanion(CharacteristicFragmentModule.Companion companion, StockCharacteristicFragment stockCharacteristicFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(stockCharacteristicFragment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }
}
