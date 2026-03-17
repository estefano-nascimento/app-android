package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueFragment$setupObservers$9 extends FunctionReferenceImpl implements Function1<WarningBottomSheetVO, Unit> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public final void ColorUtilsCompanion(WarningBottomSheetVO warningBottomSheetVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(warningBottomSheetVO, "");
            StepInputTransferenceValueFragment.IsEnabledMessage((StepInputTransferenceValueFragment) this.receiver, warningBottomSheetVO);
            throw null;
        }
        Intrinsics.checkNotNullParameter(warningBottomSheetVO, "");
        StepInputTransferenceValueFragment.IsEnabledMessage((StepInputTransferenceValueFragment) this.receiver, warningBottomSheetVO);
        int i3 = ColorUtils + 31;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(WarningBottomSheetVO warningBottomSheetVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(warningBottomSheetVO);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 91;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    StepInputTransferenceValueFragment$setupObservers$9(Object obj) {
        super(1, obj, StepInputTransferenceValueFragment.class, "IsEnabledMessage", "IsEnabledMessage(Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;)V", 0);
    }
}
