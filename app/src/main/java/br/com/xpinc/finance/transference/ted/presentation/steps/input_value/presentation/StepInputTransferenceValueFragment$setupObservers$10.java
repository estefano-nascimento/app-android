package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueFragment$setupObservers$10 extends FunctionReferenceImpl implements Function1<WarningBottomSheetVO, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    public final void ColorUtilsCompanion(WarningBottomSheetVO warningBottomSheetVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(warningBottomSheetVO, "");
        StepInputTransferenceValueFragment.ColorUtils((StepInputTransferenceValueFragment) this.receiver, warningBottomSheetVO);
        int i4 = FlutterError + 19;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(WarningBottomSheetVO warningBottomSheetVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(warningBottomSheetVO);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    StepInputTransferenceValueFragment$setupObservers$10(Object obj) {
        super(1, obj, StepInputTransferenceValueFragment.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;)V", 0);
    }
}
