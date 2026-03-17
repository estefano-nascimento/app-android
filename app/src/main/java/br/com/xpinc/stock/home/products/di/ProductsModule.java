package br.com.xpinc.stock.home.products.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.network.di.qualifiers.CommonsRetrofitBrandApiGee;
import br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl;
import br.com.xpinc.stock.home.products.data.service.ProductsService;
import br.com.xpinc.stock.home.products.domain.analytics.ProductsAnalytics;
import br.com.xpinc.stock.home.products.domain.analytics.ProductsAnalyticsImpl;
import br.com.xpinc.stock.home.products.domain.interactor.ProductsInteractor;
import br.com.xpinc.stock.home.products.domain.interactor.ProductsInteractorImpl;
import br.com.xpinc.stock.home.products.domain.repository.ProductsRepository;
import br.com.xpinc.stock.home.products.presentation.view.ProductsFragment;
import br.com.xpinc.stock.home.products.presentation.viewmodel.ProductsViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.android.ContributesAndroidInjector;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0005\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u000fH'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0011\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0013H'¢\u0006\u0004\b\u0011\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/home/products/di/ProductsModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/home/products/presentation/view/ProductsFragment;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/home/products/presentation/view/ProductsFragment;", "Lbr/com/xpinc/stock/home/products/domain/analytics/ProductsAnalyticsImpl;", "p0", "Lbr/com/xpinc/stock/home/products/domain/analytics/ProductsAnalytics;", "(Lbr/com/xpinc/stock/home/products/domain/analytics/ProductsAnalyticsImpl;)Lbr/com/xpinc/stock/home/products/domain/analytics/ProductsAnalytics;", "Lbr/com/xpinc/stock/home/products/domain/interactor/ProductsInteractorImpl;", "Lbr/com/xpinc/stock/home/products/domain/interactor/ProductsInteractor;", "FlutterError", "(Lbr/com/xpinc/stock/home/products/domain/interactor/ProductsInteractorImpl;)Lbr/com/xpinc/stock/home/products/domain/interactor/ProductsInteractor;", "Lbr/com/xpinc/stock/home/products/data/repository/ProductsRepositoryImpl;", "Lbr/com/xpinc/stock/home/products/domain/repository/ProductsRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/home/products/data/repository/ProductsRepositoryImpl;)Lbr/com/xpinc/stock/home/products/domain/repository/ProductsRepository;", "Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ProductsViewModel;", "Landroidx/lifecycle/ViewModel;", "(Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ProductsViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class ProductsModule {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract ProductsAnalytics ColorUtilsCompanion(ProductsAnalyticsImpl p0);

    @ContributesAndroidInjector
    public abstract ProductsFragment ColorUtilsCompanion();

    @Binds
    public abstract ProductsInteractor FlutterError(ProductsInteractorImpl p0);

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel IsEnabledMessageCompanion(ProductsViewModel p0);

    @Binds
    public abstract ProductsRepository IsEnabledMessageCompanion(ProductsRepositoryImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/home/products/di/ProductsModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/home/products/data/service/ProductsService;", "IsEnabledMessage", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/home/products/data/service/ProductsService;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ProductsService IsEnabledMessage(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 31;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(ProductsService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(ProductsService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            ProductsService productsService = (ProductsService) objIsEnabledMessage2;
            int i3 = ColorUtils + 27;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return productsService;
        }

        @ApigeeProductsService
        @Provides
        @JvmStatic
        public final ProductsService ColorUtilsCompanion(@CommonsRetrofitBrandApiGee Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 67;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(ProductsService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            ProductsService productsService = (ProductsService) objIsEnabledMessage;
            int i4 = ColorUtils + 23;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return productsService;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final ProductsService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.IsEnabledMessage(retrofit);
        }
        companion.IsEnabledMessage(retrofit);
        throw null;
    }

    @ApigeeProductsService
    @Provides
    @JvmStatic
    public static final ProductsService ColorUtils(@CommonsRetrofitBrandApiGee Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ProductsService productsServiceColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(retrofit);
        int i4 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 89 / 0;
        }
        return productsServiceColorUtilsCompanion;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessageCompanion + 71;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
