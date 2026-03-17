package br.com.xpinc.finance.transference.ted.presentation;

import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TransferenceUsingAgencyAndAccountActivity$setupObservers$3 extends FunctionReferenceImpl implements Function1<FeedbackVO.Values, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    public final void IsEnabledMessage(FeedbackVO.Values values) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(values, "");
            TransferenceUsingAgencyAndAccountActivity.IsEnabledMessageCompanion((TransferenceUsingAgencyAndAccountActivity) this.receiver, values);
            int i3 = 38 / 0;
        } else {
            Intrinsics.checkNotNullParameter(values, "");
            TransferenceUsingAgencyAndAccountActivity.IsEnabledMessageCompanion((TransferenceUsingAgencyAndAccountActivity) this.receiver, values);
        }
        int i4 = FlutterError + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(FeedbackVO.Values values) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(values);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return unit;
        }
        throw null;
    }

    TransferenceUsingAgencyAndAccountActivity$setupObservers$3(Object obj) {
        super(1, obj, TransferenceUsingAgencyAndAccountActivity.class, "ColorUtils", "ColorUtils(Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$Values;)V", 0);
    }
}
