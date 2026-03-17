package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.model.TransferenceSummary;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.model.TransferenceSummaryVO;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepTransferenceSummaryViewModel$buildUI$1 extends FunctionReferenceImpl implements Function1<TransferenceSummary, TransferenceSummaryVO> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final TransferenceSummaryVO ColorUtilsCompanion(TransferenceSummary transferenceSummary) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(transferenceSummary, "");
            ((IStepTransferenceSummaryUIModel) this.receiver).FlutterError(transferenceSummary);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(transferenceSummary, "");
        TransferenceSummaryVO transferenceSummaryVOFlutterError = ((IStepTransferenceSummaryUIModel) this.receiver).FlutterError(transferenceSummary);
        int i3 = FlutterError + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return transferenceSummaryVOFlutterError;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ TransferenceSummaryVO invoke(TransferenceSummary transferenceSummary) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TransferenceSummaryVO transferenceSummaryVOColorUtilsCompanion = ColorUtilsCompanion(transferenceSummary);
        int i4 = FlutterError + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return transferenceSummaryVOColorUtilsCompanion;
    }

    StepTransferenceSummaryViewModel$buildUI$1(Object obj) {
        super(1, obj, IStepTransferenceSummaryUIModel.class, "FlutterError", "FlutterError(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/model/TransferenceSummary;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/model/TransferenceSummaryVO;", 0);
    }
}
