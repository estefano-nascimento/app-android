package br.com.xpinc.finance.activation.termsandcondition.presentation;

import br.com.xpinc.financecomponenents.FinanceButtonState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountTermsAndConditionsActivity$setupObservers$5 extends FunctionReferenceImpl implements Function1<FinanceButtonState, Unit> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public final void IsEnabledMessage(FinanceButtonState financeButtonState) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(financeButtonState, "");
            DigitalAccountTermsAndConditionsActivity.IsEnabledMessage((DigitalAccountTermsAndConditionsActivity) this.receiver, financeButtonState);
            int i3 = 24 / 0;
        } else {
            Intrinsics.checkNotNullParameter(financeButtonState, "");
            DigitalAccountTermsAndConditionsActivity.IsEnabledMessage((DigitalAccountTermsAndConditionsActivity) this.receiver, financeButtonState);
        }
        int i4 = FlutterError + 85;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 59 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(FinanceButtonState financeButtonState) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(financeButtonState);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    DigitalAccountTermsAndConditionsActivity$setupObservers$5(Object obj) {
        super(1, obj, DigitalAccountTermsAndConditionsActivity.class, "onButtonState", "onButtonState(Lbr/com/xpinc/financecomponenents/FinanceButtonState;)V", 0);
    }
}
