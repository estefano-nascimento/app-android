package br.com.xpinc.financecomponenents.comingsoon.di;

import br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity;
import br.com.xpinc.financecomponenents.comingsoon.model.ComingSoon;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ComingSoonModule_ProvideComingSoonFactory implements Factory<ComingSoon> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ComingSoonActivity> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ComingSoon comingSoonColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return comingSoonColorUtilsCompanion;
    }

    private ComingSoonModule_ProvideComingSoonFactory(Provider<ComingSoonActivity> provider) {
        this.FlutterError = provider;
    }

    private ComingSoon ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(this.FlutterError.get());
        }
        ColorUtils(this.FlutterError.get());
        throw null;
    }

    public static ComingSoonModule_ProvideComingSoonFactory ColorUtils(Provider<ComingSoonActivity> provider) {
        int i = 2 % 2;
        ComingSoonModule_ProvideComingSoonFactory comingSoonModule_ProvideComingSoonFactory = new ComingSoonModule_ProvideComingSoonFactory(provider);
        int i2 = ColorUtils + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return comingSoonModule_ProvideComingSoonFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ComingSoon ColorUtils(ComingSoonActivity comingSoonActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ComingSoon comingSoon = (ComingSoon) Preconditions.IsEnabledMessage(ComingSoonModule.FlutterError(comingSoonActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 109;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return comingSoon;
    }
}
