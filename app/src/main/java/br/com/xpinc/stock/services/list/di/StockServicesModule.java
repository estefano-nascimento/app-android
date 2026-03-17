package br.com.xpinc.stock.services.list.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.services.list.data.BannerRepository;
import br.com.xpinc.stock.services.list.data.BannerRepositoryImpl;
import br.com.xpinc.stock.services.list.data.NewServiceTabRepository;
import br.com.xpinc.stock.services.list.data.NewServiceTabRepositoryImpl;
import br.com.xpinc.stock.services.list.data.NewServicesTabService;
import br.com.xpinc.stock.services.list.domain.BannerInteractor;
import br.com.xpinc.stock.services.list.domain.BannerInteractorImpl;
import br.com.xpinc.stock.services.list.domain.NewServicesTabAnalytics;
import br.com.xpinc.stock.services.list.domain.NewServicesTabAnalyticsImpl;
import br.com.xpinc.stock.services.list.domain.NewServicesTabInteractor;
import br.com.xpinc.stock.services.list.domain.NewServicesTabInteractorImpl;
import br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u000f\u0010\u0013J\u0017\u0010\u0007\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0014H'¢\u0006\u0004\b\u0007\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0017H'¢\u0006\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/services/list/di/StockServicesModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalyticsImpl;", "p0", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalytics;", "ColorUtils", "(Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalyticsImpl;)Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalytics;", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabInteractorImpl;", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabInteractor;", "FlutterError", "(Lbr/com/xpinc/stock/services/list/domain/NewServicesTabInteractorImpl;)Lbr/com/xpinc/stock/services/list/domain/NewServicesTabInteractor;", "Lbr/com/xpinc/stock/services/list/data/NewServiceTabRepositoryImpl;", "Lbr/com/xpinc/stock/services/list/data/NewServiceTabRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/services/list/data/NewServiceTabRepositoryImpl;)Lbr/com/xpinc/stock/services/list/data/NewServiceTabRepository;", "Lbr/com/xpinc/stock/services/list/data/BannerRepositoryImpl;", "Lbr/com/xpinc/stock/services/list/data/BannerRepository;", "(Lbr/com/xpinc/stock/services/list/data/BannerRepositoryImpl;)Lbr/com/xpinc/stock/services/list/data/BannerRepository;", "Lbr/com/xpinc/stock/services/list/domain/BannerInteractorImpl;", "Lbr/com/xpinc/stock/services/list/domain/BannerInteractor;", "(Lbr/com/xpinc/stock/services/list/domain/BannerInteractorImpl;)Lbr/com/xpinc/stock/services/list/domain/BannerInteractor;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabViewModel;", "Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockServicesModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract BannerInteractor ColorUtils(BannerInteractorImpl p0);

    @Binds
    public abstract NewServicesTabAnalytics ColorUtils(NewServicesTabAnalyticsImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtilsCompanion(NewServicesTabViewModel p0);

    @Binds
    public abstract NewServicesTabInteractor FlutterError(NewServicesTabInteractorImpl p0);

    @Binds
    public abstract BannerRepository IsEnabledMessageCompanion(BannerRepositoryImpl p0);

    @Binds
    public abstract NewServiceTabRepository IsEnabledMessageCompanion(NewServiceTabRepositoryImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/services/list/di/StockServicesModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/services/list/data/NewServicesTabService;", "ColorUtilsCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/services/list/data/NewServicesTabService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final NewServicesTabService ColorUtilsCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 91;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(NewServicesTabService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            NewServicesTabService newServicesTabService = (NewServicesTabService) objIsEnabledMessage;
            int i4 = ColorUtilsCompanion + 81;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return newServicesTabService;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final NewServicesTabService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.ColorUtilsCompanion(retrofit);
        }
        companion.ColorUtilsCompanion(retrofit);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
