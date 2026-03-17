package br.com.xpinc.stock.services.list.domain;

import br.com.xpinc.stock.services.list.data.NewServiceTabRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class NewServicesTabInteractorImpl_Factory implements Factory<NewServicesTabInteractorImpl> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<NewServiceTabRepository> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabInteractorImpl newServicesTabInteractorImplColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return newServicesTabInteractorImplColorUtils;
    }

    private NewServicesTabInteractorImpl_Factory(Provider<NewServiceTabRepository> provider) {
        this.FlutterError = provider;
    }

    private NewServicesTabInteractorImpl ColorUtils() {
        int i = 2 % 2;
        NewServicesTabInteractorImpl newServicesTabInteractorImpl = new NewServicesTabInteractorImpl(this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return newServicesTabInteractorImpl;
        }
        throw null;
    }

    public static NewServicesTabInteractorImpl_Factory IsEnabledMessageCompanion(Provider<NewServiceTabRepository> provider) {
        int i = 2 % 2;
        NewServicesTabInteractorImpl_Factory newServicesTabInteractorImpl_Factory = new NewServicesTabInteractorImpl_Factory(provider);
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return newServicesTabInteractorImpl_Factory;
    }
}
