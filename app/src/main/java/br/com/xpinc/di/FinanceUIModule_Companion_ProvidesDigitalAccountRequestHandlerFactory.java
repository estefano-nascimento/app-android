package br.com.xpinc.di;

import br.com.xpinc.di.FinanceUIModule;
import br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class FinanceUIModule_Companion_ProvidesDigitalAccountRequestHandlerFactory implements Factory<IDigitalAccountRequestHandler> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtils;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final FinanceUIModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IDigitalAccountRequestHandler iDigitalAccountRequestHandlerColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 93;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iDigitalAccountRequestHandlerColorUtils;
    }

    private IDigitalAccountRequestHandler ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.IsEnabledMessage, this.ColorUtils.get(), this.ColorUtilsCompanion.get());
        }
        int i3 = 2 / 0;
        return ColorUtilsCompanion(this.IsEnabledMessage, this.ColorUtils.get(), this.ColorUtilsCompanion.get());
    }

    private static IDigitalAccountRequestHandler ColorUtilsCompanion(FinanceUIModule.Companion companion, Retrofit retrofit, Retrofit retrofit3) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IDigitalAccountRequestHandler iDigitalAccountRequestHandler = (IDigitalAccountRequestHandler) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(retrofit, retrofit3), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iDigitalAccountRequestHandler;
        }
        throw null;
    }
}
