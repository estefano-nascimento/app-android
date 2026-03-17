package br.com.xpinc.treasury.checkout.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TreasuryCheckoutFragment$onSuccessState$1$3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public final void IsEnabledMessage(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            TreasuryCheckoutFragment.IsEnabledMessageCompanion((TreasuryCheckoutFragment) this.receiver, z);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TreasuryCheckoutFragment.IsEnabledMessageCompanion((TreasuryCheckoutFragment) this.receiver, z);
        int i3 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 95 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(bool.booleanValue());
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return unit;
        }
        throw null;
    }

    TreasuryCheckoutFragment$onSuccessState$1$3(Object obj) {
        super(1, obj, TreasuryCheckoutFragment.class, "FlutterError", "FlutterError(Z)V", 0);
    }
}
