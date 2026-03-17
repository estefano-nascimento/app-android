package br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.di;

import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.di.InsightsFragmentModule;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsFragment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class InsightsFragmentModule_Companion_ProvideIsNewsFactory implements Factory<Boolean> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<InsightsFragment> ColorUtilsCompanion;
    private final InsightsFragmentModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        Boolean boolColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            boolColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 91 / 0;
        } else {
            boolColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = IsEnabledMessage + 81;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return boolColorUtilsCompanion;
    }

    private Boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolValueOf = Boolean.valueOf(FlutterError(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get()));
        int i4 = IsEnabledMessage + 53;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
        return boolValueOf;
    }

    private static boolean FlutterError(InsightsFragmentModule.Companion companion, InsightsFragment insightsFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return companion.IsEnabledMessage(insightsFragment);
        }
        companion.IsEnabledMessage(insightsFragment);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
