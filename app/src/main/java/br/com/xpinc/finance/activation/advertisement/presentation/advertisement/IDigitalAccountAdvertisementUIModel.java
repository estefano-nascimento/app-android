package br.com.xpinc.finance.activation.advertisement.presentation.advertisement;

import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountBanner;
import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountWaitListFeedback;
import br.com.xpinc.finance.activation.advertisement.presentation.model.PageVO;
import br.com.xpinc.finance.navigations.deeplinks.faq.FaqDeeplink;
import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\tH&¢\u0006\u0004\b\u0007\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000eH&¢\u0006\u0004\b\u0005\u0010\u0010J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u000fH&¢\u0006\u0004\b\u0007\u0010\u0015"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/advertisement/IDigitalAccountAdvertisementUIModel;", "", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountWaitListFeedback;", "p0", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "ColorUtils", "(Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountWaitListFeedback;)Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "IsEnabledMessage", "()Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback;", "(Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback;)Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "Lbr/com/xpinc/finance/navigations/deeplinks/faq/FaqDeeplink;", "FlutterError", "()Lbr/com/xpinc/finance/navigations/deeplinks/faq/FaqDeeplink;", "", "", "(Z)I", "", "Lbr/com/xpinc/finance/activation/advertisement/presentation/model/PageVO;", "IsEnabledMessageCompanion", "()Ljava/util/List;", "(I)Lbr/com/xpinc/finance/activation/advertisement/presentation/model/PageVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IDigitalAccountAdvertisementUIModel {
    int ColorUtils(boolean p0);

    FeedbackVO ColorUtils(DigitalAccountWaitListFeedback p0);

    FaqDeeplink FlutterError();

    PageVO IsEnabledMessage(int p0);

    FeedbackVO IsEnabledMessage();

    FeedbackVO IsEnabledMessage(DigitalAccountBanner.Feedback p0);

    List<PageVO> IsEnabledMessageCompanion();
}
