package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.BusinessDayValidationVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueFragment$setupObservers$7 extends FunctionReferenceImpl implements Function1<BusinessDayValidationVO, Unit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public final void FlutterError(BusinessDayValidationVO businessDayValidationVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(businessDayValidationVO, "");
        StepInputTransferenceValueFragment.IsEnabledMessage((StepInputTransferenceValueFragment) this.receiver, businessDayValidationVO);
        int i4 = ColorUtils + 89;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(BusinessDayValidationVO businessDayValidationVO) {
        Unit unit;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(businessDayValidationVO);
        if (i3 == 0) {
            unit = Unit.INSTANCE;
            int i4 = 77 / 0;
        } else {
            unit = Unit.INSTANCE;
        }
        int i5 = IsEnabledMessageCompanion + 67;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    StepInputTransferenceValueFragment$setupObservers$7(Object obj) {
        super(1, obj, StepInputTransferenceValueFragment.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;)V", 0);
    }
}
