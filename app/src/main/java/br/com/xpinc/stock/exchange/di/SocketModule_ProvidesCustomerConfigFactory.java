package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.mobile.commons.environment.Environments;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import rico.com.br.library.bull.socketsdk.data.model.CustomerConfig;

/* JADX INFO: loaded from: classes.dex */
public final class SocketModule_ProvidesCustomerConfigFactory implements Factory<CustomerConfig> {
    private static int ColorUtils = 0;
    private static int Messages_gKt = 1;
    private final SocketModule ColorUtilsCompanion;
    private final Provider<Environments> FlutterError;
    private final Provider<Integer> IsEnabledMessage;
    private final Provider<String> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CustomerConfig customerConfigIsEnabledMessage = IsEnabledMessage();
        int i4 = Messages_gKt + 77;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 85 / 0;
        }
        return customerConfigIsEnabledMessage;
    }

    private SocketModule_ProvidesCustomerConfigFactory(SocketModule socketModule, Provider<Integer> provider, Provider<String> provider2, Provider<Environments> provider3) {
        this.ColorUtilsCompanion = socketModule;
        this.IsEnabledMessage = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.FlutterError = provider3;
    }

    private CustomerConfig IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        CustomerConfig customerConfigFlutterError = FlutterError(this.ColorUtilsCompanion, this.IsEnabledMessage.get().intValue(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i4 = Messages_gKt + 3;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return customerConfigFlutterError;
    }

    public static SocketModule_ProvidesCustomerConfigFactory IsEnabledMessage(SocketModule socketModule, Provider<Integer> provider, Provider<String> provider2, Provider<Environments> provider3) {
        int i = 2 % 2;
        SocketModule_ProvidesCustomerConfigFactory socketModule_ProvidesCustomerConfigFactory = new SocketModule_ProvidesCustomerConfigFactory(socketModule, provider, provider2, provider3);
        int i2 = Messages_gKt + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 28 / 0;
        }
        return socketModule_ProvidesCustomerConfigFactory;
    }

    private static CustomerConfig FlutterError(SocketModule socketModule, int i, String str, Environments environments) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        CustomerConfig customerConfig = (CustomerConfig) Preconditions.IsEnabledMessage(socketModule.ColorUtils(i, str, environments), "Cannot return null from a non-@Nullable @Provides method");
        int i5 = ColorUtils + 81;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 37 / 0;
        }
        return customerConfig;
    }
}
