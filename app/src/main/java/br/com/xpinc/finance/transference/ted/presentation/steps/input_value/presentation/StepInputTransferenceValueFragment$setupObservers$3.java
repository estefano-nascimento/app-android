package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueFragment$setupObservers$3 extends FunctionReferenceImpl implements Function1<String, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        StepInputTransferenceValueFragment.FlutterError((StepInputTransferenceValueFragment) this.receiver, str);
        int i4 = FlutterError + 115;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(String str) {
        Unit unit;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(str);
        if (i3 == 0) {
            unit = Unit.INSTANCE;
            int i4 = 69 / 0;
        } else {
            unit = Unit.INSTANCE;
        }
        int i5 = FlutterError + 9;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    StepInputTransferenceValueFragment$setupObservers$3(Object obj) {
        super(1, obj, StepInputTransferenceValueFragment.class, "ToggleMessageCompanion", "ToggleMessageCompanion()V", 0);
    }
}
