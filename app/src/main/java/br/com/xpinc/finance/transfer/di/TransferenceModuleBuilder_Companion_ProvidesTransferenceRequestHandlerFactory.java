package br.com.xpinc.finance.transfer.di;

import br.com.xpinc.finance.transfer.di.TransferenceModuleBuilder;
import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class TransferenceModuleBuilder_Companion_ProvidesTransferenceRequestHandlerFactory implements Factory<ITransferenceRequestHandler> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<UserSessionManager> ColorUtils;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final TransferenceModuleBuilder.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ITransferenceRequestHandler ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITransferenceRequestHandler iTransferenceRequestHandlerIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError, this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i4 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iTransferenceRequestHandlerIsEnabledMessageCompanion;
    }

    private static ITransferenceRequestHandler IsEnabledMessageCompanion(TransferenceModuleBuilder.Companion companion, Retrofit retrofit, UserSessionManager userSessionManager) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ITransferenceRequestHandler iTransferenceRequestHandler = (ITransferenceRequestHandler) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(retrofit, userSessionManager), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iTransferenceRequestHandler;
        }
        obj.hashCode();
        throw null;
    }
}
