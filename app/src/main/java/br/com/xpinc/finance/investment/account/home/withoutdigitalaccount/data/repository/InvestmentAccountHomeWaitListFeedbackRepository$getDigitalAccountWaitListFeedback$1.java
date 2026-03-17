package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository;

import br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist.model.DigitalAccountWaitListFeedbackDTO;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.DigitalAccountWaitListFeedback;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomeWaitListFeedbackRepository$getDigitalAccountWaitListFeedback$1 extends FunctionReferenceImpl implements Function1<DigitalAccountWaitListFeedbackDTO, DigitalAccountWaitListFeedback> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public final DigitalAccountWaitListFeedback IsEnabledMessageCompanion(DigitalAccountWaitListFeedbackDTO digitalAccountWaitListFeedbackDTO) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountWaitListFeedbackDTO, "");
            return (DigitalAccountWaitListFeedback) ((IMapper) this.receiver).IsEnabledMessageCompanion(digitalAccountWaitListFeedbackDTO);
        }
        Intrinsics.checkNotNullParameter(digitalAccountWaitListFeedbackDTO, "");
        int i3 = 66 / 0;
        return (DigitalAccountWaitListFeedback) ((IMapper) this.receiver).IsEnabledMessageCompanion(digitalAccountWaitListFeedbackDTO);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ DigitalAccountWaitListFeedback invoke(DigitalAccountWaitListFeedbackDTO digitalAccountWaitListFeedbackDTO) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        DigitalAccountWaitListFeedbackDTO digitalAccountWaitListFeedbackDTO2 = digitalAccountWaitListFeedbackDTO;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(digitalAccountWaitListFeedbackDTO2);
        }
        IsEnabledMessageCompanion(digitalAccountWaitListFeedbackDTO2);
        throw null;
    }

    InvestmentAccountHomeWaitListFeedbackRepository$getDigitalAccountWaitListFeedback$1(Object obj) {
        super(1, obj, IMapper.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }
}
