package br.com.xpinc.stock.services.serviceswidget.di;

import br.com.xpinc.stock.services.serviceswidget.data.ServicesWidgetService;
import br.com.xpinc.stock.services.serviceswidget.di.ServicesWidgetModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class ServicesWidgetModule_Companion_ProvideServiceFactory implements Factory<ServicesWidgetService> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final ServicesWidgetModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetService servicesWidgetServiceFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return servicesWidgetServiceFlutterError;
    }

    private ServicesWidgetService FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetService servicesWidgetServiceIsEnabledMessage = IsEnabledMessage(this.FlutterError, this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return servicesWidgetServiceIsEnabledMessage;
        }
        throw null;
    }

    private static ServicesWidgetService IsEnabledMessage(ServicesWidgetModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetService servicesWidgetService = (ServicesWidgetService) Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return servicesWidgetService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
