package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.di.modules;

import android.net.Uri;
import androidx.view.ViewModel;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.data.IInvestmentAccountHomeRepository;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.data.InvestmentAccountHomeRepository;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.analytics.IInvestmentHomeAccountAnalytics;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.analytics.InvestmentHomeAccountAnalytics;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.IInvestmentAccountHomeInteractor;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.InvestmentAccountHomeInteractor;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern.IInvestmentAccountHomeSectionFactory;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern.InvestmentHomeAccountDeeplinkFactory;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern.ShowInvestmentHomeAccountDisclaimer;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeViewModel;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.pattern.InvestmentHomeSectionFactory;
import br.com.xpinc.finance.remoteconfig.account.investment.IInvestmentAccountFeatureToggle;
import br.com.xpinc.finance.remoteconfig.account.investment.InvestmentAccountFeatureToggle;
import br.com.xpinc.financecomponenents.patterns.EyeToggleCommand;
import br.com.xpinc.financecomponenents.patterns.IDeeplinkFactory;
import br.com.xpinc.financecomponenents.patterns.IEyeToggleCommand;
import br.com.xpinc.financecomponenents.patterns.IShowDisclaimerStrategy;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u000b\u0010\u0013J\u0017\u0010\u0007\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0014H'¢\u0006\u0004\b\u0007\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0017H'¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0019\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u001bH'¢\u0006\u0004\b\u0019\u0010\u001dJ\u0017\u0010\u000f\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u001eH'¢\u0006\u0004\b\u000f\u0010 J\u0017\u0010\u0019\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020!H'¢\u0006\u0004\b\u0019\u0010#"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/di/modules/InvestmentAccountHomeModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/interactor/InvestmentAccountHomeInteractor;", "p0", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/interactor/IInvestmentAccountHomeInteractor;", "FlutterError", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/interactor/InvestmentAccountHomeInteractor;)Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/interactor/IInvestmentAccountHomeInteractor;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/pattern/ShowInvestmentHomeAccountDisclaimer;", "Lbr/com/xpinc/financecomponenents/patterns/IShowDisclaimerStrategy;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/pattern/ShowInvestmentHomeAccountDisclaimer;)Lbr/com/xpinc/financecomponenents/patterns/IShowDisclaimerStrategy;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/data/InvestmentAccountHomeRepository;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/data/IInvestmentAccountHomeRepository;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/data/InvestmentAccountHomeRepository;)Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/data/IInvestmentAccountHomeRepository;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/pattern/InvestmentHomeAccountDeeplinkFactory;", "Lbr/com/xpinc/financecomponenents/patterns/IDeeplinkFactory;", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/pattern/InvestmentHomeAccountDeeplinkFactory;)Lbr/com/xpinc/financecomponenents/patterns/IDeeplinkFactory;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/pattern/InvestmentHomeSectionFactory;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/pattern/IInvestmentAccountHomeSectionFactory;", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/pattern/InvestmentHomeSectionFactory;)Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/pattern/IInvestmentAccountHomeSectionFactory;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/analytics/InvestmentHomeAccountAnalytics;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/analytics/IInvestmentHomeAccountAnalytics;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/analytics/InvestmentHomeAccountAnalytics;)Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/analytics/IInvestmentHomeAccountAnalytics;", "Lbr/com/xpinc/finance/remoteconfig/account/investment/InvestmentAccountFeatureToggle;", "Lbr/com/xpinc/finance/remoteconfig/account/investment/IInvestmentAccountFeatureToggle;", "(Lbr/com/xpinc/finance/remoteconfig/account/investment/InvestmentAccountFeatureToggle;)Lbr/com/xpinc/finance/remoteconfig/account/investment/IInvestmentAccountFeatureToggle;", "Lbr/com/xpinc/financecomponenents/patterns/EyeToggleCommand;", "Lbr/com/xpinc/financecomponenents/patterns/IEyeToggleCommand;", "(Lbr/com/xpinc/financecomponenents/patterns/EyeToggleCommand;)Lbr/com/xpinc/financecomponenents/patterns/IEyeToggleCommand;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/InvestmentAccountHomeViewModel;", "Landroidx/lifecycle/ViewModel;", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/InvestmentAccountHomeViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class InvestmentAccountHomeModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract IInvestmentAccountHomeRepository ColorUtilsCompanion(InvestmentAccountHomeRepository p0);

    @Binds
    public abstract IEyeToggleCommand ColorUtilsCompanion(EyeToggleCommand p0);

    @Binds
    public abstract IInvestmentAccountHomeInteractor FlutterError(InvestmentAccountHomeInteractor p0);

    @Binds
    public abstract IInvestmentAccountHomeSectionFactory FlutterError(InvestmentHomeSectionFactory p0);

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel IsEnabledMessage(InvestmentAccountHomeViewModel p0);

    @Binds
    public abstract IInvestmentHomeAccountAnalytics IsEnabledMessage(InvestmentHomeAccountAnalytics p0);

    @Binds
    public abstract IInvestmentAccountFeatureToggle IsEnabledMessage(InvestmentAccountFeatureToggle p0);

    @Binds
    public abstract IDeeplinkFactory IsEnabledMessageCompanion(InvestmentHomeAccountDeeplinkFactory p0);

    @Binds
    public abstract IShowDisclaimerStrategy IsEnabledMessageCompanion(ShowInvestmentHomeAccountDisclaimer p0);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/di/modules/InvestmentAccountHomeModule$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/IDeeplinkFactory;", "ColorUtilsCompanion", "(Ljava/lang/String;Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;)Lbr/com/xpinc/financecomponenents/patterns/IDeeplinkFactory;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/InvestmentAccountHomeActivity;", "", "FlutterError", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/InvestmentAccountHomeActivity;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final IDeeplinkFactory ColorUtilsCompanion(String p0, IRunningAppStrategy p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            InvestmentHomeAccountDeeplinkFactory investmentHomeAccountDeeplinkFactory = new InvestmentHomeAccountDeeplinkFactory(p0, p1);
            int i2 = FlutterError + 23;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return investmentHomeAccountDeeplinkFactory;
        }

        @Provides
        @JvmStatic
        public final boolean FlutterError(InvestmentAccountHomeActivity p0) {
            Uri data;
            int i = 2 % 2;
            int i2 = FlutterError + 57;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                data = p0.getIntent().getData();
                if (data == null) {
                    return true;
                }
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                data = p0.getIntent().getData();
                if (data == null) {
                    return false;
                }
            }
            int i3 = ColorUtilsCompanion + 77;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String queryParameter = data.getQueryParameter("is_coming_from_digital_account_home");
            if (queryParameter == null) {
                return false;
            }
            int i5 = ColorUtilsCompanion + 87;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            try {
                return Boolean.parseBoolean(queryParameter);
            } catch (Exception unused) {
                return false;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final IDeeplinkFactory IsEnabledMessage(String str, IRunningAppStrategy iRunningAppStrategy) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IDeeplinkFactory iDeeplinkFactoryColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(str, iRunningAppStrategy);
        int i4 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iDeeplinkFactoryColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final boolean ColorUtilsCompanion(InvestmentAccountHomeActivity investmentAccountHomeActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zFlutterError = INSTANCE.FlutterError(investmentAccountHomeActivity);
        int i4 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return zFlutterError;
    }

    static {
        int i = FlutterError + 49;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
