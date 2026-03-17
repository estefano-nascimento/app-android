package br.com.xp.carteira.di.navigator.login;

import br.com.xp.carteira.navigator.account.OnboardingNavigator;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class OnboardingNavigatorModule_ProvidesNavigatorFactory implements Factory<OnboardingNavigator> {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    private final OnboardingNavigatorModule ColorUtils;
    private final Provider<FlutterCrossingManager> FlutterError;
    private final Provider<SelectedFlavor> IsEnabledMessage;
    private final Provider<FirebaseRemoteConfig> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        OnboardingNavigator onboardingNavigatorColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        return onboardingNavigatorColorUtilsCompanion;
    }

    private OnboardingNavigator ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        OnboardingNavigator onboardingNavigatorColorUtils = ColorUtils(this.ColorUtils, this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i4 = ColorUtilsCompanion + 123;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return onboardingNavigatorColorUtils;
        }
        throw null;
    }

    public static OnboardingNavigator ColorUtils(OnboardingNavigatorModule onboardingNavigatorModule, FirebaseRemoteConfig firebaseRemoteConfig, FlutterCrossingManager flutterCrossingManager, SelectedFlavor selectedFlavor) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        OnboardingNavigator onboardingNavigator = (OnboardingNavigator) Preconditions.IsEnabledMessage(onboardingNavigatorModule.IsEnabledMessage(firebaseRemoteConfig, flutterCrossingManager, selectedFlavor), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ToggleMessageCompanion + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return onboardingNavigator;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
