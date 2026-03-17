package br.com.xpinc.stock.services.serviceswidget.di;

import br.com.xpinc.stock.services.serviceswidget.data.ServicesWidgetService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class ServicesWidgetModule_ProvideServiceFactory implements Factory<ServicesWidgetService> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetService servicesWidgetServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 89;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return servicesWidgetServiceIsEnabledMessageCompanion;
    }

    private ServicesWidgetModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private ServicesWidgetService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetService servicesWidgetServiceColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtilsCompanion + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return servicesWidgetServiceColorUtilsCompanion;
    }

    public static ServicesWidgetModule_ProvideServiceFactory IsEnabledMessage(Provider<Retrofit> provider) {
        int i = 2 % 2;
        ServicesWidgetModule_ProvideServiceFactory servicesWidgetModule_ProvideServiceFactory = new ServicesWidgetModule_ProvideServiceFactory(provider);
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return servicesWidgetModule_ProvideServiceFactory;
        }
        throw null;
    }

    private static ServicesWidgetService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetService servicesWidgetService = (ServicesWidgetService) Preconditions.IsEnabledMessage(ServicesWidgetModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return servicesWidgetService;
    }
}
