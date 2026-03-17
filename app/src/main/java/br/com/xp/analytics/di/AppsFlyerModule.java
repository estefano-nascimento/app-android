package br.com.xp.analytics.di;

import br.com.xp.analytics.appsflyer.AppsFlyerAnalytics;
import br.com.xp.analytics.appsflyer.AppsFlyerConfigurator;
import br.com.xp.analytics.appsflyer.IAppsFlyerAnalytics;
import br.com.xp.analytics.appsflyer.IAppsFlyerConfigurator;
import com.appsflyer.AppsFlyerLib;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/analytics/di/AppsFlyerModule;", "", "<init>", "()V", "Lbr/com/xp/analytics/appsflyer/AppsFlyerConfigurator;", "p0", "Lbr/com/xp/analytics/appsflyer/IAppsFlyerConfigurator;", "FlutterError", "(Lbr/com/xp/analytics/appsflyer/AppsFlyerConfigurator;)Lbr/com/xp/analytics/appsflyer/IAppsFlyerConfigurator;", "Lbr/com/xp/analytics/appsflyer/AppsFlyerAnalytics;", "Lbr/com/xp/analytics/appsflyer/IAppsFlyerAnalytics;", "IsEnabledMessage", "(Lbr/com/xp/analytics/appsflyer/AppsFlyerAnalytics;)Lbr/com/xp/analytics/appsflyer/IAppsFlyerAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class AppsFlyerModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Singleton
    @Binds
    public abstract IAppsFlyerConfigurator FlutterError(AppsFlyerConfigurator p0);

    @Singleton
    @Binds
    public abstract IAppsFlyerAnalytics IsEnabledMessage(AppsFlyerAnalytics p0);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/analytics/di/AppsFlyerModule$Companion;", "", "<init>", "()V", "Lcom/appsflyer/AppsFlyerLib;", "IsEnabledMessage", "()Lcom/appsflyer/AppsFlyerLib;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final AppsFlyerLib IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = FlutterError + 31;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            AppsFlyerLib appsFlyerLib = AppsFlyerLib.getInstance();
            Intrinsics.checkNotNullExpressionValue(appsFlyerLib, "");
            int i4 = FlutterError + 59;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return appsFlyerLib;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final AppsFlyerLib IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AppsFlyerLib appsFlyerLibIsEnabledMessage = INSTANCE.IsEnabledMessage();
        int i4 = ColorUtils + 57;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 59 / 0;
        }
        return appsFlyerLibIsEnabledMessage;
    }

    static {
        int i = ColorUtilsCompanion + 77;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
