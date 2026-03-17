package br.com.xpinc.finance.activation.feedback.presentation.di;

import br.com.xpinc.finance.activation.feedback.presentation.DigitalAccountActivationFeedbackActivity;
import br.com.xpinc.finance.navigations.model.activation.DigitalAccountActivationFeedbackVO;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountActivationFeedbackModule_ProvidesFeedbackVOFactory implements Factory<DigitalAccountActivationFeedbackVO> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<DigitalAccountActivationFeedbackActivity> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVOColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return digitalAccountActivationFeedbackVOColorUtils;
        }
        throw null;
    }

    private DigitalAccountActivationFeedbackModule_ProvidesFeedbackVOFactory(Provider<DigitalAccountActivationFeedbackActivity> provider) {
        this.ColorUtils = provider;
    }

    private DigitalAccountActivationFeedbackVO ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(this.ColorUtils.get());
            throw null;
        }
        DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils.get());
        int i3 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 35 / 0;
        }
        return digitalAccountActivationFeedbackVOIsEnabledMessageCompanion;
    }

    public static DigitalAccountActivationFeedbackModule_ProvidesFeedbackVOFactory IsEnabledMessageCompanion(Provider<DigitalAccountActivationFeedbackActivity> provider) {
        int i = 2 % 2;
        DigitalAccountActivationFeedbackModule_ProvidesFeedbackVOFactory digitalAccountActivationFeedbackModule_ProvidesFeedbackVOFactory = new DigitalAccountActivationFeedbackModule_ProvidesFeedbackVOFactory(provider);
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountActivationFeedbackModule_ProvidesFeedbackVOFactory;
    }

    private static DigitalAccountActivationFeedbackVO IsEnabledMessageCompanion(DigitalAccountActivationFeedbackActivity digitalAccountActivationFeedbackActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO = (DigitalAccountActivationFeedbackVO) Preconditions.IsEnabledMessage(DigitalAccountActivationFeedbackModule.ColorUtils(digitalAccountActivationFeedbackActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 24 / 0;
        }
        return digitalAccountActivationFeedbackVO;
    }
}
