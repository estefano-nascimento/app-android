package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.Calendar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueFragment$setupObservers$1 extends FunctionReferenceImpl implements Function1<Calendar, Unit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessageCompanion(Calendar calendar) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(calendar, "");
            StepInputTransferenceValueFragment.IsEnabledMessageCompanion((StepInputTransferenceValueFragment) this.receiver, calendar);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(calendar, "");
        StepInputTransferenceValueFragment.IsEnabledMessageCompanion((StepInputTransferenceValueFragment) this.receiver, calendar);
        int i3 = IsEnabledMessageCompanion + 31;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Calendar calendar) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(calendar);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 113;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    StepInputTransferenceValueFragment$setupObservers$1(Object obj) {
        super(1, obj, StepInputTransferenceValueFragment.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Calendar;)V", 0);
    }
}
