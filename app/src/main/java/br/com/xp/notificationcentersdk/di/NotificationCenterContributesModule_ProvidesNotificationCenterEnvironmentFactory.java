package br.com.xp.notificationcentersdk.di;

import br.com.xp.notificationcenter.network.Environment;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes6.dex */
public final class NotificationCenterContributesModule_ProvidesNotificationCenterEnvironmentFactory implements Factory<Environment> {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final NotificationCenterContributesModule ColorUtils;
    private final Provider<Interceptor> ColorUtilsCompanion;
    private final Provider<String> FlutterError;
    private final Provider<String> IsEnabledMessage;
    private final Provider<Moshi> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Environment environmentIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanion + 123;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return environmentIsEnabledMessageCompanion;
    }

    private Environment IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 19;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Environment environmentColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i4 = Messages_gKt + 113;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 60 / 0;
        }
        return environmentColorUtilsCompanion;
    }

    private static Environment ColorUtilsCompanion(NotificationCenterContributesModule notificationCenterContributesModule, String str, String str2, Interceptor interceptor, Moshi moshi) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Environment environment = (Environment) Preconditions.IsEnabledMessage(notificationCenterContributesModule.FlutterError(str, str2, interceptor, moshi), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return environment;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
