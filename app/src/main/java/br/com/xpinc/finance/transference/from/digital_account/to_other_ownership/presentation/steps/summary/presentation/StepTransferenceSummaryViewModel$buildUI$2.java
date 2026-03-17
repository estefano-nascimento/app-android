package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.model.TransferenceSummaryVO;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepTransferenceSummaryViewModel$buildUI$2 extends FunctionReferenceImpl implements Function1<TransferenceSummaryVO, Unit> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public final void ColorUtils(TransferenceSummaryVO transferenceSummaryVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ((SingleLiveEvent) this.receiver).setValue(transferenceSummaryVO);
        int i4 = ColorUtils + 31;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(TransferenceSummaryVO transferenceSummaryVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(transferenceSummaryVO);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 11;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    StepTransferenceSummaryViewModel$buildUI$2(Object obj) {
        super(1, obj, SingleLiveEvent.class, "setValue", "setValue(Ljava/lang/Object;)V", 0);
    }
}
