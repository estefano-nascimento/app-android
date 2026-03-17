package br.com.xpinc.stock.services.serviceswidget.presentation.viewmodel;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.services.serviceswidget.domain.ServicesWidgetAnalytics;
import br.com.xpinc.stock.services.serviceswidget.domain.ServicesWidgetInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class ServicesWidgetViewModel_Factory implements Factory<ServicesWidgetViewModel> {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<ServicesWidgetInteractor> ColorUtilsCompanion;
    private final Provider<ServicesWidgetAnalytics> FlutterError;
    private final Provider<CrashReporter> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetViewModel servicesWidgetViewModelFlutterError = FlutterError();
        int i4 = ToggleMessageCompanion + 81;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return servicesWidgetViewModelFlutterError;
    }

    private ServicesWidgetViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<ServicesWidgetInteractor> provider3, Provider<CrashReporter> provider4, Provider<ServicesWidgetAnalytics> provider5) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.ColorUtilsCompanion = provider3;
        this.IsEnabledMessage = provider4;
        this.FlutterError = provider5;
    }

    private ServicesWidgetViewModel FlutterError() {
        int i = 2 % 2;
        ServicesWidgetViewModel servicesWidgetViewModel = new ServicesWidgetViewModel(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.FlutterError.get());
        int i2 = ToggleMessage + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return servicesWidgetViewModel;
    }

    public static ServicesWidgetViewModel_Factory IsEnabledMessageCompanion(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<ServicesWidgetInteractor> provider3, Provider<CrashReporter> provider4, Provider<ServicesWidgetAnalytics> provider5) {
        int i = 2 % 2;
        ServicesWidgetViewModel_Factory servicesWidgetViewModel_Factory = new ServicesWidgetViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = ToggleMessageCompanion + 69;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return servicesWidgetViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
