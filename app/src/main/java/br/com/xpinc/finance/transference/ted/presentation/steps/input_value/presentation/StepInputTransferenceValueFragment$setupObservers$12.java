package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueFragment$setupObservers$12 extends FunctionReferenceImpl implements Function1<WarningBottomSheetVO, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public final void IsEnabledMessageCompanion(WarningBottomSheetVO warningBottomSheetVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(warningBottomSheetVO, "");
            StepInputTransferenceValueFragment.IsEnabledMessageCompanion((StepInputTransferenceValueFragment) this.receiver, warningBottomSheetVO);
        } else {
            Intrinsics.checkNotNullParameter(warningBottomSheetVO, "");
            StepInputTransferenceValueFragment.IsEnabledMessageCompanion((StepInputTransferenceValueFragment) this.receiver, warningBottomSheetVO);
            int i3 = 81 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(WarningBottomSheetVO warningBottomSheetVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(warningBottomSheetVO);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 113;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    StepInputTransferenceValueFragment$setupObservers$12(Object obj) {
        super(1, obj, StepInputTransferenceValueFragment.class, "ColorUtils", "ColorUtils(Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;)V", 0);
    }
}
