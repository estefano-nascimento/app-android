package br.com.xpinc.stock.commonsui.characteristic.di;

import br.com.xpinc.stock.commonsui.characteristic.di.StockCharacteristicModule;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.BehaviorSubject;

/* JADX INFO: loaded from: classes8.dex */
public final class StockCharacteristicModule_Companion_ProvideQuoteFactory implements Factory<BehaviorSubject<Quote>> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final StockCharacteristicModule.Companion ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<Quote> behaviorSubjectColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 72 / 0;
        }
        return behaviorSubjectColorUtilsCompanion;
    }

    private BehaviorSubject<Quote> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(this.ColorUtils);
            throw null;
        }
        BehaviorSubject<Quote> behaviorSubjectColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils);
        int i3 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return behaviorSubjectColorUtilsCompanion;
    }

    private static BehaviorSubject<Quote> ColorUtilsCompanion(StockCharacteristicModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<Quote> behaviorSubject = (BehaviorSubject) Preconditions.IsEnabledMessage(companion.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return behaviorSubject;
        }
        throw null;
    }
}
