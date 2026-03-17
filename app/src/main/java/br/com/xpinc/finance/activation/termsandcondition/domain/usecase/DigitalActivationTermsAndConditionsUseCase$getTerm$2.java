package br.com.xpinc.finance.activation.termsandcondition.domain.usecase;

import br.com.xpinc.finance.activation.service.model.cards.TermAndConditionContentResponse;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndConditionContent;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalActivationTermsAndConditionsUseCase$getTerm$2 extends FunctionReferenceImpl implements Function1<TermAndConditionContentResponse, TermAndConditionContent> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public final TermAndConditionContent IsEnabledMessageCompanion(TermAndConditionContentResponse termAndConditionContentResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(termAndConditionContentResponse, "");
        TermAndConditionContent termAndConditionContent = (TermAndConditionContent) ((IMapper) this.receiver).IsEnabledMessageCompanion(termAndConditionContentResponse);
        int i4 = FlutterError + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return termAndConditionContent;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ TermAndConditionContent invoke(TermAndConditionContentResponse termAndConditionContentResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TermAndConditionContent termAndConditionContentIsEnabledMessageCompanion = IsEnabledMessageCompanion(termAndConditionContentResponse);
        int i4 = ColorUtils + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 85 / 0;
        }
        return termAndConditionContentIsEnabledMessageCompanion;
    }

    DigitalActivationTermsAndConditionsUseCase$getTerm$2(Object obj) {
        super(1, obj, IMapper.class, "transform", "transform(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }
}
