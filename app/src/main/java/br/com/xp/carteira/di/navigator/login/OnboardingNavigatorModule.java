package br.com.xp.carteira.di.navigator.login;

import br.com.xp.carteira.navigator.account.OnboardingNavigator;
import br.com.xp.carteira.navigator.account.OnboardingNavigatorImpl;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/carteira/di/navigator/login/OnboardingNavigatorModule;", "", "<init>", "()V", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p0", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "p1", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p2", "Lbr/com/xp/carteira/navigator/account/OnboardingNavigator;", "IsEnabledMessage", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;)Lbr/com/xp/carteira/navigator/account/OnboardingNavigator;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class OnboardingNavigatorModule {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    @Provides
    public final OnboardingNavigator IsEnabledMessage(FirebaseRemoteConfig p0, FlutterCrossingManager p1, SelectedFlavor p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        OnboardingNavigatorImpl onboardingNavigatorImpl = new OnboardingNavigatorImpl(p0, p1, p2);
        int i2 = ColorUtilsCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return onboardingNavigatorImpl;
    }
}
