package br.com.xpinc.finance.transference.scheduled_list.presentation.adapter;

import br.com.xpinc.finance.transference.scheduled_list.domain.model.WithdrawalListable;
import br.com.xpinc.financecomponenents.recycler.RemoveHelper;
import br.com.xpinc.financecomponenents.recycler.RemoveState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J9\u0010\r\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/presentation/adapter/RemoveHelperImpl;", "Lbr/com/xpinc/financecomponenents/recycler/RemoveHelper;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/WithdrawalListable;", "<init>", "()V", "", "p0", "", "p1", "Lkotlin/Function1;", "Lbr/com/xpinc/financecomponenents/recycler/RemoveState;", "", "p2", "ColorUtils", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RemoveHelperImpl extends RemoveHelper<WithdrawalListable> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public static void ColorUtils(List<WithdrawalListable> p0, int p1, Function1<? super RemoveState, Unit> p2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (FlutterError(p1, p0)) {
            int i4 = ColorUtils + 93;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                IsEnabledMessageCompanion(p1, p0);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (IsEnabledMessageCompanion(p1, p0)) {
                FlutterError(p0, p1);
                p2.invoke(new RemoveState.HeaderAndItemRemoved(p1 - 1));
                return;
            }
        }
        ColorUtilsCompanion(p0, p1);
        p2.invoke(RemoveState.OnlyItemRemoved.INSTANCE);
        int i5 = IsEnabledMessage + 53;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 14 / 0;
        }
    }
}
