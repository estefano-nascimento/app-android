package br.com.xpinc.stock.home.quickaccess.di;

import br.com.xpinc.stock.home.quickaccess.data.QuickAccessService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class QuickAccessModule_ProvideServiceFactory implements Factory<QuickAccessService> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessService quickAccessServiceColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 39;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return quickAccessServiceColorUtils;
    }

    private QuickAccessModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private QuickAccessService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessService quickAccessServiceColorUtils = ColorUtils(this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtilsCompanion + 125;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return quickAccessServiceColorUtils;
        }
        throw null;
    }

    public static QuickAccessModule_ProvideServiceFactory ColorUtils(Provider<Retrofit> provider) {
        int i = 2 % 2;
        QuickAccessModule_ProvideServiceFactory quickAccessModule_ProvideServiceFactory = new QuickAccessModule_ProvideServiceFactory(provider);
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return quickAccessModule_ProvideServiceFactory;
    }

    private static QuickAccessService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessService quickAccessService = (QuickAccessService) Preconditions.IsEnabledMessage(QuickAccessModule.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 8 / 0;
        }
        return quickAccessService;
    }
}
