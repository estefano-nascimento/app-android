package br.com.xp.carteira.splash.data;

import br.com.xp.carteira.splash.data.service.SplashService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SplashRepository_Factory implements Factory<SplashRepository> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<SplashService> serviceProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SplashRepository splashRepository = get();
        int i4 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return splashRepository;
        }
        throw null;
    }

    public SplashRepository_Factory(Provider<SplashService> provider) {
        this.serviceProvider = provider;
    }

    @Override // javax.inject.Provider
    public final SplashRepository get() {
        int i = 2 % 2;
        SplashRepository splashRepository = new SplashRepository(this.serviceProvider.get());
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return splashRepository;
        }
        throw null;
    }

    public static SplashRepository_Factory create(Provider<SplashService> provider) {
        int i = 2 % 2;
        SplashRepository_Factory splashRepository_Factory = new SplashRepository_Factory(provider);
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return splashRepository_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SplashRepository newInstance(SplashService splashService) {
        int i = 2 % 2;
        SplashRepository splashRepository = new SplashRepository(splashService);
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return splashRepository;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
