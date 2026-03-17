package br.com.xpinc.stock.trading.warranty.di;

import br.com.xpinc.stock.trading.warranty.di.StockTradingWarrantyModule;
import br.com.xpinc.stock.trading.warranty.domain.model.Warranty;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes9.dex */
public final class StockTradingWarrantyModule_Companion_ProvideWarrantyFactory implements Factory<Warranty> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final StockTradingWarrantyModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Warranty warrantyIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 61;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return warrantyIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private Warranty IsEnabledMessage() {
        Warranty warrantyIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            warrantyIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion);
            int i3 = 71 / 0;
        } else {
            warrantyIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion);
        }
        int i4 = FlutterError + 67;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return warrantyIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static Warranty IsEnabledMessage(StockTradingWarrantyModule.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Warranty warranty = (Warranty) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 77;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return warranty;
    }
}
