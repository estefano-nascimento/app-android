package br.com.xpinc.stock.exchange.data.signalr;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.stock.exchange.data.service.AuthSignalRService;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class SignalRConnectManagerImpl_Factory implements Factory<SignalRConnectManagerImpl> {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<SelectedEnvironment> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<IReporter> FlutterError;
    private final Provider<BearerProviderSession> IsEnabledMessage;
    private final Provider<AuthSignalRService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private SignalRConnectManagerImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        SignalRConnectManagerImpl signalRConnectManagerImpl = new SignalRConnectManagerImpl(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = ToggleMessageCompanion + 5;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return signalRConnectManagerImpl;
    }
}
