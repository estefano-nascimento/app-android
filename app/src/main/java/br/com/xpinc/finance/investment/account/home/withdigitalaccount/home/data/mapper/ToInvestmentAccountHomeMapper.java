package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.data.mapper;

import android.content.res.Resources;
import br.com.xpinc.finance.extensions.FinanceCurrencyExtKt;
import br.com.xpinc.finance.investment.account.home.R;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountPortfolio;
import br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.UserPortfolio;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00102\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/data/mapper/ToInvestmentAccountHomeMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountPortfolio;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "FlutterError", "(Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;)Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountPortfolio;", "", "", "ColorUtilsCompanion", "(D)Ljava/lang/String;", "IsEnabledMessage", "Landroid/content/res/Resources;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToInvestmentAccountHomeMapper implements IMapper<UserPortfolio, InvestmentAccountPortfolio> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Resources ColorUtilsCompanion;

    @Inject
    public ToInvestmentAccountHomeMapper(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.ColorUtilsCompanion = resources;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ InvestmentAccountPortfolio IsEnabledMessageCompanion(UserPortfolio userPortfolio) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountPortfolio investmentAccountPortfolioFlutterError = FlutterError(userPortfolio);
        int i4 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountPortfolioFlutterError;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/data/mapper/ToInvestmentAccountHomeMapper$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private InvestmentAccountPortfolio FlutterError(UserPortfolio p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String[] stringArray = this.ColorUtilsCompanion.getStringArray(R.array.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(stringArray, "");
        String strFlutterError = FinanceCurrencyExtKt.FlutterError(p0.getBalance());
        String strColorUtilsCompanion = ColorUtilsCompanion(p0.getBalance());
        String strFlutterError2 = FinanceCurrencyExtKt.FlutterError(p0.getTotalBankPostings());
        String strColorUtilsCompanion2 = ColorUtilsCompanion(p0.getTotalBankPostings());
        String str = stringArray[0];
        Intrinsics.checkNotNullExpressionValue(str, "");
        FutureStatementValue futureStatementValue = new FutureStatementValue(str, FinanceCurrencyExtKt.IsEnabledMessage(p0.getPendingRedemptionAmount(), null, null, 3));
        String str2 = stringArray[1];
        Intrinsics.checkNotNullExpressionValue(str2, "");
        FutureStatementValue futureStatementValue2 = new FutureStatementValue(str2, FinanceCurrencyExtKt.IsEnabledMessage(p0.getSettlementTermValue(), null, null, 3));
        String str3 = stringArray[2];
        Intrinsics.checkNotNullExpressionValue(str3, "");
        FutureStatementValue futureStatementValue3 = new FutureStatementValue(str3, FinanceCurrencyExtKt.IsEnabledMessage(p0.getOtherPostings(), null, null, 3));
        String str4 = stringArray[3];
        Intrinsics.checkNotNullExpressionValue(str4, "");
        InvestmentAccountPortfolio investmentAccountPortfolio = new InvestmentAccountPortfolio(strFlutterError, strColorUtilsCompanion, strFlutterError2, strColorUtilsCompanion2, futureStatementValue, futureStatementValue2, futureStatementValue3, new FutureStatementValue(str4, FinanceCurrencyExtKt.IsEnabledMessage(p0.getWarrantyValue(), null, null, 3)));
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentAccountPortfolio;
        }
        throw null;
    }

    private static String ColorUtilsCompanion(double p0) {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0 ? p0 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : p0 < 1.0d) {
            int i4 = i2 + 97;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            str = "- R$ ";
        } else {
            str = "R$ ";
        }
        String string = StringsKt.trim((CharSequence) str).toString();
        int i6 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return string;
    }

    static {
        int i = FlutterError + 7;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            int i2 = 2 / 0;
        }
    }
}
