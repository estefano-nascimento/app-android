package br.com.xpinc.finance.activation.termsandcondition.presentation;

import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndCondition;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermAndConditionListElementVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountTermsAndConditionsViewModel$getTermsAndConditions$1 extends FunctionReferenceImpl implements Function1<List<? extends TermAndCondition>, List<? extends TermAndConditionListElementVO>> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public final List<TermAndConditionListElementVO> ColorUtilsCompanion(List<TermAndCondition> list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(list, "");
            return ((IDigitalAccountTermsAndConditionsUIModel) this.receiver).ColorUtilsCompanion(list);
        }
        Intrinsics.checkNotNullParameter(list, "");
        ((IDigitalAccountTermsAndConditionsUIModel) this.receiver).ColorUtilsCompanion(list);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ List<? extends TermAndConditionListElementVO> invoke(List<? extends TermAndCondition> list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<TermAndConditionListElementVO> listColorUtilsCompanion = ColorUtilsCompanion(list);
        int i4 = ColorUtils + 21;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return listColorUtilsCompanion;
    }

    DigitalAccountTermsAndConditionsViewModel$getTermsAndConditions$1(Object obj) {
        super(1, obj, IDigitalAccountTermsAndConditionsUIModel.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Ljava/util/List;)Ljava/util/List;", 0);
    }
}
