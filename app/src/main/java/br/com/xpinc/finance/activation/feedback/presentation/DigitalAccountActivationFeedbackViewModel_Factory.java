package br.com.xpinc.finance.activation.feedback.presentation;

import br.com.xpinc.finance.activation.feedback.presentation.analytics.IDigitalAccountActivationFeedbackAnalytics;
import br.com.xpinc.finance.navigations.model.activation.DigitalAccountActivationFeedbackVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountActivationFeedbackViewModel_Factory implements Factory<DigitalAccountActivationFeedbackViewModel> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<DigitalAccountActivationFeedbackVO> ColorUtilsCompanion;
    private final Provider<IDigitalAccountActivationFeedbackAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountActivationFeedbackViewModel digitalAccountActivationFeedbackViewModelColorUtils = ColorUtils();
        int i4 = ColorUtils + 67;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return digitalAccountActivationFeedbackViewModelColorUtils;
        }
        throw null;
    }

    private DigitalAccountActivationFeedbackViewModel_Factory(Provider<IDigitalAccountActivationFeedbackAnalytics> provider, Provider<DigitalAccountActivationFeedbackVO> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private DigitalAccountActivationFeedbackViewModel ColorUtils() {
        int i = 2 % 2;
        DigitalAccountActivationFeedbackViewModel digitalAccountActivationFeedbackViewModel = new DigitalAccountActivationFeedbackViewModel(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 26 / 0;
        }
        return digitalAccountActivationFeedbackViewModel;
    }

    public static DigitalAccountActivationFeedbackViewModel_Factory IsEnabledMessageCompanion(Provider<IDigitalAccountActivationFeedbackAnalytics> provider, Provider<DigitalAccountActivationFeedbackVO> provider2) {
        int i = 2 % 2;
        DigitalAccountActivationFeedbackViewModel_Factory digitalAccountActivationFeedbackViewModel_Factory = new DigitalAccountActivationFeedbackViewModel_Factory(provider, provider2);
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountActivationFeedbackViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
