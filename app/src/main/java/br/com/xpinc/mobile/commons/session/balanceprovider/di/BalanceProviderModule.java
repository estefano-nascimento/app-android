package br.com.xpinc.mobile.commons.session.balanceprovider.di;

import br.com.xpinc.mobile.commons.session.balanceprovider.BalanceProvider;
import br.com.xpinc.mobile.commons.session.balanceprovider.IBalanceProvider;
import br.com.xpinc.mobile.commons.session.balanceprovider.data.repository.BalanceRepository;
import br.com.xpinc.mobile.commons.session.balanceprovider.data.repository.IBalanceRepository;
import br.com.xpinc.mobile.commons.session.balanceprovider.data.service.BalanceProviderAPIService;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.mapper.AccountBalanceMapper;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.mapper.IAccountBalanceMapper;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0007\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/balanceprovider/di/BalanceProviderModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/BalanceProvider;", "p0", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/IBalanceProvider;", "FlutterError", "(Lbr/com/xpinc/mobile/commons/session/balanceprovider/BalanceProvider;)Lbr/com/xpinc/mobile/commons/session/balanceprovider/IBalanceProvider;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/repository/BalanceRepository;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/repository/IBalanceRepository;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/repository/BalanceRepository;)Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/repository/IBalanceRepository;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/mapper/AccountBalanceMapper;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/mapper/IAccountBalanceMapper;", "ColorUtils", "(Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/mapper/AccountBalanceMapper;)Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/mapper/IAccountBalanceMapper;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/di/SchedulerImpl;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/di/IScheduler;", "(Lbr/com/xpinc/mobile/commons/session/balanceprovider/di/SchedulerImpl;)Lbr/com/xpinc/mobile/commons/session/balanceprovider/di/IScheduler;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class BalanceProviderModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract IAccountBalanceMapper ColorUtils(AccountBalanceMapper p0);

    @Singleton
    @Binds
    public abstract IBalanceProvider FlutterError(BalanceProvider p0);

    @Binds
    public abstract IScheduler FlutterError(SchedulerImpl p0);

    @Binds
    public abstract IBalanceRepository IsEnabledMessage(BalanceRepository p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/balanceprovider/di/BalanceProviderModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/service/BalanceProviderAPIService;", "ColorUtilsCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/service/BalanceProviderAPIService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final BalanceProviderAPIService ColorUtilsCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 17;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(BalanceProviderAPIService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            BalanceProviderAPIService balanceProviderAPIService = (BalanceProviderAPIService) objIsEnabledMessage;
            int i4 = ColorUtils + 75;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return balanceProviderAPIService;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final BalanceProviderAPIService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BalanceProviderAPIService balanceProviderAPIServiceColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(retrofit);
        int i4 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return balanceProviderAPIServiceColorUtilsCompanion;
        }
        throw null;
    }

    static {
        int i = ColorUtils + 19;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
