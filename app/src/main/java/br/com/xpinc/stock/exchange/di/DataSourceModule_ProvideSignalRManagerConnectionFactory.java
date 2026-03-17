package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.stock.exchange.data.service.AuthSignalRService;
import br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class DataSourceModule_ProvideSignalRManagerConnectionFactory implements Factory<SignalRConnectManager> {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;
    private final Provider<IReporter> ColorUtils;
    private final Provider<AuthSignalRService> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<SelectedEnvironment> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;
    private final Provider<BearerProviderSession> ToggleMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private DataSourceModule_ProvideSignalRManagerConnectionFactory(Provider<BearerProviderSession> provider, Provider<AuthSignalRService> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4, Provider<SelectedEnvironment> provider5, Provider<IReporter> provider6) {
        this.ToggleMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.FlutterError = provider4;
        this.IsEnabledMessage = provider5;
        this.ColorUtils = provider6;
    }

    private SignalRConnectManager IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 49;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SignalRConnectManager signalRConnectManagerColorUtils = ColorUtils(this.ToggleMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i4 = Messages_gKt + 29;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return signalRConnectManagerColorUtils;
        }
        throw null;
    }

    public static DataSourceModule_ProvideSignalRManagerConnectionFactory ColorUtils(Provider<BearerProviderSession> provider, Provider<AuthSignalRService> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4, Provider<SelectedEnvironment> provider5, Provider<IReporter> provider6) {
        int i = 2 % 2;
        DataSourceModule_ProvideSignalRManagerConnectionFactory dataSourceModule_ProvideSignalRManagerConnectionFactory = new DataSourceModule_ProvideSignalRManagerConnectionFactory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = WakelockPlusApi + 61;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return dataSourceModule_ProvideSignalRManagerConnectionFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static SignalRConnectManager ColorUtils(BearerProviderSession bearerProviderSession, AuthSignalRService authSignalRService, Scheduler scheduler, Scheduler scheduler2, SelectedEnvironment selectedEnvironment, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(DataSourceModule.IsEnabledMessage(bearerProviderSession, authSignalRService, scheduler, scheduler2, selectedEnvironment, iReporter), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SignalRConnectManager signalRConnectManager = (SignalRConnectManager) objIsEnabledMessage;
        int i4 = Messages_gKt + 85;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return signalRConnectManager;
    }
}
