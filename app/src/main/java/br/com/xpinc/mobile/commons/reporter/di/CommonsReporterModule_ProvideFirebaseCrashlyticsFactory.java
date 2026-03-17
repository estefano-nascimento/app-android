package br.com.xpinc.mobile.commons.reporter.di;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsReporterModule_ProvideFirebaseCrashlyticsFactory implements Factory<FirebaseCrashlytics> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final CommonsReporterModule IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        FirebaseCrashlytics firebaseCrashlyticsIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtils + 113;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return firebaseCrashlyticsIsEnabledMessage;
    }

    private CommonsReporterModule_ProvideFirebaseCrashlyticsFactory(CommonsReporterModule commonsReporterModule) {
        this.IsEnabledMessage = commonsReporterModule;
    }

    private FirebaseCrashlytics IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FirebaseCrashlytics firebaseCrashlyticsFlutterError = FlutterError(this.IsEnabledMessage);
        int i4 = IsEnabledMessageCompanion + 15;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 13 / 0;
        }
        return firebaseCrashlyticsFlutterError;
    }

    public static CommonsReporterModule_ProvideFirebaseCrashlyticsFactory ColorUtils(CommonsReporterModule commonsReporterModule) {
        int i = 2 % 2;
        CommonsReporterModule_ProvideFirebaseCrashlyticsFactory commonsReporterModule_ProvideFirebaseCrashlyticsFactory = new CommonsReporterModule_ProvideFirebaseCrashlyticsFactory(commonsReporterModule);
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 28 / 0;
        }
        return commonsReporterModule_ProvideFirebaseCrashlyticsFactory;
    }

    private static FirebaseCrashlytics FlutterError(CommonsReporterModule commonsReporterModule) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FirebaseCrashlytics firebaseCrashlytics = (FirebaseCrashlytics) Preconditions.IsEnabledMessage(commonsReporterModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return firebaseCrashlytics;
    }
}
