package br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class FixedIncomeCheckoutFragment$onSuccessState$1$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtilsCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeCheckoutFragment.ColorUtils((FixedIncomeCheckoutFragment) this.receiver, z);
        int i4 = IsEnabledMessageCompanion + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(bool.booleanValue());
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 93;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
        return unit;
    }

    FixedIncomeCheckoutFragment$onSuccessState$1$2(Object obj) {
        super(1, obj, FixedIncomeCheckoutFragment.class, "ColorUtils", "ColorUtils(Z)V", 0);
    }
}
