package br.com.xpinc.stock.exchange.di;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes.dex */
public final class SocketModule_ProvideRetryAttemptsFactory implements Factory<Integer> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final SocketModule IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SocketModule_ProvideRetryAttemptsFactory(SocketModule socketModule) {
        this.IsEnabledMessage = socketModule;
    }

    private Integer ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return Integer.valueOf(FlutterError(this.IsEnabledMessage));
        }
        int i3 = 50 / 0;
        return Integer.valueOf(FlutterError(this.IsEnabledMessage));
    }

    public static SocketModule_ProvideRetryAttemptsFactory ColorUtils(SocketModule socketModule) {
        int i = 2 % 2;
        SocketModule_ProvideRetryAttemptsFactory socketModule_ProvideRetryAttemptsFactory = new SocketModule_ProvideRetryAttemptsFactory(socketModule);
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return socketModule_ProvideRetryAttemptsFactory;
    }

    private static int FlutterError(SocketModule socketModule) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = socketModule.FlutterError();
        int i4 = FlutterError + 9;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return iFlutterError;
        }
        throw null;
    }
}
