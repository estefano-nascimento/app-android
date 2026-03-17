package br.com.xpinc.finance.activation.feedback.presentation.di;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class DigitalAccountActivationFeedbackModuleBuilder_ProvidesIntentResolverFactory implements Factory<IntentResolver<?>> {
    private static final DigitalAccountActivationFeedbackModuleBuilder_ProvidesIntentResolverFactory ColorUtils = new DigitalAccountActivationFeedbackModuleBuilder_ProvidesIntentResolverFactory();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        IntentResolver<?> intentResolverColorUtils = ColorUtils();
        int i3 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return intentResolverColorUtils;
    }

    static {
        int i = FlutterError + 45;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static IntentResolver<?> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverIsEnabledMessage;
    }

    private static IntentResolver<?> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (IntentResolver) Preconditions.IsEnabledMessage(DigitalAccountActivationFeedbackModuleBuilder.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DigitalAccountActivationFeedbackModuleBuilder_ProvidesIntentResolverFactory FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        DigitalAccountActivationFeedbackModuleBuilder_ProvidesIntentResolverFactory digitalAccountActivationFeedbackModuleBuilder_ProvidesIntentResolverFactory = ColorUtils;
        int i5 = i2 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return digitalAccountActivationFeedbackModuleBuilder_ProvidesIntentResolverFactory;
    }
}
