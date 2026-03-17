package br.com.xpinc.stock.trading.warranty.di;

import br.com.xpinc.stock.trading.warranty.domain.model.Warranty;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingWarrantyModule_ProvideWarrantyFactory implements Factory<Warranty> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;
    private static final StockTradingWarrantyModule_ProvideWarrantyFactory IsEnabledMessageCompanion = new StockTradingWarrantyModule_ProvideWarrantyFactory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        Warranty warrantyColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            warrantyColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 77 / 0;
        } else {
            warrantyColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = ColorUtils + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return warrantyColorUtilsCompanion;
    }

    static {
        int i = FlutterError + 13;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private static Warranty ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        Warranty warrantyColorUtils = ColorUtils();
        int i3 = IsEnabledMessage + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return warrantyColorUtils;
    }

    private static Warranty ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        Warranty warranty = (Warranty) Preconditions.IsEnabledMessage(StockTradingWarrantyModule.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i3 = IsEnabledMessage + 107;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 10 / 0;
        }
        return warranty;
    }

    public static StockTradingWarrantyModule_ProvideWarrantyFactory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion;
        }
        throw null;
    }
}
