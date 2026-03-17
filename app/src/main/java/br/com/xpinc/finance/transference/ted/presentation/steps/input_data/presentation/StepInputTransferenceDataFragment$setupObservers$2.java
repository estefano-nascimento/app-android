package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceDataFragment$setupObservers$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtilsCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            StepInputTransferenceDataFragment.FlutterError((StepInputTransferenceDataFragment) this.receiver, z);
            int i3 = 50 / 0;
        } else {
            StepInputTransferenceDataFragment.FlutterError((StepInputTransferenceDataFragment) this.receiver, z);
        }
        int i4 = IsEnabledMessageCompanion + 71;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 0 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(bool.booleanValue());
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            int i4 = 22 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 31;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return unit;
    }

    StepInputTransferenceDataFragment$setupObservers$2(Object obj) {
        super(1, obj, StepInputTransferenceDataFragment.class, "FlutterError", "FlutterError(Z)V", 0);
    }
}
