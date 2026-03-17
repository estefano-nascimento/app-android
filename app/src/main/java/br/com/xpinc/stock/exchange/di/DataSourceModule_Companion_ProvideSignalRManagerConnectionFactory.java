package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.stock.exchange.data.service.AuthSignalRService;
import br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManager;
import br.com.xpinc.stock.exchange.di.DataSourceModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class DataSourceModule_Companion_ProvideSignalRManagerConnectionFactory implements Factory<SignalRConnectManager> {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<AuthSignalRService> ColorUtilsCompanion;
    private final DataSourceModule.Companion FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<IReporter> IsEnabledMessageCompanion;
    private final Provider<SelectedEnvironment> Messages_gKt;
    private final Provider<BearerProviderSession> ToggleMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SignalRConnectManager signalRConnectManagerColorUtils = ColorUtils();
        int i4 = ToggleMessageCompanion + 67;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return signalRConnectManagerColorUtils;
    }

    private SignalRConnectManager ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SignalRConnectManager signalRConnectManagerIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError, this.ToggleMessage.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get(), this.Messages_gKt.get(), this.IsEnabledMessageCompanion.get());
        int i4 = WakelockPlusApi + 113;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return signalRConnectManagerIsEnabledMessageCompanion;
    }

    private static SignalRConnectManager IsEnabledMessageCompanion(DataSourceModule.Companion companion, BearerProviderSession bearerProviderSession, AuthSignalRService authSignalRService, Scheduler scheduler, Scheduler scheduler2, SelectedEnvironment selectedEnvironment, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SignalRConnectManager signalRConnectManager = (SignalRConnectManager) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(bearerProviderSession, authSignalRService, scheduler, scheduler2, selectedEnvironment, iReporter), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 69;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 53 / 0;
        }
        return signalRConnectManager;
    }
}
