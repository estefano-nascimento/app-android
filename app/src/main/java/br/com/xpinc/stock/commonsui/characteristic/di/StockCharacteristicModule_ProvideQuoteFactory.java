package br.com.xpinc.stock.commonsui.characteristic.di;

import br.com.xpinc.stock.exchange.domain.model.Quote;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.BehaviorSubject;

/* JADX INFO: loaded from: classes3.dex */
public final class StockCharacteristicModule_ProvideQuoteFactory implements Factory<BehaviorSubject<Quote>> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final StockCharacteristicModule_ProvideQuoteFactory IsEnabledMessage = new StockCharacteristicModule_ProvideQuoteFactory();
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<Quote> behaviorSubjectColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 != 0) {
            int i4 = 66 / 0;
        }
        return behaviorSubjectColorUtilsCompanion;
    }

    static {
        int i = ColorUtils + 19;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static BehaviorSubject<Quote> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<Quote> behaviorSubjectIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return behaviorSubjectIsEnabledMessageCompanion;
    }

    private static BehaviorSubject<Quote> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<Quote> behaviorSubject = (BehaviorSubject) Preconditions.IsEnabledMessage(StockCharacteristicModule.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return behaviorSubject;
    }

    public static StockCharacteristicModule_ProvideQuoteFactory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockCharacteristicModule_ProvideQuoteFactory stockCharacteristicModule_ProvideQuoteFactory = IsEnabledMessage;
        if (i3 != 0) {
            int i4 = 15 / 0;
        }
        return stockCharacteristicModule_ProvideQuoteFactory;
    }
}
