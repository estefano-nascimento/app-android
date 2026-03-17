package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.Calendar;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueViewModel$getCalendar$1 extends FunctionReferenceImpl implements Function1<Calendar, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public final void IsEnabledMessageCompanion(Calendar calendar) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ((SingleLiveEvent) this.receiver).setValue(calendar);
        if (i3 != 0) {
            int i4 = 36 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Calendar calendar) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(calendar);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 65 / 0;
        }
        return unit;
    }

    StepInputTransferenceValueViewModel$getCalendar$1(Object obj) {
        super(1, obj, SingleLiveEvent.class, "setValue", "setValue(Ljava/lang/Object;)V", 0);
    }
}
