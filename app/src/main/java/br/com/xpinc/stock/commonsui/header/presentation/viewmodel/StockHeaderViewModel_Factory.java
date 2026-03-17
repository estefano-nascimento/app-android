package br.com.xpinc.stock.commonsui.header.presentation.viewmodel;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StockHeaderViewModel_Factory implements Factory<StockHeaderViewModel> {
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;
    private final Provider<BehaviorSubject<Quote>> ColorUtils;
    private final Provider<CrashReporter> ColorUtilsCompanion;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StockHeaderViewModel stockHeaderViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = Messages_gKt + 89;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return stockHeaderViewModelIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockHeaderViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<BehaviorSubject<Quote>> provider3, Provider<CrashReporter> provider4) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtils = provider3;
        this.ColorUtilsCompanion = provider4;
    }

    private StockHeaderViewModel IsEnabledMessage() {
        int i = 2 % 2;
        StockHeaderViewModel stockHeaderViewModel = new StockHeaderViewModel(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 125;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return stockHeaderViewModel;
    }

    public static StockHeaderViewModel_Factory ColorUtilsCompanion(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<BehaviorSubject<Quote>> provider3, Provider<CrashReporter> provider4) {
        int i = 2 % 2;
        StockHeaderViewModel_Factory stockHeaderViewModel_Factory = new StockHeaderViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = FlutterError + 95;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return stockHeaderViewModel_Factory;
        }
        throw null;
    }
}
