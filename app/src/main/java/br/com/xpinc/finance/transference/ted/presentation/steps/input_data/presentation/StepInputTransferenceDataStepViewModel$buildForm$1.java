package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.InputBeneficiaryDataForm;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceDataStepViewModel$buildForm$1 extends FunctionReferenceImpl implements Function1<InputBeneficiaryDataForm, Unit> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public final void ColorUtils(InputBeneficiaryDataForm inputBeneficiaryDataForm) {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ((SingleLiveEvent) this.receiver).setValue(inputBeneficiaryDataForm);
        int i4 = ColorUtils + 41;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InputBeneficiaryDataForm inputBeneficiaryDataForm) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(inputBeneficiaryDataForm);
        if (i3 == 0) {
            return Unit.INSTANCE;
        }
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    StepInputTransferenceDataStepViewModel$buildForm$1(Object obj) {
        super(1, obj, SingleLiveEvent.class, "setValue", "setValue(Ljava/lang/Object;)V", 0);
    }
}
