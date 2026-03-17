package br.com.xpinc.finance.financecomponents.patterns.strategy;

import android.content.res.Resources;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class RunningAppStrategy_Factory implements Factory<RunningAppStrategy> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Resources> FlutterError;
    private final Provider<XpIncBrandsRepository> IsEnabledMessage;
    private final Provider<SelectedFlavor> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RunningAppStrategy runningAppStrategyIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 87;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return runningAppStrategyIsEnabledMessageCompanion;
    }

    private RunningAppStrategy_Factory(Provider<XpIncBrandsRepository> provider, Provider<SelectedFlavor> provider2, Provider<Resources> provider3) {
        this.IsEnabledMessage = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.FlutterError = provider3;
    }

    private RunningAppStrategy IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RunningAppStrategy runningAppStrategy = new RunningAppStrategy(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 2 / 0;
        }
        return runningAppStrategy;
    }

    public static RunningAppStrategy_Factory IsEnabledMessage(Provider<XpIncBrandsRepository> provider, Provider<SelectedFlavor> provider2, Provider<Resources> provider3) {
        int i = 2 % 2;
        RunningAppStrategy_Factory runningAppStrategy_Factory = new RunningAppStrategy_Factory(provider, provider2, provider3);
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return runningAppStrategy_Factory;
        }
        throw null;
    }
}
