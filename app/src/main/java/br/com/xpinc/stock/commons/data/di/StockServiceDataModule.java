package br.com.xpinc.stock.commons.data.di;

import br.com.xpinc.stock.commons.data.services.MarginLoanDeeplinkRepository;
import br.com.xpinc.stock.commons.data.services.MarginLoanDeeplinkRepositoryImpl;
import br.com.xpinc.stock.commons.data.services.ServicesService;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/commons/data/di/StockServiceDataModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/commons/data/services/MarginLoanDeeplinkRepositoryImpl;", "servicesTabRepository", "Lbr/com/xpinc/stock/commons/data/services/MarginLoanDeeplinkRepository;", "bindsStockServicesRepository", "(Lbr/com/xpinc/stock/commons/data/services/MarginLoanDeeplinkRepositoryImpl;)Lbr/com/xpinc/stock/commons/data/services/MarginLoanDeeplinkRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockServiceDataModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract MarginLoanDeeplinkRepository bindsStockServicesRepository(MarginLoanDeeplinkRepositoryImpl servicesTabRepository);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/commons/data/di/StockServiceDataModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "retrofit", "Lbr/com/xpinc/stock/commons/data/services/ServicesService;", "provideService", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/commons/data/services/ServicesService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ServicesService provideService(Retrofit retrofit) {
            int i = 2 % 2;
            int i2 = ColorUtils + 111;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(retrofit, "");
                Object objIsEnabledMessage = retrofit.IsEnabledMessage(ServicesService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                return (ServicesService) objIsEnabledMessage;
            }
            Intrinsics.checkNotNullParameter(retrofit, "");
            Object objIsEnabledMessage2 = retrofit.IsEnabledMessage(ServicesService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            int i3 = 58 / 0;
            return (ServicesService) objIsEnabledMessage2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final ServicesService provideService(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ServicesService servicesServiceProvideService = INSTANCE.provideService(retrofit);
        int i4 = IsEnabledMessageCompanion + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return servicesServiceProvideService;
    }

    static {
        int i = ColorUtilsCompanion + 9;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            int i2 = 69 / 0;
        }
    }
}
