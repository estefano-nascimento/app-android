package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation;

import br.com.xpinc.financecomponenents.FinanceButtonState;
import io.grpc.internal.DelayedStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueFragment$setupObservers$4 extends FunctionReferenceImpl implements Function1<FinanceButtonState, Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public final void ColorUtils(FinanceButtonState financeButtonState) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(financeButtonState, "");
        StepInputTransferenceValueFragment.IsEnabledMessage(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 477524569, -477524565, new Object[]{(StepInputTransferenceValueFragment) this.receiver, financeButtonState}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
        int i4 = FlutterError + 37;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 1 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(FinanceButtonState financeButtonState) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(financeButtonState);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    StepInputTransferenceValueFragment$setupObservers$4(Object obj) {
        super(1, obj, StepInputTransferenceValueFragment.class, "ColorUtils", "ColorUtils(Lbr/com/xpinc/financecomponenents/FinanceButtonState;)V", 0);
    }
}
