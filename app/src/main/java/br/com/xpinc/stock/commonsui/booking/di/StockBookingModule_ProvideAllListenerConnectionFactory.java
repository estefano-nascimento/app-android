package br.com.xpinc.stock.commonsui.booking.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes3.dex */
public final class StockBookingModule_ProvideAllListenerConnectionFactory implements Factory<PublishSubject<Boolean>> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final StockBookingModule FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectIsEnabledMessage;
    }

    private StockBookingModule_ProvideAllListenerConnectionFactory(StockBookingModule stockBookingModule) {
        this.FlutterError = stockBookingModule;
    }

    private PublishSubject<Boolean> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectColorUtils = ColorUtils(this.FlutterError);
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectColorUtils;
    }

    public static StockBookingModule_ProvideAllListenerConnectionFactory FlutterError(StockBookingModule stockBookingModule) {
        int i = 2 % 2;
        StockBookingModule_ProvideAllListenerConnectionFactory stockBookingModule_ProvideAllListenerConnectionFactory = new StockBookingModule_ProvideAllListenerConnectionFactory(stockBookingModule);
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockBookingModule_ProvideAllListenerConnectionFactory;
    }

    private static PublishSubject<Boolean> ColorUtils(StockBookingModule stockBookingModule) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(stockBookingModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
        return publishSubject;
    }
}
