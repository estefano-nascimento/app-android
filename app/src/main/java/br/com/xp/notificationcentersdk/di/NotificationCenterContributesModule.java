package br.com.xp.notificationcentersdk.di;

import br.com.xp.notificationcenter.domain.AuthProvider;
import br.com.xp.notificationcenter.domain.model.AppName;
import br.com.xp.notificationcenter.domain.model.BuildType;
import br.com.xp.notificationcenter.network.Environment;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import com.squareup.moshi.Moshi;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xp/notificationcentersdk/di/NotificationCenterContributesModule;", "", "<init>", "()V", "", "p0", "p1", "Lokhttp3/Interceptor;", "p2", "Lcom/squareup/moshi/Moshi;", "p3", "Lbr/com/xp/notificationcenter/network/Environment;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;Lokhttp3/Interceptor;Lcom/squareup/moshi/Moshi;)Lbr/com/xp/notificationcenter/network/Environment;", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "Lbr/com/xp/notificationcenter/domain/AuthProvider;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;)Lbr/com/xp/notificationcenter/domain/AuthProvider;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class NotificationCenterContributesModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;

    @Provides
    public final Environment FlutterError(@Named(IsEnabledMessage = "BaseUrl") String p0, @Named(IsEnabledMessage = "SubscriptionKey") String p1, @Named(IsEnabledMessage = "DebugResponsesInterceptor") Interceptor p2, Moshi p3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Environment environment = new Environment(p0, p1, AppName.APP_XP_INVESTIMENTOS, BuildType.RELEASE, CollectionsKt.listOf(p2), p3);
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 80 / 0;
        }
        return environment;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/notificationcentersdk/di/NotificationCenterContributesModule$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    public final AuthProvider IsEnabledMessageCompanion(final BearerProviderSession p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        AuthProvider authProvider = new AuthProvider() { // from class: br.com.xp.notificationcentersdk.di.NotificationCenterContributesModule$provideNotificationCenterAuthProvider$1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // br.com.xp.notificationcenter.domain.AuthProvider
            public final String IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 59;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    return p0.FlutterError();
                }
                p0.FlutterError();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };
        int i2 = ColorUtils + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return authProvider;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessage + 35;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
