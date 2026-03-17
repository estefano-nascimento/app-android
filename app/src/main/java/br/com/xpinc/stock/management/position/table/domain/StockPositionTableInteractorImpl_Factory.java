package br.com.xpinc.stock.management.position.table.domain;

import android.content.res.Resources;
import br.com.xpinc.stock.exchange.domain.model.StockPosition;
import br.com.xpinc.stock.management.position.table.data.StockTableRepository;
import br.com.xpinc.stock.management.position.table.domain.model.StockTypeColumn;
import dagger.internal.Factory;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionTableInteractorImpl_Factory implements Factory<StockPositionTableInteractorImpl> {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<List<StockTypeColumn>> ColorUtils;
    private final Provider<StockTableRepository> ColorUtilsCompanion;
    private final Provider<Resources> FlutterError;
    private final Provider<BehaviorSubject<List<StockPosition>>> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockPositionTableInteractorImpl stockPositionTableInteractorImplIsEnabledMessage = IsEnabledMessage();
        if (i3 != 0) {
            int i4 = 77 / 0;
        }
        return stockPositionTableInteractorImplIsEnabledMessage;
    }

    private StockPositionTableInteractorImpl_Factory(Provider<List<StockTypeColumn>> provider, Provider<BehaviorSubject<List<StockPosition>>> provider2, Provider<StockTableRepository> provider3, Provider<Resources> provider4) {
        this.ColorUtils = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtilsCompanion = provider3;
        this.FlutterError = provider4;
    }

    private StockPositionTableInteractorImpl IsEnabledMessage() {
        int i = 2 % 2;
        StockPositionTableInteractorImpl stockPositionTableInteractorImpl = new StockPositionTableInteractorImpl(this.ColorUtils.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 29;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return stockPositionTableInteractorImpl;
        }
        throw null;
    }

    public static StockPositionTableInteractorImpl_Factory FlutterError(Provider<List<StockTypeColumn>> provider, Provider<BehaviorSubject<List<StockPosition>>> provider2, Provider<StockTableRepository> provider3, Provider<Resources> provider4) {
        int i = 2 % 2;
        StockPositionTableInteractorImpl_Factory stockPositionTableInteractorImpl_Factory = new StockPositionTableInteractorImpl_Factory(provider, provider2, provider3, provider4);
        int i2 = IsEnabledMessageCompanion + 29;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return stockPositionTableInteractorImpl_Factory;
        }
        throw null;
    }
}
