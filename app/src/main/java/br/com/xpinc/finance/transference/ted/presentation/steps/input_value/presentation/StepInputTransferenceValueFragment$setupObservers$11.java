package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueFragment$setupObservers$11 extends FunctionReferenceImpl implements Function1<WarningBottomSheetVO, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessageCompanion(WarningBottomSheetVO warningBottomSheetVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(warningBottomSheetVO, "");
            StepInputTransferenceValueFragment.FlutterError((StepInputTransferenceValueFragment) this.receiver, warningBottomSheetVO);
            int i3 = 33 / 0;
        } else {
            Intrinsics.checkNotNullParameter(warningBottomSheetVO, "");
            StepInputTransferenceValueFragment.FlutterError((StepInputTransferenceValueFragment) this.receiver, warningBottomSheetVO);
        }
        int i4 = IsEnabledMessageCompanion + 1;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(WarningBottomSheetVO warningBottomSheetVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(warningBottomSheetVO);
        if (i3 == 0) {
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i4 = FlutterError + 121;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
        return unit2;
    }

    StepInputTransferenceValueFragment$setupObservers$11(Object obj) {
        super(1, obj, StepInputTransferenceValueFragment.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;)V", 0);
    }
}
