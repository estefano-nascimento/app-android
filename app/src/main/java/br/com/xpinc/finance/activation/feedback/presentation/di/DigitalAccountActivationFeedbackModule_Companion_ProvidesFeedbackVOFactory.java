package br.com.xpinc.finance.activation.feedback.presentation.di;

import br.com.xpinc.finance.activation.feedback.presentation.DigitalAccountActivationFeedbackActivity;
import br.com.xpinc.finance.activation.feedback.presentation.di.DigitalAccountActivationFeedbackModule;
import br.com.xpinc.finance.navigations.model.activation.DigitalAccountActivationFeedbackVO;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class DigitalAccountActivationFeedbackModule_Companion_ProvidesFeedbackVOFactory implements Factory<DigitalAccountActivationFeedbackVO> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<DigitalAccountActivationFeedbackActivity> ColorUtils;
    private final DigitalAccountActivationFeedbackModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVOIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 95 / 0;
        }
        return digitalAccountActivationFeedbackVOIsEnabledMessageCompanion;
    }

    private DigitalAccountActivationFeedbackVO IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVOFlutterError = FlutterError(this.FlutterError, this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
        return digitalAccountActivationFeedbackVOFlutterError;
    }

    private static DigitalAccountActivationFeedbackVO FlutterError(DigitalAccountActivationFeedbackModule.Companion companion, DigitalAccountActivationFeedbackActivity digitalAccountActivationFeedbackActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO = (DigitalAccountActivationFeedbackVO) Preconditions.IsEnabledMessage(companion.ColorUtils(digitalAccountActivationFeedbackActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 99 / 0;
        }
        return digitalAccountActivationFeedbackVO;
    }
}
