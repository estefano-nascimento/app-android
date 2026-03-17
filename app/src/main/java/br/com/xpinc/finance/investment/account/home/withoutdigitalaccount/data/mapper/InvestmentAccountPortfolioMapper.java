package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.mapper;

import android.content.res.Resources;
import br.com.xpinc.finance.extensions.FinanceCurrencyExtKt;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.R;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountPortfolio;
import br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.UserPortfolio;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/mapper/InvestmentAccountPortfolioMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "FlutterError", "(Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;", "", "", "IsEnabledMessage", "(D)Ljava/lang/String;", "Landroid/content/res/Resources;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountPortfolioMapper implements IMapper<UserPortfolio, InvestmentAccountPortfolio> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Resources ColorUtils;

    @Inject
    public InvestmentAccountPortfolioMapper(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.ColorUtils = resources;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ InvestmentAccountPortfolio IsEnabledMessageCompanion(UserPortfolio userPortfolio) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        ColorUtils = i2 % 128;
        UserPortfolio userPortfolio2 = userPortfolio;
        if (i2 % 2 != 0) {
            return FlutterError(userPortfolio2);
        }
        FlutterError(userPortfolio2);
        throw null;
    }

    private InvestmentAccountPortfolio FlutterError(UserPortfolio p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String strFlutterError = FinanceCurrencyExtKt.FlutterError(p0.getBalance());
        String strIsEnabledMessage = IsEnabledMessage(p0.getBalance());
        String strFlutterError2 = FinanceCurrencyExtKt.FlutterError(p0.getTotalBankPostings());
        String strIsEnabledMessage2 = IsEnabledMessage(p0.getTotalBankPostings());
        String string = this.ColorUtils.getString(R.string.ICustomTabsCallback);
        Intrinsics.checkNotNullExpressionValue(string, "");
        FutureStatementValue futureStatementValue = new FutureStatementValue(string, FinanceCurrencyExtKt.IsEnabledMessage(p0.getPendingRedemptionAmount(), null, null, 3));
        String string2 = this.ColorUtils.getString(R.string.CoroutineDebuggingKt);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        FutureStatementValue futureStatementValue2 = new FutureStatementValue(string2, FinanceCurrencyExtKt.IsEnabledMessage(p0.getSettlementTermValue(), null, null, 3));
        String string3 = this.ColorUtils.getString(R.string._CREATION);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        FutureStatementValue futureStatementValue3 = new FutureStatementValue(string3, FinanceCurrencyExtKt.IsEnabledMessage(p0.getOtherPostings(), null, null, 3));
        String string4 = this.ColorUtils.getString(R.string.WakelockPlusApiCompanioncodec2);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        InvestmentAccountPortfolio investmentAccountPortfolio = new InvestmentAccountPortfolio(strFlutterError, strIsEnabledMessage, strFlutterError2, strIsEnabledMessage2, futureStatementValue, futureStatementValue2, futureStatementValue3, new FutureStatementValue(string4, FinanceCurrencyExtKt.IsEnabledMessage(p0.getWarrantyValue(), null, null, 3)));
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountPortfolio;
    }

    private static String IsEnabledMessage(double p0) {
        String str;
        int i = 2 % 2;
        if (p0 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            str = "R$ ";
            int i2 = ColorUtils + 17;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        } else {
            str = "- R$ ";
        }
        String string = StringsKt.trim((CharSequence) str).toString();
        int i4 = ColorUtilsCompanion + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }
}
