package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.InputValueVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueFragment$setupObservers$5 extends FunctionReferenceImpl implements Function1<InputValueVO, Unit> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public final void ColorUtilsCompanion(InputValueVO inputValueVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(inputValueVO, "");
            StepInputTransferenceValueFragment.ColorUtilsCompanion((StepInputTransferenceValueFragment) this.receiver, inputValueVO);
            throw null;
        }
        Intrinsics.checkNotNullParameter(inputValueVO, "");
        StepInputTransferenceValueFragment.ColorUtilsCompanion((StepInputTransferenceValueFragment) this.receiver, inputValueVO);
        int i3 = ColorUtils + 3;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 96 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InputValueVO inputValueVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(inputValueVO);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return unit;
        }
        throw null;
    }

    StepInputTransferenceValueFragment$setupObservers$5(Object obj) {
        super(1, obj, StepInputTransferenceValueFragment.class, "FlutterError", "FlutterError(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/InputValueVO;)V", 0);
    }
}
