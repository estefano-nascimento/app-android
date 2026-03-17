package br.com.xpinc.commons.privacysecurity.di;

import br.com.xpinc.commons.privacysecurity.data.PrivacySecurityCache;
import br.com.xpinc.commons.privacysecurity.data.PrivacySecurityCacheImpl;
import br.com.xpinc.commons.privacysecurity.data.PrivacySecurityRepository;
import br.com.xpinc.commons.privacysecurity.data.PrivacySecurityRepositoryImpl;
import br.com.xpinc.commons.privacysecurity.data.service.PrivacySecurityService;
import br.com.xpinc.commons.privacysecurity.domain.PrivacySecurityProvider;
import br.com.xpinc.commons.privacysecurity.domain.PrivacySecurityProviderImpl;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/commons/privacysecurity/di/CommonsPrivacySecurityModule;", "", "<init>", "()V", "Lbr/com/xpinc/commons/privacysecurity/domain/PrivacySecurityProviderImpl;", "p0", "Lbr/com/xpinc/commons/privacysecurity/domain/PrivacySecurityProvider;", "FlutterError", "(Lbr/com/xpinc/commons/privacysecurity/domain/PrivacySecurityProviderImpl;)Lbr/com/xpinc/commons/privacysecurity/domain/PrivacySecurityProvider;", "Lbr/com/xpinc/commons/privacysecurity/data/PrivacySecurityCacheImpl;", "Lbr/com/xpinc/commons/privacysecurity/data/PrivacySecurityCache;", "ColorUtils", "(Lbr/com/xpinc/commons/privacysecurity/data/PrivacySecurityCacheImpl;)Lbr/com/xpinc/commons/privacysecurity/data/PrivacySecurityCache;", "Lbr/com/xpinc/commons/privacysecurity/data/PrivacySecurityRepositoryImpl;", "Lbr/com/xpinc/commons/privacysecurity/data/PrivacySecurityRepository;", "ColorUtilsCompanion", "(Lbr/com/xpinc/commons/privacysecurity/data/PrivacySecurityRepositoryImpl;)Lbr/com/xpinc/commons/privacysecurity/data/PrivacySecurityRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class CommonsPrivacySecurityModule {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract PrivacySecurityCache ColorUtils(PrivacySecurityCacheImpl p0);

    @Binds
    public abstract PrivacySecurityRepository ColorUtilsCompanion(PrivacySecurityRepositoryImpl p0);

    @Binds
    public abstract PrivacySecurityProvider FlutterError(PrivacySecurityProviderImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/commons/privacysecurity/di/CommonsPrivacySecurityModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/commons/privacysecurity/data/service/PrivacySecurityService;", "IsEnabledMessage", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/commons/privacysecurity/data/service/PrivacySecurityService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final PrivacySecurityService IsEnabledMessage(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 61;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(PrivacySecurityService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(PrivacySecurityService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            PrivacySecurityService privacySecurityService = (PrivacySecurityService) objIsEnabledMessage2;
            int i3 = FlutterError + 13;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return privacySecurityService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final PrivacySecurityService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            INSTANCE.IsEnabledMessage(retrofit);
            throw null;
        }
        PrivacySecurityService privacySecurityServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
        int i3 = IsEnabledMessage + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return privacySecurityServiceIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessageCompanion + 67;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
