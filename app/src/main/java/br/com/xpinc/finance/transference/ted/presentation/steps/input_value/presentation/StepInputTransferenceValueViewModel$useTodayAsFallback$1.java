package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.BusinessDayValidation;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.BusinessDayValidationVO;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueViewModel$useTodayAsFallback$1 extends FunctionReferenceImpl implements Function1<BusinessDayValidation, BusinessDayValidationVO> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final BusinessDayValidationVO IsEnabledMessage(BusinessDayValidation businessDayValidation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(businessDayValidation, "");
        BusinessDayValidationVO businessDayValidationVOColorUtils = ((IStepInputTransferenceValueUIModel) this.receiver).ColorUtils(businessDayValidation);
        int i4 = IsEnabledMessageCompanion + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return businessDayValidationVOColorUtils;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ BusinessDayValidationVO invoke(BusinessDayValidation businessDayValidation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        Object obj = null;
        BusinessDayValidation businessDayValidation2 = businessDayValidation;
        if (i2 % 2 != 0) {
            IsEnabledMessage(businessDayValidation2);
            throw null;
        }
        BusinessDayValidationVO businessDayValidationVOIsEnabledMessage = IsEnabledMessage(businessDayValidation2);
        int i3 = IsEnabledMessageCompanion + 1;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return businessDayValidationVOIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    StepInputTransferenceValueViewModel$useTodayAsFallback$1(Object obj) {
        super(1, obj, IStepInputTransferenceValueUIModel.class, "ColorUtils", "ColorUtils(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/BusinessDayValidation;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;", 0);
    }
}
