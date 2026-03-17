package br.com.xpinc.finance.transfer.di;

import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class TransferenceModuleBuilder_ProvidesTransferenceRequestHandlerFactory implements Factory<ITransferenceRequestHandler> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<UserSessionManager> FlutterError;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ITransferenceRequestHandler iTransferenceRequestHandlerColorUtils = ColorUtils();
        int i3 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 96 / 0;
        }
        return iTransferenceRequestHandlerColorUtils;
    }

    private TransferenceModuleBuilder_ProvidesTransferenceRequestHandlerFactory(Provider<Retrofit> provider, Provider<UserSessionManager> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.FlutterError = provider2;
    }

    private ITransferenceRequestHandler ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError(this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
            throw null;
        }
        ITransferenceRequestHandler iTransferenceRequestHandlerFlutterError = FlutterError(this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i3 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return iTransferenceRequestHandlerFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    public static TransferenceModuleBuilder_ProvidesTransferenceRequestHandlerFactory ColorUtilsCompanion(Provider<Retrofit> provider, Provider<UserSessionManager> provider2) {
        int i = 2 % 2;
        TransferenceModuleBuilder_ProvidesTransferenceRequestHandlerFactory transferenceModuleBuilder_ProvidesTransferenceRequestHandlerFactory = new TransferenceModuleBuilder_ProvidesTransferenceRequestHandlerFactory(provider, provider2);
        int i2 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return transferenceModuleBuilder_ProvidesTransferenceRequestHandlerFactory;
    }

    private static ITransferenceRequestHandler FlutterError(Retrofit retrofit, UserSessionManager userSessionManager) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITransferenceRequestHandler iTransferenceRequestHandler = (ITransferenceRequestHandler) Preconditions.IsEnabledMessage(TransferenceModuleBuilder.IsEnabledMessageCompanion(retrofit, userSessionManager), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 75 / 0;
        }
        return iTransferenceRequestHandler;
    }
}
