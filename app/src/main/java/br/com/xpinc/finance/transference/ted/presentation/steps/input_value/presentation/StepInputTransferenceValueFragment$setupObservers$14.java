package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.InputValueVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueFragment$setupObservers$14 extends FunctionReferenceImpl implements Function1<InputValueVO, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtilsCompanion(InputValueVO inputValueVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(inputValueVO, "");
            StepInputTransferenceValueFragment.ColorUtilsCompanion((StepInputTransferenceValueFragment) this.receiver, inputValueVO);
            throw null;
        }
        Intrinsics.checkNotNullParameter(inputValueVO, "");
        StepInputTransferenceValueFragment.ColorUtilsCompanion((StepInputTransferenceValueFragment) this.receiver, inputValueVO);
        int i3 = FlutterError + 1;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 58 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InputValueVO inputValueVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(inputValueVO);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 62 / 0;
        }
        return unit;
    }

    StepInputTransferenceValueFragment$setupObservers$14(Object obj) {
        super(1, obj, StepInputTransferenceValueFragment.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/InputValueVO;)V", 0);
    }
}
