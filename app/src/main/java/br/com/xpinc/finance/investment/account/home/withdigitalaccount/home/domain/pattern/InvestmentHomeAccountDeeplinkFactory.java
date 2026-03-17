package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern;

import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountHomeDeeplink;
import br.com.xpinc.finance.navigations.deeplinks.faq.NeedHelpFaqDeeplink;
import br.com.xpinc.finance.navigations.deeplinks.home.BottomBarDeeplink;
import br.com.xpinc.finance.navigations.deeplinks.receipts.ReceiptListDeeplink;
import br.com.xpinc.finance.navigations.deeplinks.receipts.model.ReceiptOrigin;
import br.com.xpinc.finance.navigations.deeplinks.schedule.ScheduleListDeeplink;
import br.com.xpinc.finance.navigations.deeplinks.schedule.model.ScheduleOrigin;
import br.com.xpinc.financecomponenents.patterns.HomeDeeplink;
import br.com.xpinc.financecomponenents.patterns.IDeeplinkFactory;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/pattern/InvestmentHomeAccountDeeplinkFactory;", "Lbr/com/xpinc/financecomponenents/patterns/IDeeplinkFactory;", "", "p0", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "p1", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;)V", "Lbr/com/xpinc/financecomponenents/patterns/HomeDeeplink;", "ColorUtils", "(Lbr/com/xpinc/financecomponenents/patterns/HomeDeeplink;)Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentHomeAccountDeeplinkFactory implements IDeeplinkFactory {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IRunningAppStrategy ColorUtils;
    private final String IsEnabledMessageCompanion;

    @Inject
    public InvestmentHomeAccountDeeplinkFactory(String str, IRunningAppStrategy iRunningAppStrategy) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(iRunningAppStrategy, "");
        this.IsEnabledMessageCompanion = str;
        this.ColorUtils = iRunningAppStrategy;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IDeeplinkFactory
    public final String ColorUtils(HomeDeeplink p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 == InvestmentAccountHomeDeeplink.DIGITAL_ACCOUNT_BALANCE_WIDGET) {
            return new BottomBarDeeplink(this.IsEnabledMessageCompanion, this.ColorUtils.FlutterError()).ColorUtils();
        }
        if (p0 == InvestmentAccountHomeDeeplink.SHORTCUT) {
            throw new RuntimeException("Statement functionality has been removed from the application");
        }
        int i2 = ColorUtils + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (p0 == InvestmentAccountHomeDeeplink.SCHEDULINGS) {
            return new ScheduleListDeeplink(this.IsEnabledMessageCompanion, ScheduleOrigin.FROM_INVESTMENT_ACCOUNT.getValue()).IsEnabledMessageCompanion();
        }
        if (p0 == InvestmentAccountHomeDeeplink.RECEIPTS) {
            return new ReceiptListDeeplink(this.IsEnabledMessageCompanion, ReceiptOrigin.FROM_INVESTMENT_ACCOUNT.getValue()).FlutterError();
        }
        if (p0 != InvestmentAccountHomeDeeplink.NEED_HELP) {
            StringBuilder sb = new StringBuilder("Unknown name: ");
            sb.append(p0);
            throw new RuntimeException(sb.toString());
        }
        String strColorUtils = new NeedHelpFaqDeeplink(this.IsEnabledMessageCompanion, this.ColorUtils.WakelockPlusApiCompanion()).ColorUtils();
        int i4 = ColorUtils + 115;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }
}
