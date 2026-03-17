package br.com.xpinc.stock.services.serviceswidget.di;

import br.com.xpinc.stock.services.serviceswidget.data.ServicesWidgetService;
import br.com.xpinc.stock.services.serviceswidget.di.ServicesWidgetModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class ServicesWidgetModule_Companion_ProvideApigeeServiceFactory implements Factory<ServicesWidgetService> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final ServicesWidgetModule.Companion ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetService servicesWidgetServiceIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return servicesWidgetServiceIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ServicesWidgetService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetService servicesWidgetServiceIsEnabledMessage = IsEnabledMessage(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get());
        int i4 = FlutterError + 99;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return servicesWidgetServiceIsEnabledMessage;
    }

    private static ServicesWidgetService IsEnabledMessage(ServicesWidgetModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetService servicesWidgetService = (ServicesWidgetService) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        int i4 = FlutterError + 29;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return servicesWidgetService;
    }
}
