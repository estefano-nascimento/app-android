package br.com.xpinc.finance.transference.scheduled_list.presentation;

import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TransferenceScheduledListViewModel$getWithdrawalScheduleList$1 extends FunctionReferenceImpl implements Function1<FutureWithdrawalVO, Unit> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void FlutterError(FutureWithdrawalVO futureWithdrawalVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ((SingleLiveEvent) this.receiver).setValue(futureWithdrawalVO);
            throw null;
        }
        ((SingleLiveEvent) this.receiver).setValue(futureWithdrawalVO);
        int i3 = FlutterError + 31;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(FutureWithdrawalVO futureWithdrawalVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(futureWithdrawalVO);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 17;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 85 / 0;
        }
        return unit;
    }

    TransferenceScheduledListViewModel$getWithdrawalScheduleList$1(Object obj) {
        super(1, obj, SingleLiveEvent.class, "setValue", "setValue(Ljava/lang/Object;)V", 0);
    }
}
