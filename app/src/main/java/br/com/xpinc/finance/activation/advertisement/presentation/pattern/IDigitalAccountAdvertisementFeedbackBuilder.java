package br.com.xpinc.finance.activation.advertisement.presentation.pattern;

import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountBanner;
import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0004\u001a\u00020\u0000H&¢\u0006\u0004\b\u0004\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0000H&¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0000H&¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0000H&¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0000H&¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/pattern/IDigitalAccountAdvertisementFeedbackBuilder;", "", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback;", "p0", "FlutterError", "(Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback;)Lbr/com/xpinc/finance/activation/advertisement/presentation/pattern/IDigitalAccountAdvertisementFeedbackBuilder;", "()Lbr/com/xpinc/finance/activation/advertisement/presentation/pattern/IDigitalAccountAdvertisementFeedbackBuilder;", "Messages_gKt", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessage", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$Res;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$Res;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IDigitalAccountAdvertisementFeedbackBuilder {
    IDigitalAccountAdvertisementFeedbackBuilder ColorUtils();

    IDigitalAccountAdvertisementFeedbackBuilder ColorUtilsCompanion();

    IDigitalAccountAdvertisementFeedbackBuilder FlutterError();

    IDigitalAccountAdvertisementFeedbackBuilder FlutterError(DigitalAccountBanner.Feedback p0);

    IDigitalAccountAdvertisementFeedbackBuilder IsEnabledMessage();

    FeedbackVO.Res IsEnabledMessageCompanion();

    IDigitalAccountAdvertisementFeedbackBuilder Messages_gKt();
}
