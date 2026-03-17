package br.com.xpinc.finance.pix.di;

import br.com.xpinc.finance.pix.di.PixModuleBuilder;
import br.com.xpinc.pix.pix_service.api.ICoroutineNetworkHelper;
import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class PixModuleBuilder_Companion_ProvidesPixRequestHandlerFactory implements Factory<IPixRequestHandler> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<ICoroutineNetworkHelper> ColorUtils;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final PixModuleBuilder.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            throw null;
        }
        IPixRequestHandler iPixRequestHandlerColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iPixRequestHandlerColorUtilsCompanion;
    }

    private IPixRequestHandler ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IPixRequestHandler iPixRequestHandlerIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError, this.ColorUtils.get(), this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iPixRequestHandlerIsEnabledMessageCompanion;
    }

    private static IPixRequestHandler IsEnabledMessageCompanion(PixModuleBuilder.Companion companion, ICoroutineNetworkHelper iCoroutineNetworkHelper, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtils(iCoroutineNetworkHelper, retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (IPixRequestHandler) objIsEnabledMessage;
        }
        throw null;
    }
}
