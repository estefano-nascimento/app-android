package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputAccountFragment$observeState$4 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public final void ColorUtilsCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 105;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        StepInputAccountFragment.FlutterError((StepInputAccountFragment) this.receiver, i);
        int i5 = ColorUtilsCompanion + 99;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(num.intValue());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 53;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    StepInputAccountFragment$observeState$4(Object obj) {
        super(1, obj, StepInputAccountFragment.class, "ColorUtilsCompanion", "ColorUtilsCompanion(I)V", 0);
    }
}
