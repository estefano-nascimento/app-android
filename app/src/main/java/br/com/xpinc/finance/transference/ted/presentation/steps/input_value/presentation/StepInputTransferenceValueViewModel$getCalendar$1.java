package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.Calendar;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueViewModel$getCalendar$1 extends FunctionReferenceImpl implements Function1<Calendar, Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public final void IsEnabledMessageCompanion(Calendar calendar) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) this.receiver;
        if (i3 != 0) {
            singleLiveEvent.setValue(calendar);
            return;
        }
        singleLiveEvent.setValue(calendar);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Calendar calendar) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(calendar);
        if (i3 != 0) {
            return Unit.INSTANCE;
        }
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    StepInputTransferenceValueViewModel$getCalendar$1(Object obj) {
        super(1, obj, SingleLiveEvent.class, "setValue", "setValue(Ljava/lang/Object;)V", 0);
    }
}
