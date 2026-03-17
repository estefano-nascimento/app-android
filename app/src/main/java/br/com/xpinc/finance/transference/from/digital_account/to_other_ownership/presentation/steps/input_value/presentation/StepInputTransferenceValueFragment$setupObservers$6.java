package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.Calendar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueFragment$setupObservers$6 extends FunctionReferenceImpl implements Function1<Calendar, Unit> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void ColorUtilsCompanion(Calendar calendar) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(calendar, "");
        StepInputTransferenceValueFragment.IsEnabledMessage((StepInputTransferenceValueFragment) this.receiver, calendar);
        int i4 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Calendar calendar) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(calendar);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    StepInputTransferenceValueFragment$setupObservers$6(Object obj) {
        super(1, obj, StepInputTransferenceValueFragment.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/Calendar;)V", 0);
    }
}
