package br.com.xpinc.stock.services.list.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class NewServiceTabRepositoryImpl_Factory implements Factory<NewServiceTabRepositoryImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<NewServicesTabService> serviceNewProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        NewServiceTabRepositoryImpl newServiceTabRepositoryImpl;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            newServiceTabRepositoryImpl = get();
            int i3 = 22 / 0;
        } else {
            newServiceTabRepositoryImpl = get();
        }
        int i4 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return newServiceTabRepositoryImpl;
        }
        throw null;
    }

    public NewServiceTabRepositoryImpl_Factory(Provider<NewServicesTabService> provider) {
        this.serviceNewProvider = provider;
    }

    @Override // javax.inject.Provider
    public final NewServiceTabRepositoryImpl get() {
        int i = 2 % 2;
        NewServiceTabRepositoryImpl newServiceTabRepositoryImpl = new NewServiceTabRepositoryImpl(this.serviceNewProvider.get());
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return newServiceTabRepositoryImpl;
    }

    public static NewServiceTabRepositoryImpl_Factory create(Provider<NewServicesTabService> provider) {
        int i = 2 % 2;
        NewServiceTabRepositoryImpl_Factory newServiceTabRepositoryImpl_Factory = new NewServiceTabRepositoryImpl_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return newServiceTabRepositoryImpl_Factory;
    }

    public static NewServiceTabRepositoryImpl newInstance(NewServicesTabService newServicesTabService) {
        int i = 2 % 2;
        NewServiceTabRepositoryImpl newServiceTabRepositoryImpl = new NewServiceTabRepositoryImpl(newServicesTabService);
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return newServiceTabRepositoryImpl;
    }
}
