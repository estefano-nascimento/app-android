package br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.data.InsightInteractor;
import br.com.xpinc.stock.dynamic.presentation.adapter.Dynamic;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InsightsViewModel_Factory implements Factory<InsightsViewModel> {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private final Provider<Dynamic> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<Boolean> FlutterError;
    private final Provider<InsightInteractor> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;
    private final Provider<Resources> Messages_gKt;
    private final Provider<IReporter> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private InsightsViewModel_Factory(Provider<InsightInteractor> provider, Provider<Dynamic> provider2, Provider<IReporter> provider3, Provider<Resources> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6, Provider<Boolean> provider7) {
        this.IsEnabledMessage = provider;
        this.ColorUtils = provider2;
        this.WakelockPlusApiCompanion = provider3;
        this.Messages_gKt = provider4;
        this.ColorUtilsCompanion = provider5;
        this.IsEnabledMessageCompanion = provider6;
        this.FlutterError = provider7;
    }

    private InsightsViewModel ColorUtils() {
        int i = 2 % 2;
        InsightsViewModel insightsViewModel = new InsightsViewModel(this.IsEnabledMessage.get(), this.ColorUtils.get(), this.WakelockPlusApiCompanion.get(), this.Messages_gKt.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get().booleanValue());
        int i2 = ToggleMessageCompanion + 91;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return insightsViewModel;
        }
        throw null;
    }

    public static InsightsViewModel_Factory IsEnabledMessage(Provider<InsightInteractor> provider, Provider<Dynamic> provider2, Provider<IReporter> provider3, Provider<Resources> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6, Provider<Boolean> provider7) {
        int i = 2 % 2;
        InsightsViewModel_Factory insightsViewModel_Factory = new InsightsViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = ToggleMessage + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return insightsViewModel_Factory;
    }
}
