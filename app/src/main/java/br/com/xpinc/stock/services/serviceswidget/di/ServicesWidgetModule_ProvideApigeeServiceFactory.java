package br.com.xpinc.stock.services.serviceswidget.di;

import br.com.xpinc.stock.services.serviceswidget.data.ServicesWidgetService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class ServicesWidgetModule_ProvideApigeeServiceFactory implements Factory<ServicesWidgetService> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetService servicesWidgetServiceIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 36 / 0;
        }
        return servicesWidgetServiceIsEnabledMessage;
    }

    private ServicesWidgetModule_ProvideApigeeServiceFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessage = provider;
    }

    private ServicesWidgetService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(this.IsEnabledMessage.get());
            throw null;
        }
        ServicesWidgetService servicesWidgetServiceColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessage.get());
        int i3 = IsEnabledMessageCompanion + 87;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return servicesWidgetServiceColorUtilsCompanion;
        }
        throw null;
    }

    public static ServicesWidgetModule_ProvideApigeeServiceFactory IsEnabledMessage(Provider<Retrofit> provider) {
        int i = 2 % 2;
        ServicesWidgetModule_ProvideApigeeServiceFactory servicesWidgetModule_ProvideApigeeServiceFactory = new ServicesWidgetModule_ProvideApigeeServiceFactory(provider);
        int i2 = FlutterError + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return servicesWidgetModule_ProvideApigeeServiceFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ServicesWidgetService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetService servicesWidgetService = (ServicesWidgetService) Preconditions.IsEnabledMessage(ServicesWidgetModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 71 / 0;
        }
        return servicesWidgetService;
    }
}
