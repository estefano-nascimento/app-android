package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.InputValue;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.InputValueVO;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueViewModel$buildUI$1 extends FunctionReferenceImpl implements Function1<InputValue, InputValueVO> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public final InputValueVO ColorUtilsCompanion(InputValue inputValue) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(inputValue, "");
        InputValueVO inputValueVOColorUtilsCompanion = ((IStepInputTransferenceValueUIModel) this.receiver).ColorUtilsCompanion(inputValue);
        int i4 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return inputValueVOColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ InputValueVO invoke(InputValue inputValue) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        InputValueVO inputValueVOColorUtilsCompanion = ColorUtilsCompanion(inputValue);
        if (i3 == 0) {
            int i4 = 64 / 0;
        }
        return inputValueVOColorUtilsCompanion;
    }

    StepInputTransferenceValueViewModel$buildUI$1(Object obj) {
        super(1, obj, IStepInputTransferenceValueUIModel.class, "mapToInputVO", "mapToInputVO(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/InputValue;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/InputValueVO;", 0);
    }
}
