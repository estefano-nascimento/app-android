package br.com.xpinc.mobile.commons.remoteconfig.di;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsRemoteConfigModule_ProvideFirebaseRemoteConfigInstanceFactory implements Factory<FirebaseRemoteConfig> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final CommonsRemoteConfigModule IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FirebaseRemoteConfig firebaseRemoteConfigIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 15;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return firebaseRemoteConfigIsEnabledMessageCompanion;
    }

    private CommonsRemoteConfigModule_ProvideFirebaseRemoteConfigInstanceFactory(CommonsRemoteConfigModule commonsRemoteConfigModule) {
        this.IsEnabledMessage = commonsRemoteConfigModule;
    }

    private FirebaseRemoteConfig IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(this.IsEnabledMessage);
            throw null;
        }
        FirebaseRemoteConfig firebaseRemoteConfigIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessage);
        int i3 = ColorUtils + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return firebaseRemoteConfigIsEnabledMessageCompanion;
    }

    public static CommonsRemoteConfigModule_ProvideFirebaseRemoteConfigInstanceFactory ColorUtilsCompanion(CommonsRemoteConfigModule commonsRemoteConfigModule) {
        int i = 2 % 2;
        CommonsRemoteConfigModule_ProvideFirebaseRemoteConfigInstanceFactory commonsRemoteConfigModule_ProvideFirebaseRemoteConfigInstanceFactory = new CommonsRemoteConfigModule_ProvideFirebaseRemoteConfigInstanceFactory(commonsRemoteConfigModule);
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return commonsRemoteConfigModule_ProvideFirebaseRemoteConfigInstanceFactory;
    }

    public static FirebaseRemoteConfig IsEnabledMessageCompanion(CommonsRemoteConfigModule commonsRemoteConfigModule) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FirebaseRemoteConfig firebaseRemoteConfig = (FirebaseRemoteConfig) Preconditions.IsEnabledMessage(commonsRemoteConfigModule.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return firebaseRemoteConfig;
        }
        throw null;
    }
}
