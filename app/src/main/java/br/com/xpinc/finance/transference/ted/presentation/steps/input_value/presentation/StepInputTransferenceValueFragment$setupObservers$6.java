package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.BusinessDayValidationVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueFragment$setupObservers$6 extends FunctionReferenceImpl implements Function1<BusinessDayValidationVO, Unit> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void FlutterError(BusinessDayValidationVO businessDayValidationVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(businessDayValidationVO, "");
            StepInputTransferenceValueFragment.ColorUtilsCompanion((StepInputTransferenceValueFragment) this.receiver, businessDayValidationVO);
        } else {
            Intrinsics.checkNotNullParameter(businessDayValidationVO, "");
            StepInputTransferenceValueFragment.ColorUtilsCompanion((StepInputTransferenceValueFragment) this.receiver, businessDayValidationVO);
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(BusinessDayValidationVO businessDayValidationVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(businessDayValidationVO);
        if (i3 != 0) {
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 85;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit2;
    }

    StepInputTransferenceValueFragment$setupObservers$6(Object obj) {
        super(1, obj, StepInputTransferenceValueFragment.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;)V", 0);
    }
}
