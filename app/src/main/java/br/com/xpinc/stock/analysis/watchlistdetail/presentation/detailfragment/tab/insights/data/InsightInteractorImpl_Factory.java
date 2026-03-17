package br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.data;

import br.com.xpinc.stock.analysis.insight.data.InsightsRepository;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent;
import dagger.internal.Factory;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Locale;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InsightInteractorImpl_Factory implements Factory<InsightInteractorImpl> {
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<BehaviorSubject<InsightContent>> ColorUtils;
    private final Provider<Boolean> ColorUtilsCompanion;
    private final Provider<InsightsRepository> IsEnabledMessage;
    private final Provider<Locale> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private InsightInteractorImpl_Factory(Provider<InsightsRepository> provider, Provider<Locale> provider2, Provider<BehaviorSubject<InsightContent>> provider3, Provider<Boolean> provider4) {
        this.IsEnabledMessage = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.ColorUtils = provider3;
        this.ColorUtilsCompanion = provider4;
    }

    private InsightInteractorImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        InsightInteractorImpl insightInteractorImpl = new InsightInteractorImpl(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get().booleanValue());
        int i2 = ToggleMessageCompanion + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return insightInteractorImpl;
        }
        throw null;
    }

    public static InsightInteractorImpl_Factory IsEnabledMessageCompanion(Provider<InsightsRepository> provider, Provider<Locale> provider2, Provider<BehaviorSubject<InsightContent>> provider3, Provider<Boolean> provider4) {
        int i = 2 % 2;
        InsightInteractorImpl_Factory insightInteractorImpl_Factory = new InsightInteractorImpl_Factory(provider, provider2, provider3, provider4);
        int i2 = FlutterError + 67;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return insightInteractorImpl_Factory;
        }
        throw null;
    }
}
