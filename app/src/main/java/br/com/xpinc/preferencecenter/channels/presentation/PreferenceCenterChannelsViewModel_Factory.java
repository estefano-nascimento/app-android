package br.com.xpinc.preferencecenter.channels.presentation;

import br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractor;
import br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceCenterChannelsViewModel_Factory implements Factory<PreferenceCenterChannelsViewModel> {
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<PreferenceCenterChannelsInteractor> ColorUtils;
    private final Provider<PreferenceCenterAnalytics> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModelColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 87;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 13 / 0;
        }
        return preferenceCenterChannelsViewModelColorUtilsCompanion;
    }

    private PreferenceCenterChannelsViewModel_Factory(Provider<PreferenceCenterChannelsInteractor> provider, Provider<PreferenceCenterAnalytics> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4) {
        this.ColorUtils = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.FlutterError = provider4;
    }

    private PreferenceCenterChannelsViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel = new PreferenceCenterChannelsViewModel(this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 59;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return preferenceCenterChannelsViewModel;
        }
        throw null;
    }

    public static PreferenceCenterChannelsViewModel_Factory IsEnabledMessageCompanion(Provider<PreferenceCenterChannelsInteractor> provider, Provider<PreferenceCenterAnalytics> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4) {
        int i = 2 % 2;
        PreferenceCenterChannelsViewModel_Factory preferenceCenterChannelsViewModel_Factory = new PreferenceCenterChannelsViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = IsEnabledMessage + 87;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return preferenceCenterChannelsViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
