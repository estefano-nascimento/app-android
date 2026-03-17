package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueFragment$setupObservers$8 extends FunctionReferenceImpl implements Function1<WarningBottomSheetVO, Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void ColorUtilsCompanion(WarningBottomSheetVO warningBottomSheetVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(warningBottomSheetVO, "");
            StepInputTransferenceValueFragment.FlutterError((StepInputTransferenceValueFragment) this.receiver, warningBottomSheetVO);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(warningBottomSheetVO, "");
        StepInputTransferenceValueFragment.FlutterError((StepInputTransferenceValueFragment) this.receiver, warningBottomSheetVO);
        int i3 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 84 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(WarningBottomSheetVO warningBottomSheetVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(warningBottomSheetVO);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 48 / 0;
        }
        return unit;
    }

    StepInputTransferenceValueFragment$setupObservers$8(Object obj) {
        super(1, obj, StepInputTransferenceValueFragment.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;)V", 0);
    }
}
