package br.com.xpinc.finance.transference.scheduled_list.presentation;

import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import io.reactivex.internal.operators.flowable.FlowableSamplePublisher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TransferenceScheduledListActivity$setupObserver$1 extends FunctionReferenceImpl implements Function1<FutureWithdrawalVO, Unit> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public final void ColorUtils(FutureWithdrawalVO futureWithdrawalVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(futureWithdrawalVO, "");
        TransferenceScheduledListActivity.ColorUtils(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{(TransferenceScheduledListActivity) this.receiver, futureWithdrawalVO}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 2033741899, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -2033741898, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
        int i4 = FlutterError + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 59 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(FutureWithdrawalVO futureWithdrawalVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(futureWithdrawalVO);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    TransferenceScheduledListActivity$setupObserver$1(Object obj) {
        super(1, obj, TransferenceScheduledListActivity.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;)V", 0);
    }
}
