package br.com.xpinc.stock.home.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.home.data.HomeRepository;
import br.com.xpinc.stock.home.data.HomeRepositoryImpl;
import br.com.xpinc.stock.home.data.HomeService;
import br.com.xpinc.stock.home.domain.HomeInteractor;
import br.com.xpinc.stock.home.domain.HomeInteractorImpl;
import br.com.xpinc.stock.home.presentation.viewmodel.HomeViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u0007\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u0007\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/home/di/HomeModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/home/domain/HomeInteractorImpl;", "p0", "Lbr/com/xpinc/stock/home/domain/HomeInteractor;", "FlutterError", "(Lbr/com/xpinc/stock/home/domain/HomeInteractorImpl;)Lbr/com/xpinc/stock/home/domain/HomeInteractor;", "Lbr/com/xpinc/stock/home/data/HomeRepositoryImpl;", "Lbr/com/xpinc/stock/home/data/HomeRepository;", "(Lbr/com/xpinc/stock/home/data/HomeRepositoryImpl;)Lbr/com/xpinc/stock/home/data/HomeRepository;", "Lbr/com/xpinc/stock/home/presentation/viewmodel/HomeViewModel;", "Landroidx/lifecycle/ViewModel;", "(Lbr/com/xpinc/stock/home/presentation/viewmodel/HomeViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class HomeModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel FlutterError(HomeViewModel p0);

    @Binds
    public abstract HomeRepository FlutterError(HomeRepositoryImpl p0);

    @Binds
    public abstract HomeInteractor FlutterError(HomeInteractorImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/home/di/HomeModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/home/data/HomeService;", "ColorUtils", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/home/data/HomeService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final HomeService ColorUtils(Retrofit p0) {
            HomeService homeService;
            int i = 2 % 2;
            int i2 = FlutterError + 69;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(HomeService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                homeService = (HomeService) objIsEnabledMessage;
                int i3 = 68 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage2 = p0.IsEnabledMessage(HomeService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
                homeService = (HomeService) objIsEnabledMessage2;
            }
            int i4 = ColorUtilsCompanion + 75;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 71 / 0;
            }
            return homeService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final HomeService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        HomeService homeServiceColorUtils = INSTANCE.ColorUtils(retrofit);
        int i4 = ColorUtils + 9;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return homeServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 55;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
