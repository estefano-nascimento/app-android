package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.OverdraftDataVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueFragment$setupObservers$16 extends FunctionReferenceImpl implements Function1<OverdraftDataVO, Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public final void FlutterError(OverdraftDataVO overdraftDataVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StepInputTransferenceValueFragment.FlutterError((StepInputTransferenceValueFragment) this.receiver, overdraftDataVO);
        int i4 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 86 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(OverdraftDataVO overdraftDataVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(overdraftDataVO);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 77 / 0;
        }
        return unit;
    }

    StepInputTransferenceValueFragment$setupObservers$16(Object obj) {
        super(1, obj, StepInputTransferenceValueFragment.class, "onOverdraftDataVOObserver", "onOverdraftDataVOObserver(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/OverdraftDataVO;)V", 0);
    }
}
