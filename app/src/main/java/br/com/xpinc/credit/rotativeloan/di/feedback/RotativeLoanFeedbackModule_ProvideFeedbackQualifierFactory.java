package br.com.xpinc.credit.rotativeloan.di.feedback;

import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackVO;
import br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanFeedbackModule_ProvideFeedbackQualifierFactory implements Factory<RotativeLoanFeedbackVO> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<RotativeLoanFeedbackActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        RotativeLoanFeedbackVO rotativeLoanFeedbackVOColorUtils = ColorUtils();
        int i3 = ColorUtils + 11;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return rotativeLoanFeedbackVOColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private RotativeLoanFeedbackModule_ProvideFeedbackQualifierFactory(Provider<RotativeLoanFeedbackActivity> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private RotativeLoanFeedbackVO ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
        }
        ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static RotativeLoanFeedbackModule_ProvideFeedbackQualifierFactory ColorUtils(Provider<RotativeLoanFeedbackActivity> provider) {
        int i = 2 % 2;
        RotativeLoanFeedbackModule_ProvideFeedbackQualifierFactory rotativeLoanFeedbackModule_ProvideFeedbackQualifierFactory = new RotativeLoanFeedbackModule_ProvideFeedbackQualifierFactory(provider);
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanFeedbackModule_ProvideFeedbackQualifierFactory;
        }
        throw null;
    }

    private static RotativeLoanFeedbackVO ColorUtilsCompanion(RotativeLoanFeedbackActivity rotativeLoanFeedbackActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanFeedbackVO rotativeLoanFeedbackVOIsEnabledMessage = RotativeLoanFeedbackModule.IsEnabledMessage(rotativeLoanFeedbackActivity);
        if (i3 != 0) {
            int i4 = 91 / 0;
        }
        int i5 = FlutterError + 73;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return rotativeLoanFeedbackVOIsEnabledMessage;
    }
}
