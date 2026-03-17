package br.com.xpinc.finance.transference.ted.presentation;

import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TransferenceUsingAgencyAndAccountActivity$setupObservers$4 extends FunctionReferenceImpl implements Function1<FeedbackVO, Unit> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public final void ColorUtils(FeedbackVO feedbackVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(feedbackVO, "");
            TransferenceUsingAgencyAndAccountActivity.ColorUtils((TransferenceUsingAgencyAndAccountActivity) this.receiver, feedbackVO);
        } else {
            Intrinsics.checkNotNullParameter(feedbackVO, "");
            TransferenceUsingAgencyAndAccountActivity.ColorUtils((TransferenceUsingAgencyAndAccountActivity) this.receiver, feedbackVO);
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(FeedbackVO feedbackVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(feedbackVO);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 9 / 0;
        }
        return unit;
    }

    TransferenceUsingAgencyAndAccountActivity$setupObservers$4(Object obj) {
        super(1, obj, TransferenceUsingAgencyAndAccountActivity.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;)V", 0);
    }
}
