package br.com.xpinc.treasury.checkout.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TreasuryCheckoutFragment$onSuccessState$1$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessage(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasuryCheckoutFragment treasuryCheckoutFragment = (TreasuryCheckoutFragment) this.receiver;
        if (i3 != 0) {
            TreasuryCheckoutFragment.IsEnabledMessage(treasuryCheckoutFragment, z);
        } else {
            TreasuryCheckoutFragment.IsEnabledMessage(treasuryCheckoutFragment, z);
            int i4 = 56 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(bool.booleanValue());
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            int i4 = 28 / 0;
        }
        return unit;
    }

    TreasuryCheckoutFragment$onSuccessState$1$2(Object obj) {
        super(1, obj, TreasuryCheckoutFragment.class, "riskEvaluated", "riskEvaluated(Z)V", 0);
    }
}
