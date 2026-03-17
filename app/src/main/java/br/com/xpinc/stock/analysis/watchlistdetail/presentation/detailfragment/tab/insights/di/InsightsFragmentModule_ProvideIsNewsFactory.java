package br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.di;

import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsFragment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InsightsFragmentModule_ProvideIsNewsFactory implements Factory<Boolean> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<InsightsFragment> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private InsightsFragmentModule_ProvideIsNewsFactory(Provider<InsightsFragment> provider) {
        this.IsEnabledMessage = provider;
    }

    private Boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return Boolean.valueOf(ColorUtils(this.IsEnabledMessage.get()));
        }
        int i3 = 53 / 0;
        return Boolean.valueOf(ColorUtils(this.IsEnabledMessage.get()));
    }

    public static InsightsFragmentModule_ProvideIsNewsFactory IsEnabledMessageCompanion(Provider<InsightsFragment> provider) {
        int i = 2 % 2;
        InsightsFragmentModule_ProvideIsNewsFactory insightsFragmentModule_ProvideIsNewsFactory = new InsightsFragmentModule_ProvideIsNewsFactory(provider);
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 37 / 0;
        }
        return insightsFragmentModule_ProvideIsNewsFactory;
    }

    private static boolean ColorUtils(InsightsFragment insightsFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = InsightsFragmentModule.ColorUtilsCompanion(insightsFragment);
        int i4 = ColorUtilsCompanion + 73;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return zColorUtilsCompanion;
    }
}
