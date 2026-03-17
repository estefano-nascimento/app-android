package br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class FixedIncomeCheckoutFragment$onSuccessState$1$3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public final void IsEnabledMessage(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeCheckoutFragment.FlutterError((FixedIncomeCheckoutFragment) this.receiver, z);
        int i4 = ColorUtils + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(bool.booleanValue());
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    FixedIncomeCheckoutFragment$onSuccessState$1$3(Object obj) {
        super(1, obj, FixedIncomeCheckoutFragment.class, "geniusStatusOk", "geniusStatusOk(Z)V", 0);
    }
}
