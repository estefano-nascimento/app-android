package br.com.xpinc.finance.transference.scheduled_list.domain.interactor;

import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import io.reactivex.Single;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0002\u001a\f\u0012\b\u0012\u0006*\u00020\u00000\u00000\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "Lio/reactivex/Single;", "FlutterError", "(Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;)Lio/reactivex/Single;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TransferenceScheduledListInteractorKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static final Single<FutureWithdrawalVO> FlutterError(FutureWithdrawalVO futureWithdrawalVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(futureWithdrawalVO, "");
            Intrinsics.checkNotNullExpressionValue(Single.just(futureWithdrawalVO), "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(futureWithdrawalVO, "");
        Single<FutureWithdrawalVO> singleJust = Single.just(futureWithdrawalVO);
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        int i3 = FlutterError + 7;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 63 / 0;
        }
        return singleJust;
    }
}
