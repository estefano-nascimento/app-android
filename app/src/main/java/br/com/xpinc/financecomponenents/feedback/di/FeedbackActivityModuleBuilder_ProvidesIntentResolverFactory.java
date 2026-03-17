package br.com.xpinc.financecomponenents.feedback.di;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class FeedbackActivityModuleBuilder_ProvidesIntentResolverFactory implements Factory<IntentResolver<?>> {
    private static final FeedbackActivityModuleBuilder_ProvidesIntentResolverFactory ColorUtils = new FeedbackActivityModuleBuilder_ProvidesIntentResolverFactory();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 59;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    private static IntentResolver<?> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        IntentResolver<?> intentResolverIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return intentResolverIsEnabledMessage;
    }

    private static IntentResolver<?> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        IntentResolver<?> intentResolver = (IntentResolver) Preconditions.IsEnabledMessage(FeedbackActivityModuleBuilder.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        int i3 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 11 / 0;
        }
        return intentResolver;
    }

    public static FeedbackActivityModuleBuilder_ProvidesIntentResolverFactory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        FeedbackActivityModuleBuilder_ProvidesIntentResolverFactory feedbackActivityModuleBuilder_ProvidesIntentResolverFactory = ColorUtils;
        int i5 = i3 + 43;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 0 / 0;
        }
        return feedbackActivityModuleBuilder_ProvidesIntentResolverFactory;
    }
}
