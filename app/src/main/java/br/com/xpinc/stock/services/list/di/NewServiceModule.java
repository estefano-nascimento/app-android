package br.com.xpinc.stock.services.list.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepository;
import br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl;
import br.com.xpinc.stock.services.list.data.NewServicesTabService;
import br.com.xpinc.stock.services.list.domain.NewServicesTabAnalytics;
import br.com.xpinc.stock.services.list.domain.NewServicesTabAnalyticsImpl;
import br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractor;
import br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractorImpl;
import br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel;
import br.com.xpinc.stock.services.list.presentation.viewmodel.TermViewModel;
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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000b\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0007\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0014H'¢\u0006\u0004\b\u0007\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/services/list/di/NewServiceModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalyticsImpl;", "p0", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalytics;", "ColorUtils", "(Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalyticsImpl;)Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalytics;", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabLandingPageInteractorImpl;", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabLandingPageInteractor;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/services/list/domain/NewServicesTabLandingPageInteractorImpl;)Lbr/com/xpinc/stock/services/list/domain/NewServicesTabLandingPageInteractor;", "Lbr/com/xpinc/stock/services/list/data/NewServicesTabLandingPageRepositoryImpl;", "Lbr/com/xpinc/stock/services/list/data/NewServicesTabLandingPageRepository;", "(Lbr/com/xpinc/stock/services/list/data/NewServicesTabLandingPageRepositoryImpl;)Lbr/com/xpinc/stock/services/list/data/NewServicesTabLandingPageRepository;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabLandingPageViewModel;", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabLandingPageViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermViewModel;", "(Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class NewServiceModule {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtils(TermViewModel p0);

    @Binds
    public abstract NewServicesTabAnalytics ColorUtils(NewServicesTabAnalyticsImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel FlutterError(NewServicesTabLandingPageViewModel p0);

    @Binds
    public abstract NewServicesTabLandingPageRepository IsEnabledMessage(NewServicesTabLandingPageRepositoryImpl p0);

    @Binds
    public abstract NewServicesTabLandingPageInteractor IsEnabledMessage(NewServicesTabLandingPageInteractorImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/services/list/di/NewServiceModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/services/list/data/NewServicesTabService;", "ColorUtilsCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/services/list/data/NewServicesTabService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final NewServicesTabService ColorUtilsCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 103;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(NewServicesTabService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            NewServicesTabService newServicesTabService = (NewServicesTabService) objIsEnabledMessage;
            int i4 = ColorUtils + 25;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return newServicesTabService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final NewServicesTabService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabService newServicesTabServiceColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(retrofit);
        int i4 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return newServicesTabServiceColorUtilsCompanion;
    }

    static {
        int i = ColorUtilsCompanion + 93;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
