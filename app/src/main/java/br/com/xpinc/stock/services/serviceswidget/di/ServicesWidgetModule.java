package br.com.xpinc.stock.services.serviceswidget.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.network.di.qualifiers.CommonsRetrofitBrandApiGee;
import br.com.xpinc.stock.services.serviceswidget.data.ServicesWidgetRepository;
import br.com.xpinc.stock.services.serviceswidget.data.ServicesWidgetRepositoryImpl;
import br.com.xpinc.stock.services.serviceswidget.data.ServicesWidgetService;
import br.com.xpinc.stock.services.serviceswidget.domain.ServicesWidgetAnalytics;
import br.com.xpinc.stock.services.serviceswidget.domain.ServicesWidgetAnalyticsImpl;
import br.com.xpinc.stock.services.serviceswidget.domain.ServicesWidgetInteractor;
import br.com.xpinc.stock.services.serviceswidget.domain.ServicesWidgetInteractorImpl;
import br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment;
import br.com.xpinc.stock.services.serviceswidget.presentation.viewmodel.ServicesWidgetViewModel;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0005\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0014H'¢\u0006\u0004\b\u0005\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/di/ServicesWidgetModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/ServicesWidgetFragment;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/ServicesWidgetFragment;", "Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetAnalyticsImpl;", "p0", "Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetAnalytics;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetAnalyticsImpl;)Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetAnalytics;", "Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetInteractorImpl;", "Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetInteractor;", "ColorUtils", "(Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetInteractorImpl;)Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetInteractor;", "Lbr/com/xpinc/stock/services/serviceswidget/data/ServicesWidgetRepositoryImpl;", "Lbr/com/xpinc/stock/services/serviceswidget/data/ServicesWidgetRepository;", "FlutterError", "(Lbr/com/xpinc/stock/services/serviceswidget/data/ServicesWidgetRepositoryImpl;)Lbr/com/xpinc/stock/services/serviceswidget/data/ServicesWidgetRepository;", "Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ServicesWidgetViewModel;", "Landroidx/lifecycle/ViewModel;", "(Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ServicesWidgetViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class ServicesWidgetModule {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract ServicesWidgetInteractor ColorUtils(ServicesWidgetInteractorImpl p0);

    @Binds
    public abstract ServicesWidgetRepository FlutterError(ServicesWidgetRepositoryImpl p0);

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel IsEnabledMessage(ServicesWidgetViewModel p0);

    @ContributesAndroidInjector
    public abstract ServicesWidgetFragment IsEnabledMessage();

    @Binds
    public abstract ServicesWidgetAnalytics IsEnabledMessageCompanion(ServicesWidgetAnalyticsImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/di/ServicesWidgetModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/services/serviceswidget/data/ServicesWidgetService;", "ColorUtils", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/services/serviceswidget/data/ServicesWidgetService;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ServicesWidgetService ColorUtils(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 33;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(ServicesWidgetService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(ServicesWidgetService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            ServicesWidgetService servicesWidgetService = (ServicesWidgetService) objIsEnabledMessage2;
            int i3 = ColorUtils + 93;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return servicesWidgetService;
        }

        @ApigeeServicesWidgetService
        @Provides
        @JvmStatic
        public final ServicesWidgetService IsEnabledMessage(@CommonsRetrofitBrandApiGee Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 49;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(ServicesWidgetService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            ServicesWidgetService servicesWidgetService = (ServicesWidgetService) objIsEnabledMessage;
            int i4 = ColorUtils + 13;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return servicesWidgetService;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final ServicesWidgetService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetService servicesWidgetServiceColorUtils = INSTANCE.ColorUtils(retrofit);
        int i4 = FlutterError + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return servicesWidgetServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @ApigeeServicesWidgetService
    @Provides
    @JvmStatic
    public static final ServicesWidgetService FlutterError(@CommonsRetrofitBrandApiGee Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetService servicesWidgetServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
        int i4 = FlutterError + 73;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
        return servicesWidgetServiceIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessageCompanion + 107;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
