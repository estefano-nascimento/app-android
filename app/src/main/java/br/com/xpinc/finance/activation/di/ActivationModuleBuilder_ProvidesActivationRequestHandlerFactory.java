package br.com.xpinc.finance.activation.di;

import br.com.xpinc.finance.activation.service.IActivationRequestHandler;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class ActivationModuleBuilder_ProvidesActivationRequestHandlerFactory implements Factory<IActivationRequestHandler> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Retrofit> FlutterError;
    private final Provider<UserSessionManager> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IActivationRequestHandler iActivationRequestHandlerColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 99;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 40 / 0;
        }
        return iActivationRequestHandlerColorUtils;
    }

    private ActivationModuleBuilder_ProvidesActivationRequestHandlerFactory(Provider<Retrofit> provider, Provider<UserSessionManager> provider2) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private IActivationRequestHandler ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IActivationRequestHandler iActivationRequestHandlerColorUtilsCompanion = ColorUtilsCompanion(this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 11;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
        return iActivationRequestHandlerColorUtilsCompanion;
    }

    public static ActivationModuleBuilder_ProvidesActivationRequestHandlerFactory ColorUtilsCompanion(Provider<Retrofit> provider, Provider<UserSessionManager> provider2) {
        int i = 2 % 2;
        ActivationModuleBuilder_ProvidesActivationRequestHandlerFactory activationModuleBuilder_ProvidesActivationRequestHandlerFactory = new ActivationModuleBuilder_ProvidesActivationRequestHandlerFactory(provider, provider2);
        int i2 = ColorUtils + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return activationModuleBuilder_ProvidesActivationRequestHandlerFactory;
        }
        throw null;
    }

    private static IActivationRequestHandler ColorUtilsCompanion(Retrofit retrofit, UserSessionManager userSessionManager) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IActivationRequestHandler iActivationRequestHandler = (IActivationRequestHandler) Preconditions.IsEnabledMessage(ActivationModuleBuilder.IsEnabledMessageCompanion(retrofit, userSessionManager), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 5;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iActivationRequestHandler;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
