package br.com.xpinc.stock.home.footerlinks.di;

import br.com.xpinc.stock.home.footerlinks.data.FooterLinksService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class FooterLinksModule_ProvideServiceFactory implements Factory<FooterLinksService> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FooterLinksService footerLinksServiceFlutterError = FlutterError();
        int i4 = ColorUtils + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 98 / 0;
        }
        return footerLinksServiceFlutterError;
    }

    private FooterLinksModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.FlutterError = provider;
    }

    private FooterLinksService FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FooterLinksService footerLinksServiceIsEnabledMessage = IsEnabledMessage(this.FlutterError.get());
        int i4 = ColorUtils + 23;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 53 / 0;
        }
        return footerLinksServiceIsEnabledMessage;
    }

    public static FooterLinksModule_ProvideServiceFactory FlutterError(Provider<Retrofit> provider) {
        int i = 2 % 2;
        FooterLinksModule_ProvideServiceFactory footerLinksModule_ProvideServiceFactory = new FooterLinksModule_ProvideServiceFactory(provider);
        int i2 = ColorUtils + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return footerLinksModule_ProvideServiceFactory;
        }
        throw null;
    }

    private static FooterLinksService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FooterLinksService footerLinksService = (FooterLinksService) Preconditions.IsEnabledMessage(FooterLinksModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 19;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return footerLinksService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
