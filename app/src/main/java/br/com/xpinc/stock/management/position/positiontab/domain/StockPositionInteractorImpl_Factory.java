package br.com.xpinc.stock.management.position.positiontab.domain;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.ExchangeOrderDataSource;
import br.com.xpinc.stock.exchange.data.ExchangePositionDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeSecurityListDataSource;
import br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableRepository;
import br.com.xpinc.stock.management.position.positiontab.data.StockPositionRepository;
import br.com.xpinc.stock.management.position.positiontab.data.StockPositionSSERepository;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockFooterPosition;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionInteractorImpl_Factory implements Factory<StockPositionInteractorImpl> {
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final Provider<ExchangeOrderDataSource> ColorUtils;
    private final Provider<CustomerCache> ColorUtilsCompanion;
    private final Provider<ExchangePositionDataSource> FlutterError;
    private final Provider<ExchangeSecurityListDataSource> IsEnabledMessage;
    private final Provider<ExchangeQuoteDataSource> IsEnabledMessageCompanion;
    private final Provider<RemoteConfigRepository> Messages_gKt;
    private final Provider<StockPositionRepository> ToggleMessage;
    private final Provider<Resources> ToggleMessageCompanion;
    private final Provider<StockPositionOrderTableRepository> WakelockPlusApi;
    private final Provider<StockPositionSSERepository> WakelockPlusApiCompanion;
    private final Provider<StockFooterPosition> WakelockPlusApiCompanioncodec2;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockPositionInteractorImpl_Factory(Provider<ExchangeQuoteDataSource> provider, Provider<ExchangeOrderDataSource> provider2, Provider<ExchangePositionDataSource> provider3, Provider<StockPositionRepository> provider4, Provider<StockPositionOrderTableRepository> provider5, Provider<Resources> provider6, Provider<StockFooterPosition> provider7, Provider<CustomerCache> provider8, Provider<RemoteConfigRepository> provider9, Provider<StockPositionSSERepository> provider10, Provider<ExchangeSecurityListDataSource> provider11) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
        this.FlutterError = provider3;
        this.ToggleMessage = provider4;
        this.WakelockPlusApi = provider5;
        this.ToggleMessageCompanion = provider6;
        this.WakelockPlusApiCompanioncodec2 = provider7;
        this.ColorUtilsCompanion = provider8;
        this.Messages_gKt = provider9;
        this.WakelockPlusApiCompanion = provider10;
        this.IsEnabledMessage = provider11;
    }

    private StockPositionInteractorImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        StockPositionInteractorImpl stockPositionInteractorImpl = new StockPositionInteractorImpl(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.FlutterError.get(), this.ToggleMessage.get(), this.WakelockPlusApi.get(), this.ToggleMessageCompanion.get(), this.WakelockPlusApiCompanioncodec2.get(), this.ColorUtilsCompanion.get(), this.Messages_gKt.get(), this.WakelockPlusApiCompanion.get(), this.IsEnabledMessage.get());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 125;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionInteractorImpl;
    }

    public static StockPositionInteractorImpl_Factory IsEnabledMessage(Provider<ExchangeQuoteDataSource> provider, Provider<ExchangeOrderDataSource> provider2, Provider<ExchangePositionDataSource> provider3, Provider<StockPositionRepository> provider4, Provider<StockPositionOrderTableRepository> provider5, Provider<Resources> provider6, Provider<StockFooterPosition> provider7, Provider<CustomerCache> provider8, Provider<RemoteConfigRepository> provider9, Provider<StockPositionSSERepository> provider10, Provider<ExchangeSecurityListDataSource> provider11) {
        int i = 2 % 2;
        StockPositionInteractorImpl_Factory stockPositionInteractorImpl_Factory = new StockPositionInteractorImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
        int i2 = WakelockPlusApiCodec + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return stockPositionInteractorImpl_Factory;
        }
        throw null;
    }
}
