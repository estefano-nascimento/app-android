package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.di;

import br.com.xpinc.deeplinkhandler.XpFinanceDeepLink;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern.InvestmentAccountDeeplinkMediator;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.deeplink.InvestmentAccountHomeDeeplink;
import br.com.xpinc.finance.investmentaccount.service.IInvestmentAccountRequestHandler;
import br.com.xpinc.finance.investmentaccount.service.InvestmentAccountRequestHandler;
import br.com.xpinc.finance.investmentaccount.service.api.InvestmentAccountService;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.navigation.finance.account.investments.IInvestmentAccountDeeplinkMediator;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.Reusable;
import dagger.android.ContributesAndroidInjector;
import dagger.multibindings.IntoSet;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ\u000f\u0010\u0007\u001a\u00020\fH!¢\u0006\u0004\b\u0007\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/di/InvestmentAccountHomeModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/pattern/InvestmentAccountDeeplinkMediator;", "p0", "Lbr/com/xpinc/mobile/commons/navigation/finance/account/investments/IInvestmentAccountDeeplinkMediator;", "ColorUtils", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/pattern/InvestmentAccountDeeplinkMediator;)Lbr/com/xpinc/mobile/commons/navigation/finance/account/investments/IInvestmentAccountDeeplinkMediator;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/deeplink/InvestmentAccountHomeDeeplink;", "Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/deeplink/InvestmentAccountHomeDeeplink;)Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/InvestmentAccountHomeActivity;", "()Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/InvestmentAccountHomeActivity;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class InvestmentAccountHomeModuleBuilder {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    @IntoSet
    public abstract XpFinanceDeepLink ColorUtils(InvestmentAccountHomeDeeplink p0);

    @ContributesAndroidInjector
    @ActivityScope
    public abstract InvestmentAccountHomeActivity ColorUtils();

    @Reusable
    @Binds
    public abstract IInvestmentAccountDeeplinkMediator ColorUtils(InvestmentAccountDeeplinkMediator p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/di/InvestmentAccountHomeModuleBuilder$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/finance/investmentaccount/service/IInvestmentAccountRequestHandler;", "IsEnabledMessageCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/finance/investmentaccount/service/IInvestmentAccountRequestHandler;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final IInvestmentAccountRequestHandler IsEnabledMessageCompanion(Retrofit p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(InvestmentAccountService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            InvestmentAccountRequestHandler investmentAccountRequestHandler = new InvestmentAccountRequestHandler((InvestmentAccountService) objIsEnabledMessage);
            int i2 = IsEnabledMessageCompanion + 93;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return investmentAccountRequestHandler;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final IInvestmentAccountRequestHandler FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.IsEnabledMessageCompanion(retrofit);
        }
        companion.IsEnabledMessageCompanion(retrofit);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 75;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
