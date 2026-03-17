package br.com.xpinc.stock.services.list.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class NewServicesTabLandingPageRepositoryImpl_Factory implements Factory<NewServicesTabLandingPageRepositoryImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<NewServicesTabService> serviceProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabLandingPageRepositoryImpl newServicesTabLandingPageRepositoryImpl = get();
        int i4 = ColorUtils + 51;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 25 / 0;
        }
        return newServicesTabLandingPageRepositoryImpl;
    }

    public NewServicesTabLandingPageRepositoryImpl_Factory(Provider<NewServicesTabService> provider) {
        this.serviceProvider = provider;
    }

    @Override // javax.inject.Provider
    public final NewServicesTabLandingPageRepositoryImpl get() {
        int i = 2 % 2;
        NewServicesTabLandingPageRepositoryImpl newServicesTabLandingPageRepositoryImpl = new NewServicesTabLandingPageRepositoryImpl(this.serviceProvider.get());
        int i2 = IsEnabledMessage + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return newServicesTabLandingPageRepositoryImpl;
        }
        throw null;
    }

    public static NewServicesTabLandingPageRepositoryImpl_Factory create(Provider<NewServicesTabService> provider) {
        int i = 2 % 2;
        NewServicesTabLandingPageRepositoryImpl_Factory newServicesTabLandingPageRepositoryImpl_Factory = new NewServicesTabLandingPageRepositoryImpl_Factory(provider);
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return newServicesTabLandingPageRepositoryImpl_Factory;
    }

    public static NewServicesTabLandingPageRepositoryImpl newInstance(NewServicesTabService newServicesTabService) {
        int i = 2 % 2;
        NewServicesTabLandingPageRepositoryImpl newServicesTabLandingPageRepositoryImpl = new NewServicesTabLandingPageRepositoryImpl(newServicesTabService);
        int i2 = IsEnabledMessage + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 75 / 0;
        }
        return newServicesTabLandingPageRepositoryImpl;
    }
}
