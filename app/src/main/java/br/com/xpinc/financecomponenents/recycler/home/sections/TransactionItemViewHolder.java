package br.com.xpinc.financecomponenents.recycler.home.sections;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionSectionMenu;
import br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionsAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/sections/TransactionItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView;", "p0", "Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsAdapter;", "p1", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsAdapter;)V", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionSectionMenu;", "", "IsEnabledMessage", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionSectionMenu;)V", "FlutterError", "Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsAdapter;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransactionItemViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TransactionsAdapter ColorUtilsCompanion;

    private TransactionItemViewHolder(RecyclerView recyclerView, TransactionsAdapter transactionsAdapter) {
        super(recyclerView.getRootView());
        this.ColorUtilsCompanion = transactionsAdapter;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/sections/TransactionItemViewHolder$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsAdapter;", "p1", "Lbr/com/xpinc/financecomponenents/recycler/home/sections/TransactionItemViewHolder;", "ColorUtils", "(Landroid/content/Context;Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsAdapter;)Lbr/com/xpinc/financecomponenents/recycler/home/sections/TransactionItemViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public static TransactionItemViewHolder ColorUtils(Context p0, TransactionsAdapter p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            RecyclerView recyclerView = new RecyclerView(p0);
            recyclerView.setAdapter(p1);
            recyclerView.setLayoutManager(new LinearLayoutManager(p0));
            TransactionItemViewHolder transactionItemViewHolder = new TransactionItemViewHolder(recyclerView, p1, null);
            int i2 = FlutterError + 3;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return transactionItemViewHolder;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void IsEnabledMessage(TransactionSectionMenu p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.IsEnabledMessage(p0.getItems());
        int i4 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public /* synthetic */ TransactionItemViewHolder(RecyclerView recyclerView, TransactionsAdapter transactionsAdapter, DefaultConstructorMarker defaultConstructorMarker) {
        this(recyclerView, transactionsAdapter);
    }

    static {
        int i = ColorUtils + 1;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
