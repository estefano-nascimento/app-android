package br.com.xpinc.preferencecenter.categories.presentation;

import br.com.xpinc.preferencecenter.categories.domain.PreferenceCenterCategoriesInteractor;
import br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceCenterCategoriesViewModel_Factory implements Factory<PreferenceCenterCategoriesViewModel> {
    private static int FlutterError = 0;
    private static int ToggleMessage = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<PreferenceCenterCategoriesInteractor> ColorUtilsCompanion;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<PreferenceCenterAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModelColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            preferenceCenterCategoriesViewModelColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 26 / 0;
        } else {
            preferenceCenterCategoriesViewModelColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = FlutterError + 57;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return preferenceCenterCategoriesViewModelColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PreferenceCenterCategoriesViewModel_Factory(Provider<PreferenceCenterCategoriesInteractor> provider, Provider<PreferenceCenterAnalytics> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.ColorUtils = provider3;
        this.IsEnabledMessage = provider4;
    }

    private PreferenceCenterCategoriesViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel = new PreferenceCenterCategoriesViewModel(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = FlutterError + 21;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return preferenceCenterCategoriesViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PreferenceCenterCategoriesViewModel_Factory IsEnabledMessage(Provider<PreferenceCenterCategoriesInteractor> provider, Provider<PreferenceCenterAnalytics> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4) {
        int i = 2 % 2;
        PreferenceCenterCategoriesViewModel_Factory preferenceCenterCategoriesViewModel_Factory = new PreferenceCenterCategoriesViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = ToggleMessage + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterCategoriesViewModel_Factory;
    }
}
