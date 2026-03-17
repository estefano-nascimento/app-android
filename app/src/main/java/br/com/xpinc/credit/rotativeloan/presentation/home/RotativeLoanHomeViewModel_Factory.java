package br.com.xpinc.credit.rotativeloan.presentation.home;

import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanHomeRepository;
import br.com.xpinc.credit.rotativeloan.presentation.home.analytics.RotativeLoanHomeAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanHomeViewModel_Factory implements Factory<RotativeLoanHomeViewModel> {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<FirebaseRemoteConfig> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<RotativeLoanHomeAnalytics> IsEnabledMessage;
    private final Provider<RotativeLoanHomeRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        RotativeLoanHomeViewModel rotativeLoanHomeViewModelIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            rotativeLoanHomeViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 52 / 0;
        } else {
            rotativeLoanHomeViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ToggleMessage + 13;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanHomeViewModelIsEnabledMessageCompanion;
    }

    private RotativeLoanHomeViewModel_Factory(Provider<RotativeLoanHomeRepository> provider, Provider<RotativeLoanHomeAnalytics> provider2, Provider<FirebaseRemoteConfig> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtils = provider3;
        this.FlutterError = provider4;
        this.ColorUtilsCompanion = provider5;
    }

    private RotativeLoanHomeViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RotativeLoanHomeViewModel rotativeLoanHomeViewModel = new RotativeLoanHomeViewModel(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = ToggleMessageCompanion + 25;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanHomeViewModel;
        }
        throw null;
    }

    public static RotativeLoanHomeViewModel_Factory IsEnabledMessage(Provider<RotativeLoanHomeRepository> provider, Provider<RotativeLoanHomeAnalytics> provider2, Provider<FirebaseRemoteConfig> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        int i = 2 % 2;
        RotativeLoanHomeViewModel_Factory rotativeLoanHomeViewModel_Factory = new RotativeLoanHomeViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = ToggleMessageCompanion + 13;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanHomeViewModel_Factory;
    }
}
