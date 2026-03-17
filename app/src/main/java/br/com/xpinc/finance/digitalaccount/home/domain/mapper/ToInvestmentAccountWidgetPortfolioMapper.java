package br.com.xpinc.finance.digitalaccount.home.domain.mapper;

import android.content.res.Resources;
import br.com.xpinc.finance.digitalaccount.R;
import br.com.xpinc.finance.digitalaccount.home.data.model.InvestmentAccountWidgetPortfolio;
import br.com.xpinc.finance.extensions.FinanceCurrencyExtKt;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.UserPortfolio;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/ToInvestmentAccountWidgetPortfolioMapper;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/IToInvestmentAccountWidgetPortfolioMapper;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;", "Lbr/com/xpinc/finance/digitalaccount/home/data/model/InvestmentAccountWidgetPortfolio;", "ColorUtils", "(Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;)Lbr/com/xpinc/finance/digitalaccount/home/data/model/InvestmentAccountWidgetPortfolio;", "IsEnabledMessage", "()Lbr/com/xpinc/finance/digitalaccount/home/data/model/InvestmentAccountWidgetPortfolio;", "", "", "IsEnabledMessageCompanion", "(D)Ljava/lang/String;", "FlutterError", "Landroid/content/res/Resources;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToInvestmentAccountWidgetPortfolioMapper implements IToInvestmentAccountWidgetPortfolioMapper {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Resources IsEnabledMessage;

    @Inject
    public ToInvestmentAccountWidgetPortfolioMapper(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.IsEnabledMessage = resources;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.mapper.IToInvestmentAccountWidgetPortfolioMapper
    public final InvestmentAccountWidgetPortfolio ColorUtils(UserPortfolio p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String string = this.IsEnabledMessage.getString(R.string.INotificationSideChannelDefault);
        Intrinsics.checkNotNullExpressionValue(string, "");
        InvestmentAccountWidgetPortfolio investmentAccountWidgetPortfolio = new InvestmentAccountWidgetPortfolio(string, FinanceCurrencyExtKt.FlutterError(p0.getBalance()), IsEnabledMessageCompanion(p0.getBalance()));
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentAccountWidgetPortfolio;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.mapper.IToInvestmentAccountWidgetPortfolioMapper
    public final InvestmentAccountWidgetPortfolio IsEnabledMessage() {
        int i = 2 % 2;
        String string = this.IsEnabledMessage.getString(R.string.INotificationSideChannel);
        Intrinsics.checkNotNullExpressionValue(string, "");
        InvestmentAccountWidgetPortfolio investmentAccountWidgetPortfolio = new InvestmentAccountWidgetPortfolio(string, null, null);
        int i2 = ColorUtils + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountWidgetPortfolio;
    }

    private static String IsEnabledMessageCompanion(double p0) {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0 ? p0 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : p0 < 1.0d) {
            str = "- R$ ";
        } else {
            int i4 = i2 + 71;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 19 / 0;
            }
            str = "R$ ";
        }
        return StringsKt.trim((CharSequence) str).toString();
    }
}
