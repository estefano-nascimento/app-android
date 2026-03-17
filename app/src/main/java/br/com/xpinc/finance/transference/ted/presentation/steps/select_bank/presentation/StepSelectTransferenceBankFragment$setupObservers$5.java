package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepSelectTransferenceBankFragment$setupObservers$5 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtils(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        StepSelectTransferenceBankFragment.ColorUtils((StepSelectTransferenceBankFragment) this.receiver, i);
        if (i4 == 0) {
            int i5 = 95 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(num.intValue());
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    StepSelectTransferenceBankFragment$setupObservers$5(Object obj) {
        super(1, obj, StepSelectTransferenceBankFragment.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(I)V", 0);
    }
}
