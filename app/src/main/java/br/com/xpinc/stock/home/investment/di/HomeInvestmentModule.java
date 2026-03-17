package br.com.xpinc.stock.home.investment.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.home.investment.data.InvestmentRepository;
import br.com.xpinc.stock.home.investment.data.InvestmentRepositoryImpl;
import br.com.xpinc.stock.home.investment.data.InvestmentService;
import br.com.xpinc.stock.home.investment.domain.InvestmentAnalytics;
import br.com.xpinc.stock.home.investment.domain.InvestmentAnalyticsImpl;
import br.com.xpinc.stock.home.investment.domain.InvestmentInteractor;
import br.com.xpinc.stock.home.investment.domain.InvestmentInteractorImpl;
import br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment;
import br.com.xpinc.stock.home.investment.presentation.viewmodel.InvestmentViewModel;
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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u000e\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0010H'¢\u0006\u0004\b\u000e\u0010\u0012J\u0017\u0010\n\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0013H'¢\u0006\u0004\b\n\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/home/investment/di/HomeInvestmentModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/home/investment/presentation/view/InvestmentFragment;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/home/investment/presentation/view/InvestmentFragment;", "Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/home/investment/presentation/viewmodel/InvestmentViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/home/investment/domain/InvestmentInteractorImpl;", "Lbr/com/xpinc/stock/home/investment/domain/InvestmentInteractor;", "ColorUtils", "(Lbr/com/xpinc/stock/home/investment/domain/InvestmentInteractorImpl;)Lbr/com/xpinc/stock/home/investment/domain/InvestmentInteractor;", "Lbr/com/xpinc/stock/home/investment/domain/InvestmentAnalyticsImpl;", "Lbr/com/xpinc/stock/home/investment/domain/InvestmentAnalytics;", "(Lbr/com/xpinc/stock/home/investment/domain/InvestmentAnalyticsImpl;)Lbr/com/xpinc/stock/home/investment/domain/InvestmentAnalytics;", "Lbr/com/xpinc/stock/home/investment/data/InvestmentRepositoryImpl;", "Lbr/com/xpinc/stock/home/investment/data/InvestmentRepository;", "(Lbr/com/xpinc/stock/home/investment/data/InvestmentRepositoryImpl;)Lbr/com/xpinc/stock/home/investment/data/InvestmentRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class HomeInvestmentModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract InvestmentAnalytics ColorUtils(InvestmentAnalyticsImpl p0);

    @Binds
    public abstract InvestmentInteractor ColorUtils(InvestmentInteractorImpl p0);

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel ColorUtilsCompanion(InvestmentViewModel p0);

    @Binds
    public abstract InvestmentRepository ColorUtilsCompanion(InvestmentRepositoryImpl p0);

    @ContributesAndroidInjector
    public abstract InvestmentFragment IsEnabledMessageCompanion();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/home/investment/di/HomeInvestmentModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/home/investment/data/InvestmentService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/home/investment/data/InvestmentService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final InvestmentService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 37;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(InvestmentService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            InvestmentService investmentService = (InvestmentService) objIsEnabledMessage;
            int i4 = ColorUtilsCompanion + 75;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return investmentService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final InvestmentService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            INSTANCE.FlutterError(retrofit);
            obj.hashCode();
            throw null;
        }
        InvestmentService investmentServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i3 = IsEnabledMessageCompanion + 55;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return investmentServiceFlutterError;
        }
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 101;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 66 / 0;
        }
    }
}
