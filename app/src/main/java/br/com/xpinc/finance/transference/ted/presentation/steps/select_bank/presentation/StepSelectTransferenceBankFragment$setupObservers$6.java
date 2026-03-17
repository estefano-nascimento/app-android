package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation;

import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepSelectTransferenceBankFragment$setupObservers$6 extends FunctionReferenceImpl implements Function1<WarningBottomSheetVO, Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    public final void IsEnabledMessage(WarningBottomSheetVO warningBottomSheetVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(warningBottomSheetVO, "");
            StepSelectTransferenceBankFragment.IsEnabledMessage((StepSelectTransferenceBankFragment) this.receiver, warningBottomSheetVO);
            throw null;
        }
        Intrinsics.checkNotNullParameter(warningBottomSheetVO, "");
        StepSelectTransferenceBankFragment.IsEnabledMessage((StepSelectTransferenceBankFragment) this.receiver, warningBottomSheetVO);
        int i3 = IsEnabledMessage + 9;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(WarningBottomSheetVO warningBottomSheetVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(warningBottomSheetVO);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 99;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
        return unit;
    }

    StepSelectTransferenceBankFragment$setupObservers$6(Object obj) {
        super(1, obj, StepSelectTransferenceBankFragment.class, "IsEnabledMessage", "IsEnabledMessage(Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;)V", 0);
    }
}
