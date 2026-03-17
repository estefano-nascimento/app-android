package br.com.xpinc.stock.exchange.di;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes.dex */
public final class SocketModule_ProvideIdFactory implements Factory<Integer> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final SocketModule ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        Integer numColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            numColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 98 / 0;
        } else {
            numColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return numColorUtilsCompanion;
        }
        throw null;
    }

    private SocketModule_ProvideIdFactory(SocketModule socketModule) {
        this.ColorUtils = socketModule;
    }

    private Integer ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return Integer.valueOf(IsEnabledMessageCompanion(this.ColorUtils));
        }
        Integer.valueOf(IsEnabledMessageCompanion(this.ColorUtils));
        throw null;
    }

    public static SocketModule_ProvideIdFactory ColorUtils(SocketModule socketModule) {
        int i = 2 % 2;
        SocketModule_ProvideIdFactory socketModule_ProvideIdFactory = new SocketModule_ProvideIdFactory(socketModule);
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return socketModule_ProvideIdFactory;
        }
        throw null;
    }

    private static int IsEnabledMessageCompanion(SocketModule socketModule) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = socketModule.IsEnabledMessage();
        int i4 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iIsEnabledMessage;
    }
}
