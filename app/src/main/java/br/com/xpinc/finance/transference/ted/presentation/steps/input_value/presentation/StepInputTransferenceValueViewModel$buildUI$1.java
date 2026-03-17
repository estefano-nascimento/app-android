package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.InputValue;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.InputValueVO;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueViewModel$buildUI$1 extends FunctionReferenceImpl implements Function1<InputValue, InputValueVO> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public final InputValueVO ColorUtilsCompanion(InputValue inputValue) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(inputValue, "");
        InputValueVO inputValueVOColorUtils = ((IStepInputTransferenceValueUIModel) this.receiver).ColorUtils(inputValue);
        int i4 = FlutterError + 99;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return inputValueVOColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ InputValueVO invoke(InputValue inputValue) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        InputValueVO inputValueVOColorUtilsCompanion = ColorUtilsCompanion(inputValue);
        int i4 = FlutterError + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return inputValueVOColorUtilsCompanion;
    }

    StepInputTransferenceValueViewModel$buildUI$1(Object obj) {
        super(1, obj, IStepInputTransferenceValueUIModel.class, "ColorUtils", "ColorUtils(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/InputValue;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/InputValueVO;", 0);
    }
}
