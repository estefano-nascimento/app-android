package br.com.xpinc.stock.services.serviceswidget.domain;

import br.com.xpinc.stock.services.serviceswidget.data.ServicesWidgetRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class ServicesWidgetInteractorImpl_Factory implements Factory<ServicesWidgetInteractorImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<ServicesWidgetRepository> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetInteractorImpl servicesWidgetInteractorImplFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return servicesWidgetInteractorImplFlutterError;
    }

    private ServicesWidgetInteractorImpl_Factory(Provider<ServicesWidgetRepository> provider) {
        this.FlutterError = provider;
    }

    private ServicesWidgetInteractorImpl FlutterError() {
        int i = 2 % 2;
        ServicesWidgetInteractorImpl servicesWidgetInteractorImpl = new ServicesWidgetInteractorImpl(this.FlutterError.get());
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return servicesWidgetInteractorImpl;
    }

    public static ServicesWidgetInteractorImpl_Factory ColorUtils(Provider<ServicesWidgetRepository> provider) {
        int i = 2 % 2;
        ServicesWidgetInteractorImpl_Factory servicesWidgetInteractorImpl_Factory = new ServicesWidgetInteractorImpl_Factory(provider);
        int i2 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return servicesWidgetInteractorImpl_Factory;
        }
        throw null;
    }
}
