package br.com.xpinc.stock.management.position.graph.domain;

import br.com.xpinc.stock.exchange.domain.model.StockPosition;
import dagger.internal.Factory;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionGraphInteractorImpl_Factory implements Factory<StockPositionGraphInteractorImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<BehaviorSubject<List<StockPosition>>> ColorUtilsCompanion;
    private final Provider<BehaviorSubject<String>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockPositionGraphInteractorImpl stockPositionGraphInteractorImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockPositionGraphInteractorImplColorUtilsCompanion;
    }

    private StockPositionGraphInteractorImpl_Factory(Provider<BehaviorSubject<List<StockPosition>>> provider, Provider<BehaviorSubject<String>> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private StockPositionGraphInteractorImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        StockPositionGraphInteractorImpl stockPositionGraphInteractorImpl = new StockPositionGraphInteractorImpl(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return stockPositionGraphInteractorImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockPositionGraphInteractorImpl_Factory ColorUtilsCompanion(Provider<BehaviorSubject<List<StockPosition>>> provider, Provider<BehaviorSubject<String>> provider2) {
        int i = 2 % 2;
        StockPositionGraphInteractorImpl_Factory stockPositionGraphInteractorImpl_Factory = new StockPositionGraphInteractorImpl_Factory(provider, provider2);
        int i2 = FlutterError + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionGraphInteractorImpl_Factory;
    }
}
