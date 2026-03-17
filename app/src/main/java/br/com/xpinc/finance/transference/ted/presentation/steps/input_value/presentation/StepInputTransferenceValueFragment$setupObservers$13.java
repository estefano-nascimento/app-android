package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.financecomponenents.FinanceButtonState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueFragment$setupObservers$13 extends FunctionReferenceImpl implements Function1<FinanceButtonState, Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    public final void ColorUtils(FinanceButtonState financeButtonState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(financeButtonState, "");
            StepInputTransferenceValueFragment.ColorUtilsCompanion((StepInputTransferenceValueFragment) this.receiver, financeButtonState);
            int i3 = 19 / 0;
        } else {
            Intrinsics.checkNotNullParameter(financeButtonState, "");
            StepInputTransferenceValueFragment.ColorUtilsCompanion((StepInputTransferenceValueFragment) this.receiver, financeButtonState);
        }
        int i4 = IsEnabledMessage + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 41 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(FinanceButtonState financeButtonState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(financeButtonState);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    StepInputTransferenceValueFragment$setupObservers$13(Object obj) {
        super(1, obj, StepInputTransferenceValueFragment.class, "FlutterError", "FlutterError(Lbr/com/xpinc/financecomponenents/FinanceButtonState;)V", 0);
    }
}
