package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.BusinessDayValidation;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.BusinessDayValidationVO;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueViewModel$onDateSelected$2 extends FunctionReferenceImpl implements Function1<BusinessDayValidation, BusinessDayValidationVO> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public final BusinessDayValidationVO FlutterError(BusinessDayValidation businessDayValidation) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(businessDayValidation, "");
        BusinessDayValidationVO businessDayValidationVOColorUtils = ((IStepInputTransferenceValueUIModel) this.receiver).ColorUtils(businessDayValidation);
        int i4 = ColorUtils + 7;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 6 / 0;
        }
        return businessDayValidationVOColorUtils;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ BusinessDayValidationVO invoke(BusinessDayValidation businessDayValidation) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BusinessDayValidationVO businessDayValidationVOFlutterError = FlutterError(businessDayValidation);
        int i4 = ColorUtils + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 43 / 0;
        }
        return businessDayValidationVOFlutterError;
    }

    StepInputTransferenceValueViewModel$onDateSelected$2(Object obj) {
        super(1, obj, IStepInputTransferenceValueUIModel.class, "ColorUtils", "ColorUtils(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/BusinessDayValidation;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;", 0);
    }
}
