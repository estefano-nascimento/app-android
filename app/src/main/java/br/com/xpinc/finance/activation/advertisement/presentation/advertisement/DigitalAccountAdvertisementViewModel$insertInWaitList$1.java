package br.com.xpinc.finance.activation.advertisement.presentation.advertisement;

import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountWaitListFeedback;
import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountAdvertisementViewModel$insertInWaitList$1 extends FunctionReferenceImpl implements Function1<DigitalAccountWaitListFeedback, FeedbackVO> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public final FeedbackVO ColorUtilsCompanion(DigitalAccountWaitListFeedback digitalAccountWaitListFeedback) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountWaitListFeedback, "");
        FeedbackVO feedbackVOColorUtils = ((IDigitalAccountAdvertisementUIModel) this.receiver).ColorUtils(digitalAccountWaitListFeedback);
        int i4 = FlutterError + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return feedbackVOColorUtils;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ FeedbackVO invoke(DigitalAccountWaitListFeedback digitalAccountWaitListFeedback) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        DigitalAccountWaitListFeedback digitalAccountWaitListFeedback2 = digitalAccountWaitListFeedback;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(digitalAccountWaitListFeedback2);
            throw null;
        }
        FeedbackVO feedbackVOColorUtilsCompanion = ColorUtilsCompanion(digitalAccountWaitListFeedback2);
        int i3 = ColorUtils + 23;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return feedbackVOColorUtilsCompanion;
    }

    DigitalAccountAdvertisementViewModel$insertInWaitList$1(Object obj) {
        super(1, obj, IDigitalAccountAdvertisementUIModel.class, "ColorUtils", "ColorUtils(Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountWaitListFeedback;)Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", 0);
    }
}
