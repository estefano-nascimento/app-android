package br.com.xpinc.stock.services.serviceswidget.data;

import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class ServicesWidgetRepositoryImpl_Factory implements Factory<ServicesWidgetRepositoryImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ServicesWidgetService> ColorUtilsCompanion;
    private final Provider<RemoteConfigRepository> FlutterError;
    private final Provider<ServicesWidgetService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private ServicesWidgetRepositoryImpl_Factory(Provider<ServicesWidgetService> provider, Provider<ServicesWidgetService> provider2, Provider<RemoteConfigRepository> provider3) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.FlutterError = provider3;
    }

    private ServicesWidgetRepositoryImpl FlutterError() {
        int i = 2 % 2;
        ServicesWidgetRepositoryImpl servicesWidgetRepositoryImpl = new ServicesWidgetRepositoryImpl(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return servicesWidgetRepositoryImpl;
    }

    public static ServicesWidgetRepositoryImpl_Factory IsEnabledMessageCompanion(Provider<ServicesWidgetService> provider, Provider<ServicesWidgetService> provider2, Provider<RemoteConfigRepository> provider3) {
        int i = 2 % 2;
        ServicesWidgetRepositoryImpl_Factory servicesWidgetRepositoryImpl_Factory = new ServicesWidgetRepositoryImpl_Factory(provider, provider2, provider3);
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return servicesWidgetRepositoryImpl_Factory;
    }
}
