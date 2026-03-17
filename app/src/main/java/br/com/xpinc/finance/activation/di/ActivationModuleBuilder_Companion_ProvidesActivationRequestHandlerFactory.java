package br.com.xpinc.finance.activation.di;

import br.com.xpinc.finance.activation.di.ActivationModuleBuilder;
import br.com.xpinc.finance.activation.service.IActivationRequestHandler;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class ActivationModuleBuilder_Companion_ProvidesActivationRequestHandlerFactory implements Factory<IActivationRequestHandler> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ActivationModuleBuilder.Companion ColorUtils;
    private final Provider<UserSessionManager> ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IActivationRequestHandler iActivationRequestHandlerFlutterError = FlutterError();
        int i4 = FlutterError + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iActivationRequestHandlerFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private IActivationRequestHandler FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IActivationRequestHandler iActivationRequestHandlerFlutterError = FlutterError(this.ColorUtils, this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessageCompanion + 67;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 61 / 0;
        }
        return iActivationRequestHandlerFlutterError;
    }

    private static IActivationRequestHandler FlutterError(ActivationModuleBuilder.Companion companion, Retrofit retrofit, UserSessionManager userSessionManager) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IActivationRequestHandler iActivationRequestHandler = (IActivationRequestHandler) Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit, userSessionManager), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iActivationRequestHandler;
    }
}
