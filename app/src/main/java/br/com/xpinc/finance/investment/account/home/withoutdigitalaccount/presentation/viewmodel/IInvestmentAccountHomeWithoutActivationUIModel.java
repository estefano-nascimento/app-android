package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel;

import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.Banner;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.DigitalAccountWaitListFeedback;
import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import com.xpinc.soma.banners.image.model.SomaBannerImageResVO;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0003\u0010\u0007J\u0017\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\bH&¢\u0006\u0004\b\u0003\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/viewmodel/IInvestmentAccountHomeWithoutActivationUIModel;", "", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "FlutterError", "()Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountWaitListFeedback;", "p0", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountWaitListFeedback;)Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/Banner;", "Lcom/xpinc/soma/banners/image/model/SomaBannerImageResVO;", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/Banner;)Lcom/xpinc/soma/banners/image/model/SomaBannerImageResVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IInvestmentAccountHomeWithoutActivationUIModel {
    FeedbackVO FlutterError();

    FeedbackVO FlutterError(DigitalAccountWaitListFeedback p0);

    SomaBannerImageResVO FlutterError(Banner p0);
}
