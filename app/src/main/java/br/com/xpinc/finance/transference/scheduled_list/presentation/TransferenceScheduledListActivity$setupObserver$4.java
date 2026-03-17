package br.com.xpinc.finance.transference.scheduled_list.presentation;

import br.com.xpinc.finance.transference.scheduled_list.domain.model.Withdrawal;
import io.reactivex.internal.operators.flowable.FlowableSamplePublisher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TransferenceScheduledListActivity$setupObserver$4 extends FunctionReferenceImpl implements Function1<Withdrawal, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtilsCompanion(Withdrawal withdrawal) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(withdrawal, "");
            TransferenceScheduledListActivity.ColorUtils(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{(TransferenceScheduledListActivity) this.receiver, withdrawal}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1986269163, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -1986269158, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(withdrawal, "");
        TransferenceScheduledListActivity.ColorUtils(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{(TransferenceScheduledListActivity) this.receiver, withdrawal}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1986269163, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -1986269158, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
        int i3 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 95 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Withdrawal withdrawal) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(withdrawal);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return unit;
        }
        throw null;
    }

    TransferenceScheduledListActivity$setupObserver$4(Object obj) {
        super(1, obj, TransferenceScheduledListActivity.class, "IsEnabledMessage", "IsEnabledMessage(Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/Withdrawal;)V", 0);
    }
}
