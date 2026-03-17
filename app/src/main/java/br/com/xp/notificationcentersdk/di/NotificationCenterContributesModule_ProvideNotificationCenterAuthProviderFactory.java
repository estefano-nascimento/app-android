package br.com.xp.notificationcentersdk.di;

import br.com.xp.notificationcenter.domain.AuthProvider;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class NotificationCenterContributesModule_ProvideNotificationCenterAuthProviderFactory implements Factory<AuthProvider> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<BearerProviderSession> ColorUtils;
    private final NotificationCenterContributesModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AuthProvider authProviderColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = FlutterError + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return authProviderColorUtilsCompanion;
    }

    private AuthProvider ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtils.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AuthProvider authProviderColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtils.get());
        int i3 = FlutterError + 91;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 2 / 0;
        }
        return authProviderColorUtilsCompanion;
    }

    private static AuthProvider ColorUtilsCompanion(NotificationCenterContributesModule notificationCenterContributesModule, BearerProviderSession bearerProviderSession) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AuthProvider authProvider = (AuthProvider) Preconditions.IsEnabledMessage(notificationCenterContributesModule.IsEnabledMessageCompanion(bearerProviderSession), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return authProvider;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
