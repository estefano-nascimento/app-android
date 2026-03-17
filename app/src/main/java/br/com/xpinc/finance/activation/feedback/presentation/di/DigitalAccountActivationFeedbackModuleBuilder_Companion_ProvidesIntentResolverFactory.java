package br.com.xpinc.finance.activation.feedback.presentation.di;

import br.com.xpinc.finance.activation.feedback.presentation.di.DigitalAccountActivationFeedbackModuleBuilder;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes7.dex */
public final class DigitalAccountActivationFeedbackModuleBuilder_Companion_ProvidesIntentResolverFactory implements Factory<IntentResolver<?>> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final DigitalAccountActivationFeedbackModuleBuilder.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 36 / 0;
        }
        return intentResolverColorUtils;
    }

    private IntentResolver<?> ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessage);
        int i4 = FlutterError + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return intentResolverColorUtilsCompanion;
        }
        throw null;
    }

    private static IntentResolver<?> ColorUtilsCompanion(DigitalAccountActivationFeedbackModuleBuilder.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        IntentResolver<?> intentResolver = (IntentResolver) objIsEnabledMessage;
        int i4 = IsEnabledMessageCompanion + 43;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 63 / 0;
        }
        return intentResolver;
    }
}
