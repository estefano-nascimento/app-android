package br.com.xpinc.financecomponenents.comingsoon;

import br.com.xpinc.financecomponenents.comingsoon.analytics.IComingSoonAnalytics;
import br.com.xpinc.financecomponenents.comingsoon.model.ComingSoon;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ComingSoonViewModel_Factory implements Factory<ComingSoonViewModel> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ComingSoon> ColorUtils;
    private final Provider<IComingSoonAnalytics> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private ComingSoonViewModel_Factory(Provider<IComingSoonAnalytics> provider, Provider<ComingSoon> provider2) {
        this.ColorUtilsCompanion = provider;
        this.ColorUtils = provider2;
    }

    private ComingSoonViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ComingSoonViewModel comingSoonViewModel = new ComingSoonViewModel(this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return comingSoonViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static ComingSoonViewModel_Factory FlutterError(Provider<IComingSoonAnalytics> provider, Provider<ComingSoon> provider2) {
        int i = 2 % 2;
        ComingSoonViewModel_Factory comingSoonViewModel_Factory = new ComingSoonViewModel_Factory(provider, provider2);
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return comingSoonViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
