package br.com.xpinc.finance.activation.advertisement.data.repository;

import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountWaitListFeedback;
import br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist.model.DigitalAccountWaitListFeedbackDTO;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountWaitListRepository$insertAccountInWaitList$2 extends FunctionReferenceImpl implements Function1<DigitalAccountWaitListFeedbackDTO, DigitalAccountWaitListFeedback> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public final DigitalAccountWaitListFeedback ColorUtils(DigitalAccountWaitListFeedbackDTO digitalAccountWaitListFeedbackDTO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountWaitListFeedbackDTO, "");
        DigitalAccountWaitListFeedback digitalAccountWaitListFeedback = (DigitalAccountWaitListFeedback) ((IMapper) this.receiver).IsEnabledMessageCompanion(digitalAccountWaitListFeedbackDTO);
        int i4 = IsEnabledMessageCompanion + 29;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return digitalAccountWaitListFeedback;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ DigitalAccountWaitListFeedback invoke(DigitalAccountWaitListFeedbackDTO digitalAccountWaitListFeedbackDTO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtils = i2 % 128;
        DigitalAccountWaitListFeedbackDTO digitalAccountWaitListFeedbackDTO2 = digitalAccountWaitListFeedbackDTO;
        if (i2 % 2 != 0) {
            return ColorUtils(digitalAccountWaitListFeedbackDTO2);
        }
        ColorUtils(digitalAccountWaitListFeedbackDTO2);
        throw null;
    }

    DigitalAccountWaitListRepository$insertAccountInWaitList$2(Object obj) {
        super(1, obj, IMapper.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }
}
