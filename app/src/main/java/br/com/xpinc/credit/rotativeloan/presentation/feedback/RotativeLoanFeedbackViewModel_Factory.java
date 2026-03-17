package br.com.xpinc.credit.rotativeloan.presentation.feedback;

import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackVO;
import br.com.xpinc.credit.rotativeloan.presentation.feedback.analytics.RotativeLoanPaymentFeedbackAnalytics;
import br.com.xpinc.mobile.commons.cache.ICache;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanFeedbackViewModel_Factory implements Factory<RotativeLoanFeedbackViewModel> {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private final Provider<FirebaseRemoteConfig> ColorUtils;
    private final Provider<RotativeLoanFeedbackVO> ColorUtilsCompanion;
    private final Provider<RotativeLoanPaymentFeedbackAnalytics> FlutterError;
    private final Provider<ICache> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanFeedbackViewModel rotativeLoanFeedbackViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 11;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 18 / 0;
        }
        return rotativeLoanFeedbackViewModelIsEnabledMessageCompanion;
    }

    private RotativeLoanFeedbackViewModel_Factory(Provider<RotativeLoanFeedbackVO> provider, Provider<FirebaseRemoteConfig> provider2, Provider<ICache> provider3, Provider<RotativeLoanPaymentFeedbackAnalytics> provider4) {
        this.ColorUtilsCompanion = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessage = provider3;
        this.FlutterError = provider4;
    }

    private RotativeLoanFeedbackViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RotativeLoanFeedbackViewModel rotativeLoanFeedbackViewModel = new RotativeLoanFeedbackViewModel(this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get(), this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 61;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanFeedbackViewModel;
    }

    public static RotativeLoanFeedbackViewModel_Factory IsEnabledMessageCompanion(Provider<RotativeLoanFeedbackVO> provider, Provider<FirebaseRemoteConfig> provider2, Provider<ICache> provider3, Provider<RotativeLoanPaymentFeedbackAnalytics> provider4) {
        int i = 2 % 2;
        RotativeLoanFeedbackViewModel_Factory rotativeLoanFeedbackViewModel_Factory = new RotativeLoanFeedbackViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = IsEnabledMessageCompanion + 59;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 15 / 0;
        }
        return rotativeLoanFeedbackViewModel_Factory;
    }
}
