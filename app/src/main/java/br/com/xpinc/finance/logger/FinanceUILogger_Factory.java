package br.com.xpinc.finance.logger;

import br.com.xpinc.finance.financecomponents.patterns.facade.ISchedulersFacade;
import br.com.xpinc.finance.logger.model.IBuildModelProvider;
import br.com.xpinc.finance.logger.model.ITimestampProvider;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.firestore.IFirestore;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class FinanceUILogger_Factory implements Factory<FinanceUILogger> {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<IFirestore> ColorUtils;
    private final Provider<IBuildModelProvider> ColorUtilsCompanion;
    private final Provider<IAnalytics> FlutterError;
    private final Provider<ISchedulersFacade> IsEnabledMessage;
    private final Provider<CustomerCache> IsEnabledMessageCompanion;
    private final Provider<ITimestampProvider> Messages_gKt;
    private final Provider<String> WakelockPlusApi;
    private final Provider<SelectedEnvironment> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 53;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        FinanceUILogger financeUILoggerIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ToggleMessageCompanion + 73;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return financeUILoggerIsEnabledMessageCompanion;
        }
        throw null;
    }

    private FinanceUILogger_Factory(Provider<IAnalytics> provider, Provider<IFirestore> provider2, Provider<ISchedulersFacade> provider3, Provider<CustomerCache> provider4, Provider<SelectedEnvironment> provider5, Provider<IBuildModelProvider> provider6, Provider<ITimestampProvider> provider7, Provider<String> provider8) {
        this.FlutterError = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessage = provider3;
        this.IsEnabledMessageCompanion = provider4;
        this.WakelockPlusApiCompanion = provider5;
        this.ColorUtilsCompanion = provider6;
        this.Messages_gKt = provider7;
        this.WakelockPlusApi = provider8;
    }

    private FinanceUILogger IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FinanceUILogger financeUILogger = new FinanceUILogger(this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.WakelockPlusApiCompanion.get(), this.ColorUtilsCompanion.get(), this.Messages_gKt.get(), this.WakelockPlusApi.get());
        int i2 = ToggleMessageCompanion + 113;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return financeUILogger;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static FinanceUILogger_Factory FlutterError(Provider<IAnalytics> provider, Provider<IFirestore> provider2, Provider<ISchedulersFacade> provider3, Provider<CustomerCache> provider4, Provider<SelectedEnvironment> provider5, Provider<IBuildModelProvider> provider6, Provider<ITimestampProvider> provider7, Provider<String> provider8) {
        int i = 2 % 2;
        FinanceUILogger_Factory financeUILogger_Factory = new FinanceUILogger_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
        int i2 = ToggleMessage + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return financeUILogger_Factory;
    }
}
