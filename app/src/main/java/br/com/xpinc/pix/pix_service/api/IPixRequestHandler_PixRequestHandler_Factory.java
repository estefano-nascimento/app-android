package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes8.dex */
public final class IPixRequestHandler_PixRequestHandler_Factory implements Factory<IPixRequestHandler.PixRequestHandler> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<PixService> ColorUtils;
    private final Provider<ICoroutineNetworkHelper> ColorUtilsCompanion;
    private final Provider<CoroutineDispatcher> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private IPixRequestHandler.PixRequestHandler ColorUtilsCompanion() {
        int i = 2 % 2;
        IPixRequestHandler.PixRequestHandler pixRequestHandler = new IPixRequestHandler.PixRequestHandler(this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixRequestHandler;
    }
}
