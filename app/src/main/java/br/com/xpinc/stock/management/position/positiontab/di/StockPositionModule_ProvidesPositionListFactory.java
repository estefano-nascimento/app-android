package br.com.xpinc.stock.management.position.positiontab.di;

import br.com.xpinc.stock.exchange.domain.model.StockPosition;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionModule_ProvidesPositionListFactory implements Factory<BehaviorSubject<List<StockPosition>>> {
    private static int ColorUtils = 1;
    private static final StockPositionModule_ProvidesPositionListFactory ColorUtilsCompanion = new StockPositionModule_ProvidesPositionListFactory();
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 51;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 36 / 0;
        }
    }

    private static BehaviorSubject<List<StockPosition>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private static BehaviorSubject<List<StockPosition>> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (BehaviorSubject) Preconditions.IsEnabledMessage(StockPositionModule.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        }
        int i3 = 45 / 0;
        return (BehaviorSubject) Preconditions.IsEnabledMessage(StockPositionModule.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static StockPositionModule_ProvidesPositionListFactory FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 71;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        StockPositionModule_ProvidesPositionListFactory stockPositionModule_ProvidesPositionListFactory = ColorUtilsCompanion;
        int i4 = i2 + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockPositionModule_ProvidesPositionListFactory;
        }
        throw null;
    }
}
