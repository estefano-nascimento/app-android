package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes8.dex */
public final class IPixApiGeeRequestHandler_PixApiGeeRequestHandler_Factory implements Factory<IPixApiGeeRequestHandler.PixApiGeeRequestHandler> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<ICoroutineNetworkHelper> ColorUtils;
    private final Provider<CoroutineDispatcher> IsEnabledMessage;
    private final Provider<IPixApiGeeService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandlerIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            pixApiGeeRequestHandlerIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 69 / 0;
        } else {
            pixApiGeeRequestHandlerIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtilsCompanion + 93;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return pixApiGeeRequestHandlerIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private IPixApiGeeRequestHandler.PixApiGeeRequestHandler IsEnabledMessageCompanion() {
        int i = 2 % 2;
        IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler = new IPixApiGeeRequestHandler.PixApiGeeRequestHandler(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return pixApiGeeRequestHandler;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
