package br.com.xpinc.mobile.commons.session.portfolio.firestore;

import br.com.xpinc.mobile.commons.firestore.IFirestore;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallback;
import br.com.xpinc.mobile.commons.session.portfolio.provider.data.repository.PortfolioRepository;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PortfolioFirebaseWorkerImpl_Factory implements Factory<PortfolioFirebaseWorkerImpl> {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<PortfolioRepository> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<IReporter> FlutterError;
    private final Provider<IFirestore> IsEnabledMessage;
    private final Provider<CustomerCache> IsEnabledMessageCompanion;
    private final Provider<UserPortfolioFallback> ToggleMessageCompanion;
    private final Provider<Scheduler> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PortfolioFirebaseWorkerImpl portfolioFirebaseWorkerImplIsEnabledMessage = IsEnabledMessage();
        int i3 = WakelockPlusApiCompanion + 21;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 89 / 0;
        }
        return portfolioFirebaseWorkerImplIsEnabledMessage;
    }

    private PortfolioFirebaseWorkerImpl IsEnabledMessage() {
        int i = 2 % 2;
        PortfolioFirebaseWorkerImpl portfolioFirebaseWorkerImpl = new PortfolioFirebaseWorkerImpl(this.ColorUtils.get(), this.IsEnabledMessage.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.ToggleMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.WakelockPlusApi.get());
        int i2 = WakelockPlusApiCompanion + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return portfolioFirebaseWorkerImpl;
    }
}
