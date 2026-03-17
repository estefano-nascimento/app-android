package br.com.xpinc.finance.pix.di;

import br.com.xpinc.finance.pix.di.PixModuleBuilder;
import br.com.xpinc.pix.pix_service.api.ICoroutineNetworkHelper;
import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class PixModuleBuilder_Companion_ProvidesPixApiGeeRequestHandlerFactory implements Factory<IPixApiGeeRequestHandler> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> ColorUtils;
    private final PixModuleBuilder.Companion ColorUtilsCompanion;
    private final Provider<ICoroutineNetworkHelper> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IPixApiGeeRequestHandler iPixApiGeeRequestHandlerIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 61;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iPixApiGeeRequestHandlerIsEnabledMessage;
    }

    private IPixApiGeeRequestHandler IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        IPixApiGeeRequestHandler iPixApiGeeRequestHandlerColorUtils = ColorUtils(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i3 = FlutterError + 125;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iPixApiGeeRequestHandlerColorUtils;
    }

    private static IPixApiGeeRequestHandler ColorUtils(PixModuleBuilder.Companion companion, ICoroutineNetworkHelper iCoroutineNetworkHelper, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IPixApiGeeRequestHandler iPixApiGeeRequestHandler = (IPixApiGeeRequestHandler) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(iCoroutineNetworkHelper, retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 11;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iPixApiGeeRequestHandler;
    }
}
