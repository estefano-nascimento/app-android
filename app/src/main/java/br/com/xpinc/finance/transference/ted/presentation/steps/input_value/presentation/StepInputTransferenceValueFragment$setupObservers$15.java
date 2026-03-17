package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueFragment$setupObservers$15 extends FunctionReferenceImpl implements Function1<Pair<? extends WarningBottomSheetVO, ? extends Boolean>, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessage(Pair<? extends WarningBottomSheetVO, Boolean> pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pair, "");
            StepInputTransferenceValueFragment.FlutterError((StepInputTransferenceValueFragment) this.receiver, pair);
        } else {
            Intrinsics.checkNotNullParameter(pair, "");
            StepInputTransferenceValueFragment.FlutterError((StepInputTransferenceValueFragment) this.receiver, pair);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Pair<? extends WarningBottomSheetVO, ? extends Boolean> pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(pair);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 3;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    StepInputTransferenceValueFragment$setupObservers$15(Object obj) {
        super(1, obj, StepInputTransferenceValueFragment.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Lkotlin/Pair;)V", 0);
    }
}
