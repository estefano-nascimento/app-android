package br.com.xpinc.mobile.commons.analytics.di;

import android.app.Application;
import com.google.firebase.analytics.FirebaseAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseAnalyticsModule_ProvideFirebaseAnalyticsFactory implements Factory<FirebaseAnalytics> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Application> FlutterError;
    private final FirebaseAnalyticsModule IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FirebaseAnalytics firebaseAnalyticsFlutterError = FlutterError();
        if (i3 != 0) {
            int i4 = 65 / 0;
        }
        return firebaseAnalyticsFlutterError;
    }

    private FirebaseAnalyticsModule_ProvideFirebaseAnalyticsFactory(FirebaseAnalyticsModule firebaseAnalyticsModule, Provider<Application> provider) {
        this.IsEnabledMessage = firebaseAnalyticsModule;
        this.FlutterError = provider;
    }

    private FirebaseAnalytics FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FirebaseAnalytics firebaseAnalyticsIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessage, this.FlutterError.get());
        int i4 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return firebaseAnalyticsIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static FirebaseAnalyticsModule_ProvideFirebaseAnalyticsFactory ColorUtils(FirebaseAnalyticsModule firebaseAnalyticsModule, Provider<Application> provider) {
        int i = 2 % 2;
        FirebaseAnalyticsModule_ProvideFirebaseAnalyticsFactory firebaseAnalyticsModule_ProvideFirebaseAnalyticsFactory = new FirebaseAnalyticsModule_ProvideFirebaseAnalyticsFactory(firebaseAnalyticsModule, provider);
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return firebaseAnalyticsModule_ProvideFirebaseAnalyticsFactory;
    }

    private static FirebaseAnalytics IsEnabledMessageCompanion(FirebaseAnalyticsModule firebaseAnalyticsModule, Application application) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FirebaseAnalytics firebaseAnalytics = (FirebaseAnalytics) Preconditions.IsEnabledMessage(firebaseAnalyticsModule.ColorUtilsCompanion(application), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return firebaseAnalytics;
        }
        throw null;
    }
}
