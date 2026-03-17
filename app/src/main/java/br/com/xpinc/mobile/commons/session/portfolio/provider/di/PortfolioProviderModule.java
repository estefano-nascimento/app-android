package br.com.xpinc.mobile.commons.session.portfolio.provider.di;

import br.com.xpinc.mobile.commons.session.portfolio.provider.data.repository.PortfolioRepository;
import br.com.xpinc.mobile.commons.session.portfolio.provider.data.repository.PortfolioRepositoryImpl;
import br.com.xpinc.mobile.commons.session.portfolio.provider.data.service.UserPortfolioAPIService;
import br.com.xpinc.mobile.commons.session.portfolio.provider.data.service.WlUserPortfolioAPIService;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.PortfolioProvider;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.PortfolioProviderImpl;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/portfolio/provider/di/PortfolioProviderModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/PortfolioProviderImpl;", "p0", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/PortfolioProvider;", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/PortfolioProviderImpl;)Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/PortfolioProvider;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/repository/PortfolioRepositoryImpl;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/repository/PortfolioRepository;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/repository/PortfolioRepositoryImpl;)Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/repository/PortfolioRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PortfolioProviderModule {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract PortfolioProvider ColorUtilsCompanion(PortfolioProviderImpl p0);

    @Binds
    public abstract PortfolioRepository IsEnabledMessage(PortfolioRepositoryImpl p0);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/portfolio/provider/di/PortfolioProviderModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/UserPortfolioAPIService;", "IsEnabledMessageCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/UserPortfolioAPIService;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/WlUserPortfolioAPIService;", "IsEnabledMessage", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/WlUserPortfolioAPIService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final UserPortfolioAPIService IsEnabledMessageCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 21;
            IsEnabledMessageCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(UserPortfolioAPIService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(UserPortfolioAPIService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            UserPortfolioAPIService userPortfolioAPIService = (UserPortfolioAPIService) objIsEnabledMessage2;
            int i3 = FlutterError + 5;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return userPortfolioAPIService;
            }
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        public final WlUserPortfolioAPIService IsEnabledMessage(Retrofit p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 63;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(WlUserPortfolioAPIService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            WlUserPortfolioAPIService wlUserPortfolioAPIService = (WlUserPortfolioAPIService) objIsEnabledMessage;
            int i4 = IsEnabledMessageCompanion + 19;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return wlUserPortfolioAPIService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final WlUserPortfolioAPIService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WlUserPortfolioAPIService wlUserPortfolioAPIServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
        if (i3 == 0) {
            int i4 = 91 / 0;
        }
        return wlUserPortfolioAPIServiceIsEnabledMessage;
    }

    @Provides
    @JvmStatic
    public static final UserPortfolioAPIService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        UserPortfolioAPIService userPortfolioAPIServiceIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(retrofit);
        int i4 = IsEnabledMessage + 23;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return userPortfolioAPIServiceIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
