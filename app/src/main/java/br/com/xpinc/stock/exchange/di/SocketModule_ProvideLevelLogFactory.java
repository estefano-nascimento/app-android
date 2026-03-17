package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class SocketModule_ProvideLevelLogFactory implements Factory<Integer> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<SelectedEnvironment> FlutterError;
    private final SocketModule IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Integer numIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 71;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return numIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SocketModule_ProvideLevelLogFactory(SocketModule socketModule, Provider<SelectedEnvironment> provider) {
        this.IsEnabledMessage = socketModule;
        this.FlutterError = provider;
    }

    private Integer IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Integer numValueOf = Integer.valueOf(IsEnabledMessageCompanion(this.IsEnabledMessage, this.FlutterError.get()));
        int i4 = ColorUtilsCompanion + 107;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return numValueOf;
    }

    public static SocketModule_ProvideLevelLogFactory IsEnabledMessage(SocketModule socketModule, Provider<SelectedEnvironment> provider) {
        int i = 2 % 2;
        SocketModule_ProvideLevelLogFactory socketModule_ProvideLevelLogFactory = new SocketModule_ProvideLevelLogFactory(socketModule, provider);
        int i2 = ColorUtilsCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return socketModule_ProvideLevelLogFactory;
    }

    private static int IsEnabledMessageCompanion(SocketModule socketModule, SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = socketModule.ColorUtilsCompanion(selectedEnvironment);
        if (i3 != 0) {
            int i4 = 36 / 0;
        }
        return iColorUtilsCompanion;
    }
}
