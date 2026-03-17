package br.com.xpinc.finance.pix.di;

import br.com.xpinc.pix.pix_service.api.ICoroutineNetworkHelper;
import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class PixModuleBuilder_ProvidesPixRequestHandlerFactory implements Factory<IPixRequestHandler> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<ICoroutineNetworkHelper> ColorUtils;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PixModuleBuilder_ProvidesPixRequestHandlerFactory(Provider<ICoroutineNetworkHelper> provider, Provider<Retrofit> provider2) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private IPixRequestHandler FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IPixRequestHandler iPixRequestHandlerIsEnabledMessage = IsEnabledMessage(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i4 = FlutterError + 121;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iPixRequestHandlerIsEnabledMessage;
    }

    public static PixModuleBuilder_ProvidesPixRequestHandlerFactory FlutterError(Provider<ICoroutineNetworkHelper> provider, Provider<Retrofit> provider2) {
        int i = 2 % 2;
        PixModuleBuilder_ProvidesPixRequestHandlerFactory pixModuleBuilder_ProvidesPixRequestHandlerFactory = new PixModuleBuilder_ProvidesPixRequestHandlerFactory(provider, provider2);
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return pixModuleBuilder_ProvidesPixRequestHandlerFactory;
        }
        throw null;
    }

    private static IPixRequestHandler IsEnabledMessage(ICoroutineNetworkHelper iCoroutineNetworkHelper, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IPixRequestHandler iPixRequestHandler = (IPixRequestHandler) Preconditions.IsEnabledMessage(PixModuleBuilder.ColorUtilsCompanion(iCoroutineNetworkHelper, retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iPixRequestHandler;
    }
}
