package br.com.xpinc.credit.rotativeloan.di.feedback;

import br.com.xpinc.credit.rotativeloan.di.feedback.RotativeLoanFeedbackModule;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackVO;
import br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class RotativeLoanFeedbackModule_Companion_ProvideFeedbackQualifierFactory implements Factory<RotativeLoanFeedbackVO> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<RotativeLoanFeedbackActivity> IsEnabledMessage;
    private final RotativeLoanFeedbackModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanFeedbackVO rotativeLoanFeedbackVOIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 35;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanFeedbackVOIsEnabledMessage;
    }

    private RotativeLoanFeedbackVO IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(this.IsEnabledMessageCompanion, this.IsEnabledMessage.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        RotativeLoanFeedbackVO rotativeLoanFeedbackVOFlutterError = FlutterError(this.IsEnabledMessageCompanion, this.IsEnabledMessage.get());
        int i3 = FlutterError + 65;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanFeedbackVOFlutterError;
    }

    private static RotativeLoanFeedbackVO FlutterError(RotativeLoanFeedbackModule.Companion companion, RotativeLoanFeedbackActivity rotativeLoanFeedbackActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            companion.FlutterError(rotativeLoanFeedbackActivity);
            obj.hashCode();
            throw null;
        }
        RotativeLoanFeedbackVO rotativeLoanFeedbackVOFlutterError = companion.FlutterError(rotativeLoanFeedbackActivity);
        int i3 = FlutterError + 117;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return rotativeLoanFeedbackVOFlutterError;
        }
        throw null;
    }
}
