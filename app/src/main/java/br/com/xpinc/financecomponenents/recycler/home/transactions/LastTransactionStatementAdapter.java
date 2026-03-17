package br.com.xpinc.financecomponenents.recycler.home.transactions;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.databinding.FinanceItemCellBankStatementItemBinding;
import br.com.xpinc.financecomponenents.patterns.IActionClickListener;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionSectionStatementItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\n\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\n\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/transactions/LastTransactionStatementAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionStatementItemViewHolder;", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "p0", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;)V", "Landroid/view/ViewGroup;", "", "p1", "ColorUtils", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionStatementItemViewHolder;", "getItemCount", "()I", "", "(Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionStatementItemViewHolder;I)V", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionSectionStatementItem;", "FlutterError", "(Ljava/util/List;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "", "Ljava/util/List;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LastTransactionStatementAdapter extends RecyclerView.Adapter<TransactionStatementItemViewHolder> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IActionClickListener ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final List<TransactionSectionStatementItem> IsEnabledMessage;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils((TransactionStatementItemViewHolder) viewHolder, i);
        int i5 = IsEnabledMessage + 37;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        TransactionStatementItemViewHolder transactionStatementItemViewHolderColorUtils = ColorUtils(viewGroup);
        if (i4 == 0) {
            return transactionStatementItemViewHolderColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public LastTransactionStatementAdapter(IActionClickListener iActionClickListener) {
        Intrinsics.checkNotNullParameter(iActionClickListener, "");
        this.ColorUtils = iActionClickListener;
        this.IsEnabledMessage = new ArrayList();
    }

    private static TransactionStatementItemViewHolder ColorUtils(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        FinanceItemCellBankStatementItemBinding financeItemCellBankStatementItemBindingIsEnabledMessageCompanion = FinanceItemCellBankStatementItemBinding.IsEnabledMessageCompanion(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(financeItemCellBankStatementItemBindingIsEnabledMessageCompanion, "");
        TransactionStatementItemViewHolder transactionStatementItemViewHolder = new TransactionStatementItemViewHolder(financeItemCellBankStatementItemBindingIsEnabledMessageCompanion);
        int i2 = IsEnabledMessage + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return transactionStatementItemViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage.size();
        }
        this.IsEnabledMessage.size();
        throw null;
    }

    private void ColorUtils(TransactionStatementItemViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.ColorUtils(this.IsEnabledMessage.get(p1), this.ColorUtils);
        int i4 = IsEnabledMessage + 117;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void FlutterError(List<TransactionSectionStatementItem> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.clear();
            this.IsEnabledMessage.addAll(p0);
            notifyDataSetChanged();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.clear();
        this.IsEnabledMessage.addAll(p0);
        notifyDataSetChanged();
        int i3 = ColorUtils + 19;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }
}
