package br.com.xpinc.mobile.commons.network.di;

import android.content.Context;
import br.com.xpinc.mobile.commons.extensions.ContextExtKt;
import br.com.xpinc.mobile.commons.network.di.qualifiers.CommonsInterceptors;
import br.com.xpinc.mobile.commons.network.interceptor.CommonsBearerTokenInterceptor;
import br.com.xpinc.mobile.commons.network.interceptor.CommonsCompanyInterceptor;
import br.com.xpinc.mobile.commons.network.interceptor.CommonsEndpointToggleInterceptor;
import br.com.xpinc.mobile.commons.network.interceptor.CommonsPlatformInterceptor;
import br.com.xpinc.mobile.commons.network.interceptor.CommonsSubscriptionKeyInterceptor;
import br.com.xpinc.mobile.commons.network.interceptor.CommonsUnauthorizedInterceptor;
import br.com.xpinc.mobile.commons.network.interceptor.unauthorized.UnauthorizedMutex;
import br.com.xpinc.mobile.commons.network.interceptor.unauthorized.UnauthorizedMutexImpl;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoSet;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000fH'¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0012H'¢\u0006\u0004\b\n\u0010\u0013J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0014H'¢\u0006\u0004\b\u0007\u0010\u0015J\u0017\u0010\r\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0016H'¢\u0006\u0004\b\r\u0010\u0018"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/di/CommonsNetworkInterceptorsModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsEndpointToggleInterceptor;", "p0", "Lokhttp3/Interceptor;", "ColorUtils", "(Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsEndpointToggleInterceptor;)Lokhttp3/Interceptor;", "Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsPlatformInterceptor;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsPlatformInterceptor;)Lokhttp3/Interceptor;", "Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsSubscriptionKeyInterceptor;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsSubscriptionKeyInterceptor;)Lokhttp3/Interceptor;", "Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsBearerTokenInterceptor;", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsBearerTokenInterceptor;)Lokhttp3/Interceptor;", "Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsCompanyInterceptor;", "(Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsCompanyInterceptor;)Lokhttp3/Interceptor;", "Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsUnauthorizedInterceptor;", "(Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsUnauthorizedInterceptor;)Lokhttp3/Interceptor;", "Lbr/com/xpinc/mobile/commons/network/interceptor/unauthorized/UnauthorizedMutexImpl;", "Lbr/com/xpinc/mobile/commons/network/interceptor/unauthorized/UnauthorizedMutex;", "(Lbr/com/xpinc/mobile/commons/network/interceptor/unauthorized/UnauthorizedMutexImpl;)Lbr/com/xpinc/mobile/commons/network/interceptor/unauthorized/UnauthorizedMutex;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class CommonsNetworkInterceptorsModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @CommonsInterceptors
    @Binds
    @IntoSet
    @Singleton
    public abstract Interceptor ColorUtils(CommonsEndpointToggleInterceptor p0);

    @CommonsInterceptors
    @Binds
    @IntoSet
    @Singleton
    public abstract Interceptor ColorUtils(CommonsUnauthorizedInterceptor p0);

    @CommonsInterceptors
    @Binds
    @IntoSet
    @Singleton
    public abstract Interceptor ColorUtilsCompanion(CommonsBearerTokenInterceptor p0);

    @CommonsInterceptors
    @Binds
    @IntoSet
    @Singleton
    public abstract Interceptor IsEnabledMessage(CommonsCompanyInterceptor p0);

    @CommonsInterceptors
    @Binds
    @IntoSet
    @Singleton
    public abstract Interceptor IsEnabledMessage(CommonsPlatformInterceptor p0);

    @Singleton
    @Binds
    public abstract UnauthorizedMutex IsEnabledMessageCompanion(UnauthorizedMutexImpl p0);

    @CommonsInterceptors
    @Binds
    @IntoSet
    @Singleton
    public abstract Interceptor IsEnabledMessageCompanion(CommonsSubscriptionKeyInterceptor p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/di/CommonsNetworkInterceptorsModule$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lokhttp3/Interceptor;", "IsEnabledMessage", "(Landroid/content/Context;)Lokhttp3/Interceptor;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @CommonsInterceptors
        @Provides
        @JvmStatic
        @IntoSet
        @Singleton
        public final Interceptor IsEnabledMessage(Context p0) {
            HttpLoggingInterceptor.Level level;
            int i = 2 % 2;
            int i2 = ColorUtils + 59;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (ContextExtKt.IsEnabledMessage(p0)) {
                int i4 = ColorUtils + 123;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    level = HttpLoggingInterceptor.Level.BODY;
                    int i5 = 60 / 0;
                } else {
                    level = HttpLoggingInterceptor.Level.BODY;
                }
            } else {
                level = HttpLoggingInterceptor.Level.NONE;
            }
            HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
            httpLoggingInterceptor.setLevel(level);
            HttpLoggingInterceptor httpLoggingInterceptor2 = httpLoggingInterceptor;
            int i6 = IsEnabledMessageCompanion + 125;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                return httpLoggingInterceptor2;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @CommonsInterceptors
    @Provides
    @JvmStatic
    @IntoSet
    @Singleton
    public static final Interceptor ColorUtils(Context context) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptorIsEnabledMessage = INSTANCE.IsEnabledMessage(context);
        if (i3 != 0) {
            int i4 = 68 / 0;
        }
        return interceptorIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
