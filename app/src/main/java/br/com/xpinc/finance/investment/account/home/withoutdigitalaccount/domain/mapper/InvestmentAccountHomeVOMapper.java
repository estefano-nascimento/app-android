package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.mapper;

import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.R;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.Banner;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.DigitalAccountAdvertisementType;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountData;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountFutureWithdrawal;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountHomeBanner;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountPortfolio;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeVO;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern.IAssistanceFactory;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern.IShortcutFactory;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutItem;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.soma.sheetaction.ActionCellView;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/mapper/InvestmentAccountHomeVOMapper;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/mapper/IInvestmentAccountHomeVOMapper;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/pattern/IShortcutFactory;", "p0", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/pattern/IAssistanceFactory;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureWithdrawal;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "p2", "<init>", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/pattern/IShortcutFactory;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/pattern/IAssistanceFactory;Lbr/com/xpinc/financecomponenents/patterns/IMapper;)V", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountData;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountHomeBanner;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType;", "p3", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountData;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountHomeBanner;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeVO;", "FlutterError", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/pattern/IShortcutFactory;", "IsEnabledMessage", "ColorUtils", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/pattern/IAssistanceFactory;", "ColorUtilsCompanion", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeVOMapper implements IInvestmentAccountHomeVOMapper {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IAssistanceFactory ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IMapper<InvestmentAccountFutureWithdrawal, FutureWithdrawalVO> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IShortcutFactory IsEnabledMessage;

    @Inject
    public InvestmentAccountHomeVOMapper(IShortcutFactory iShortcutFactory, IAssistanceFactory iAssistanceFactory, IMapper<InvestmentAccountFutureWithdrawal, FutureWithdrawalVO> iMapper) {
        Intrinsics.checkNotNullParameter(iShortcutFactory, "");
        Intrinsics.checkNotNullParameter(iAssistanceFactory, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.IsEnabledMessage = iShortcutFactory;
        this.ColorUtilsCompanion = iAssistanceFactory;
        this.FlutterError = iMapper;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.mapper.IInvestmentAccountHomeVOMapper
    public final InvestmentHomeVO IsEnabledMessageCompanion(InvestmentAccountData p0, InvestmentAccountPortfolio p1, InvestmentAccountHomeBanner p2, DigitalAccountAdvertisementType p3) {
        boolean z;
        boolean z2;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        boolean z3 = true;
        if ((!p0.getShowDigitalAccountOffer()) || !Intrinsics.areEqual(p3, DigitalAccountAdvertisementType.Banner.INSTANCE)) {
            z = false;
        } else {
            int i2 = IsEnabledMessageCompanion + 99;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        }
        if (p0.getShowDigitalAccountOffer() && Intrinsics.areEqual(p3, DigitalAccountAdvertisementType.Shortcut.INSTANCE)) {
            int i4 = IsEnabledMessage + 89;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            z2 = true;
        } else {
            int i6 = IsEnabledMessage + 61;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            z2 = false;
        }
        String branch = p0.getBranch();
        String bankAccount = p0.getBankAccount();
        String bank = p0.getBank();
        IShortcutFactory iShortcutFactory = this.IsEnabledMessage;
        p0.isEligibleForDebitCard();
        List<ShortcutItem> listFlutterError = iShortcutFactory.FlutterError(z2);
        List<ActionCellView.ActionViewVO<?>> listColorUtils = this.ColorUtilsCompanion.ColorUtils();
        boolean showDigitalAccountOffer = p0.getShowDigitalAccountOffer();
        boolean zIsEligibleForDebitCard = p0.isEligibleForDebitCard();
        FutureWithdrawalVO futureWithdrawalVOIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(p0.getFutureWithdrawal());
        int i8 = R.string.ArtificialStackFrames;
        if (p2 != InvestmentAccountHomeBanner.OfferAwaitingList && p2 != InvestmentAccountHomeBanner.AlreadyInAwaitingList) {
            int i9 = IsEnabledMessage + 121;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            z3 = false;
        }
        return new InvestmentHomeVO(branch, bankAccount, bank, listFlutterError, listColorUtils, showDigitalAccountOffer, zIsEligibleForDebitCard, p3, futureWithdrawalVOIsEnabledMessageCompanion, i8, new Banner(z, z3, p2), p1);
    }
}
