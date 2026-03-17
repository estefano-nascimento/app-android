package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.BusinessDayValidation;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.BusinessDayValidationVO;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueViewModel$onDateSelected$2 extends FunctionReferenceImpl implements Function1<BusinessDayValidation, BusinessDayValidationVO> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public final BusinessDayValidationVO IsEnabledMessageCompanion(BusinessDayValidation businessDayValidation) {
        BusinessDayValidationVO businessDayValidationVOFlutterError;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(businessDayValidation, "");
            businessDayValidationVOFlutterError = ((IStepInputTransferenceValueUIModel) this.receiver).FlutterError(businessDayValidation);
            int i3 = 99 / 0;
        } else {
            Intrinsics.checkNotNullParameter(businessDayValidation, "");
            businessDayValidationVOFlutterError = ((IStepInputTransferenceValueUIModel) this.receiver).FlutterError(businessDayValidation);
        }
        int i4 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return businessDayValidationVOFlutterError;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ BusinessDayValidationVO invoke(BusinessDayValidation businessDayValidation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BusinessDayValidationVO businessDayValidationVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(businessDayValidation);
        int i4 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return businessDayValidationVOIsEnabledMessageCompanion;
        }
        throw null;
    }

    StepInputTransferenceValueViewModel$onDateSelected$2(Object obj) {
        super(1, obj, IStepInputTransferenceValueUIModel.class, "FlutterError", "FlutterError(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/BusinessDayValidation;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;", 0);
    }
}
