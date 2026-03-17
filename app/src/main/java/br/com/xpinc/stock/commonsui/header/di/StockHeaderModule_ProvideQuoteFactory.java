package br.com.xpinc.stock.commonsui.header.di;

import br.com.xpinc.stock.exchange.domain.model.Quote;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.BehaviorSubject;

/* JADX INFO: loaded from: classes3.dex */
public final class StockHeaderModule_ProvideQuoteFactory implements Factory<BehaviorSubject<Quote>> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final StockHeaderModule ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<Quote> behaviorSubjectIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 121;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return behaviorSubjectIsEnabledMessage;
    }

    private StockHeaderModule_ProvideQuoteFactory(StockHeaderModule stockHeaderModule) {
        this.ColorUtils = stockHeaderModule;
    }

    private BehaviorSubject<Quote> IsEnabledMessage() {
        BehaviorSubject<Quote> behaviorSubjectIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            behaviorSubjectIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils);
            int i3 = 12 / 0;
        } else {
            behaviorSubjectIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils);
        }
        int i4 = IsEnabledMessage + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return behaviorSubjectIsEnabledMessageCompanion;
    }

    public static StockHeaderModule_ProvideQuoteFactory ColorUtilsCompanion(StockHeaderModule stockHeaderModule) {
        int i = 2 % 2;
        StockHeaderModule_ProvideQuoteFactory stockHeaderModule_ProvideQuoteFactory = new StockHeaderModule_ProvideQuoteFactory(stockHeaderModule);
        int i2 = IsEnabledMessage + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return stockHeaderModule_ProvideQuoteFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static BehaviorSubject<Quote> IsEnabledMessageCompanion(StockHeaderModule stockHeaderModule) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<Quote> behaviorSubject = (BehaviorSubject) Preconditions.IsEnabledMessage(stockHeaderModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return behaviorSubject;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
