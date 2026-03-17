package br.com.xpinc.financecomponenents.recycler.home.transactions;

import br.com.xpinc.financecomponenents.recycler.home.model.transactions.LastTransactionsState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TransactionSectionViewHolder$observeState$2 extends FunctionReferenceImpl implements Function1<LastTransactionsState, Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void ColorUtils(LastTransactionsState lastTransactionsState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(lastTransactionsState, "");
            TransactionSectionViewHolder.ColorUtils((TransactionSectionViewHolder) this.receiver, lastTransactionsState);
        } else {
            Intrinsics.checkNotNullParameter(lastTransactionsState, "");
            TransactionSectionViewHolder.ColorUtils((TransactionSectionViewHolder) this.receiver, lastTransactionsState);
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(LastTransactionsState lastTransactionsState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(lastTransactionsState);
        if (i3 == 0) {
            return Unit.INSTANCE;
        }
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    TransactionSectionViewHolder$observeState$2(Object obj) {
        super(1, obj, TransactionSectionViewHolder.class, "onStateReceived", "onStateReceived(Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;)V", 0);
    }
}
