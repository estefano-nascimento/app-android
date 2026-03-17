package br.com.xpinc.preferencecenter.information.presentation;

import br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics;
import br.com.xpinc.preferencecenter.information.domain.PreferenceCenterInformationInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceCenterInformationViewModel_Factory implements Factory<PreferenceCenterInformationViewModel> {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<PreferenceCenterAnalytics> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<PreferenceCenterInformationInteractor> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        PreferenceCenterInformationViewModel preferenceCenterInformationViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = IsEnabledMessage + 43;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 7 / 0;
        }
        return preferenceCenterInformationViewModelIsEnabledMessageCompanion;
    }

    private PreferenceCenterInformationViewModel_Factory(Provider<PreferenceCenterInformationInteractor> provider, Provider<PreferenceCenterAnalytics> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
        this.FlutterError = provider3;
        this.ColorUtilsCompanion = provider4;
    }

    private PreferenceCenterInformationViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PreferenceCenterInformationViewModel preferenceCenterInformationViewModel = new PreferenceCenterInformationViewModel(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = ToggleMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 47 / 0;
        }
        return preferenceCenterInformationViewModel;
    }

    public static PreferenceCenterInformationViewModel_Factory IsEnabledMessage(Provider<PreferenceCenterInformationInteractor> provider, Provider<PreferenceCenterAnalytics> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4) {
        int i = 2 % 2;
        PreferenceCenterInformationViewModel_Factory preferenceCenterInformationViewModel_Factory = new PreferenceCenterInformationViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = ToggleMessageCompanion + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 33 / 0;
        }
        return preferenceCenterInformationViewModel_Factory;
    }
}
