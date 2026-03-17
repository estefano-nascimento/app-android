package br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage;

import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanActivationLandingPageRepository;
import br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.analytics.RotativeLoanActivationLandingPageAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanActivationLandingPageViewModel_Factory implements Factory<RotativeLoanActivationLandingPageViewModel> {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<RotativeLoanActivationLandingPageRepository> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<RotativeLoanActivationLandingPageAnalytics> FlutterError;
    private final Provider<FirebaseRemoteConfig> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanActivationLandingPageViewModel rotativeLoanActivationLandingPageViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 107;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return rotativeLoanActivationLandingPageViewModelIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RotativeLoanActivationLandingPageViewModel_Factory(Provider<RotativeLoanActivationLandingPageRepository> provider, Provider<RotativeLoanActivationLandingPageAnalytics> provider2, Provider<FirebaseRemoteConfig> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        this.ColorUtils = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessage = provider3;
        this.IsEnabledMessageCompanion = provider4;
        this.ColorUtilsCompanion = provider5;
    }

    private RotativeLoanActivationLandingPageViewModel IsEnabledMessage() {
        int i = 2 % 2;
        RotativeLoanActivationLandingPageViewModel rotativeLoanActivationLandingPageViewModel = new RotativeLoanActivationLandingPageViewModel(this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = WakelockPlusApiCompanion + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanActivationLandingPageViewModel;
    }

    public static RotativeLoanActivationLandingPageViewModel_Factory ColorUtils(Provider<RotativeLoanActivationLandingPageRepository> provider, Provider<RotativeLoanActivationLandingPageAnalytics> provider2, Provider<FirebaseRemoteConfig> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        int i = 2 % 2;
        RotativeLoanActivationLandingPageViewModel_Factory rotativeLoanActivationLandingPageViewModel_Factory = new RotativeLoanActivationLandingPageViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = WakelockPlusApi + 93;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanActivationLandingPageViewModel_Factory;
    }
}
