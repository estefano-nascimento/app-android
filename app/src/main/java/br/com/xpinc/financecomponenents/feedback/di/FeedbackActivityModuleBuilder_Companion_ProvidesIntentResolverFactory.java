package br.com.xpinc.financecomponenents.feedback.di;

import br.com.xpinc.financecomponenents.feedback.di.FeedbackActivityModuleBuilder;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes7.dex */
public final class FeedbackActivityModuleBuilder_Companion_ProvidesIntentResolverFactory implements Factory<IntentResolver<?>> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final FeedbackActivityModuleBuilder.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 13;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverFlutterError;
    }

    private IntentResolver<?> FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessage);
        int i4 = IsEnabledMessageCompanion + 93;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverIsEnabledMessageCompanion;
    }

    private static IntentResolver<?> IsEnabledMessageCompanion(FeedbackActivityModuleBuilder.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        IntentResolver<?> intentResolver = (IntentResolver) objIsEnabledMessage;
        int i4 = IsEnabledMessageCompanion + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 12 / 0;
        }
        return intentResolver;
    }
}
