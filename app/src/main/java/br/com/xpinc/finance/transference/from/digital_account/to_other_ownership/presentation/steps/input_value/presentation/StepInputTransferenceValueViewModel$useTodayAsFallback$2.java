package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.BusinessDayValidationVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueViewModel$useTodayAsFallback$2 extends FunctionReferenceImpl implements Function1<BusinessDayValidationVO, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public final void ColorUtilsCompanion(BusinessDayValidationVO businessDayValidationVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ((MutableLiveData) this.receiver).setValue(businessDayValidationVO);
        if (i3 == 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(BusinessDayValidationVO businessDayValidationVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(businessDayValidationVO);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            int i4 = 98 / 0;
        }
        int i5 = FlutterError + 59;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 29 / 0;
        }
        return unit;
    }

    StepInputTransferenceValueViewModel$useTodayAsFallback$2(Object obj) {
        super(1, obj, MutableLiveData.class, "setValue", "setValue(Ljava/lang/Object;)V", 0);
    }
}
