package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.BusinessDayValidation;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.BusinessDayValidationVO;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueViewModel$useTodayAsFallback$1 extends FunctionReferenceImpl implements Function1<BusinessDayValidation, BusinessDayValidationVO> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final BusinessDayValidationVO ColorUtils(BusinessDayValidation businessDayValidation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(businessDayValidation, "");
        BusinessDayValidationVO businessDayValidationVOFlutterError = ((IStepInputTransferenceValueUIModel) this.receiver).FlutterError(businessDayValidation);
        int i4 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return businessDayValidationVOFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ BusinessDayValidationVO invoke(BusinessDayValidation businessDayValidation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i2 % 128;
        BusinessDayValidation businessDayValidation2 = businessDayValidation;
        if (i2 % 2 != 0) {
            ColorUtils(businessDayValidation2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        BusinessDayValidationVO businessDayValidationVOColorUtils = ColorUtils(businessDayValidation2);
        int i3 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 96 / 0;
        }
        return businessDayValidationVOColorUtils;
    }

    StepInputTransferenceValueViewModel$useTodayAsFallback$1(Object obj) {
        super(1, obj, IStepInputTransferenceValueUIModel.class, "FlutterError", "FlutterError(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/BusinessDayValidation;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;", 0);
    }
}
