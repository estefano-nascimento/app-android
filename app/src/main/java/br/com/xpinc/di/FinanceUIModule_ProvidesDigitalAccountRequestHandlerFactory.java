package br.com.xpinc.di;

import br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class FinanceUIModule_ProvidesDigitalAccountRequestHandlerFactory implements Factory<IDigitalAccountRequestHandler> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IDigitalAccountRequestHandler iDigitalAccountRequestHandlerColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 11;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iDigitalAccountRequestHandlerColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FinanceUIModule_ProvidesDigitalAccountRequestHandlerFactory(Provider<Retrofit> provider, Provider<Retrofit> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private IDigitalAccountRequestHandler ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
            throw null;
        }
        IDigitalAccountRequestHandler iDigitalAccountRequestHandlerIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i3 = ColorUtils + 43;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return iDigitalAccountRequestHandlerIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static FinanceUIModule_ProvidesDigitalAccountRequestHandlerFactory ColorUtilsCompanion(Provider<Retrofit> provider, Provider<Retrofit> provider2) {
        int i = 2 % 2;
        FinanceUIModule_ProvidesDigitalAccountRequestHandlerFactory financeUIModule_ProvidesDigitalAccountRequestHandlerFactory = new FinanceUIModule_ProvidesDigitalAccountRequestHandlerFactory(provider, provider2);
        int i2 = FlutterError + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return financeUIModule_ProvidesDigitalAccountRequestHandlerFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static IDigitalAccountRequestHandler IsEnabledMessageCompanion(Retrofit retrofit, Retrofit retrofit3) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(FinanceUIModule.ColorUtils(retrofit, retrofit3), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (IDigitalAccountRequestHandler) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
