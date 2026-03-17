package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.InputValueVO;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueViewModel$buildUI$3 extends FunctionReferenceImpl implements Function1<InputValueVO, Unit> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtilsCompanion(InputValueVO inputValueVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ((SingleLiveEvent) this.receiver).setValue(inputValueVO);
        int i4 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InputValueVO inputValueVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(inputValueVO);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return unit;
        }
        throw null;
    }

    StepInputTransferenceValueViewModel$buildUI$3(Object obj) {
        super(1, obj, SingleLiveEvent.class, "setValue", "setValue(Ljava/lang/Object;)V", 0);
    }
}
