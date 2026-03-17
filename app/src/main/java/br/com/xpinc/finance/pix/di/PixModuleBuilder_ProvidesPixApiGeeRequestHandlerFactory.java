package br.com.xpinc.finance.pix.di;

import br.com.xpinc.pix.pix_service.api.ICoroutineNetworkHelper;
import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class PixModuleBuilder_ProvidesPixApiGeeRequestHandlerFactory implements Factory<IPixApiGeeRequestHandler> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<ICoroutineNetworkHelper> ColorUtils;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IPixApiGeeRequestHandler iPixApiGeeRequestHandlerColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 29;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
        return iPixApiGeeRequestHandlerColorUtilsCompanion;
    }

    private IPixApiGeeRequestHandler ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IPixApiGeeRequestHandler iPixApiGeeRequestHandlerIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils.get(), this.ColorUtilsCompanion.get());
        int i4 = FlutterError + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 84 / 0;
        }
        return iPixApiGeeRequestHandlerIsEnabledMessageCompanion;
    }

    private static IPixApiGeeRequestHandler IsEnabledMessageCompanion(ICoroutineNetworkHelper iCoroutineNetworkHelper, Retrofit retrofit) {
        IPixApiGeeRequestHandler iPixApiGeeRequestHandler;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(PixModuleBuilder.IsEnabledMessageCompanion(iCoroutineNetworkHelper, retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            iPixApiGeeRequestHandler = (IPixApiGeeRequestHandler) objIsEnabledMessage;
            int i4 = 13 / 0;
        } else {
            iPixApiGeeRequestHandler = (IPixApiGeeRequestHandler) objIsEnabledMessage;
        }
        int i5 = IsEnabledMessageCompanion + 119;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 76 / 0;
        }
        return iPixApiGeeRequestHandler;
    }
}
