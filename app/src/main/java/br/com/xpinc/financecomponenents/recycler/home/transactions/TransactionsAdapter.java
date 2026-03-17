package br.com.xpinc.financecomponenents.recycler.home.transactions;

import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.patterns.IActionClickListener;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionSectionMenuItem;
import br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionsAdapter;
import br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionsTheme;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.cells.SomaCellItemView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00060\u000bR\u00020\u00002\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\u000e2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0014\u0010\u0015\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "p0", "Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsTheme;", "p1", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsTheme;)V", "Landroid/view/ViewGroup;", "", "Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsAdapter$TransactionItemViewHolder;", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsAdapter$TransactionItemViewHolder;", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionSectionMenuItem;", "IsEnabledMessage", "(Ljava/util/List;)V", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "ColorUtils", "Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsTheme;", "", "FlutterError", "Ljava/util/List;", "TransactionItemViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransactionsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final List<TransactionSectionMenuItem> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IActionClickListener ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final TransactionsTheme IsEnabledMessage;

    public static final /* synthetic */ IActionClickListener ColorUtilsCompanion(TransactionsAdapter transactionsAdapter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        IActionClickListener iActionClickListener = transactionsAdapter.ColorUtils;
        int i5 = i2 + 21;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return iActionClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        TransactionItemViewHolder transactionItemViewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup);
        if (i4 == 0) {
            return transactionItemViewHolderIsEnabledMessageCompanion;
        }
        throw null;
    }

    public TransactionsAdapter(IActionClickListener iActionClickListener, TransactionsTheme transactionsTheme) {
        Intrinsics.checkNotNullParameter(iActionClickListener, "");
        Intrinsics.checkNotNullParameter(transactionsTheme, "");
        this.ColorUtils = iActionClickListener;
        this.IsEnabledMessage = transactionsTheme;
        this.FlutterError = new ArrayList();
    }

    private TransactionItemViewHolder IsEnabledMessageCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        SomaCellItemView somaCellItemView = new SomaCellItemView(new ContextThemeWrapper(viewGroup.getContext(), this.IsEnabledMessage.ColorUtils()), null, 0, 0, 0, 0, 56, null);
        somaCellItemView.setHasAction(true);
        somaCellItemView.setHasDivider(true);
        LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        if (!(!(this.IsEnabledMessage instanceof TransactionsTheme.Normal))) {
            int i2 = ColorUtilsCompanion + 115;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            linearLayout.setBackgroundColor(ContextCompat.getColor(linearLayout.getContext(), R.color.Messages_gKt));
            int i4 = ColorUtilsCompanion + 39;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        linearLayout.addView(somaCellItemView);
        return new TransactionItemViewHolder(this, linearLayout);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            ((TransactionItemViewHolder) p0).IsEnabledMessageCompanion(this.FlutterError.get(p1));
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            ((TransactionItemViewHolder) p0).IsEnabledMessageCompanion(this.FlutterError.get(p1));
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int size = this.FlutterError.size();
        int i4 = ColorUtilsCompanion + 59;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return size;
        }
        throw null;
    }

    public final void IsEnabledMessage(List<TransactionSectionMenuItem> p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.clear();
        this.FlutterError.addAll(p0);
        notifyDataSetChanged();
        int i4 = ColorUtils + 121;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsAdapter$TransactionItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/widget/LinearLayout;", "p0", "<init>", "(Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsAdapter;Landroid/widget/LinearLayout;)V", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionSectionMenuItem;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionSectionMenuItem;)V", "ColorUtils", "Landroid/widget/LinearLayout;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class TransactionItemViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final LinearLayout FlutterError;
        final /* synthetic */ TransactionsAdapter IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TransactionItemViewHolder(TransactionsAdapter transactionsAdapter, LinearLayout linearLayout) {
            super(linearLayout);
            Intrinsics.checkNotNullParameter(linearLayout, "");
            this.IsEnabledMessage = transactionsAdapter;
            this.FlutterError = linearLayout;
        }

        private static final void ColorUtils(TransactionsAdapter transactionsAdapter, TransactionSectionMenuItem transactionSectionMenuItem) {
            int i = 2 % 2;
            int i2 = FlutterError + 117;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(transactionsAdapter, "");
            Intrinsics.checkNotNullParameter(transactionSectionMenuItem, "");
            TransactionsAdapter.ColorUtilsCompanion(transactionsAdapter).ColorUtilsCompanion(transactionSectionMenuItem.getAction());
            int i4 = FlutterError + 101;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final void IsEnabledMessageCompanion(final TransactionSectionMenuItem p0) {
            SomaCellItemView somaCellItemView;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            View childAt = this.FlutterError.getChildAt(0);
            if (childAt instanceof SomaCellItemView) {
                int i2 = FlutterError + 67;
                int i3 = i2 % 128;
                ColorUtilsCompanion = i3;
                int i4 = i2 % 2;
                somaCellItemView = (SomaCellItemView) childAt;
                int i5 = i3 + 91;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            } else {
                somaCellItemView = null;
            }
            if (somaCellItemView != null) {
                final TransactionsAdapter transactionsAdapter = this.IsEnabledMessage;
                somaCellItemView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionsAdapter$TransactionItemViewHolder$$ExternalSyntheticLambda0
                    private static int ColorUtils = 1;
                    private static int FlutterError;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i7 = 2 % 2;
                        int i8 = FlutterError + 27;
                        ColorUtils = i8 % 128;
                        if (i8 % 2 == 0) {
                            TransactionsAdapter.TransactionItemViewHolder.IsEnabledMessageCompanion(transactionsAdapter, p0, view);
                            int i9 = 33 / 0;
                        } else {
                            TransactionsAdapter.TransactionItemViewHolder.IsEnabledMessageCompanion(transactionsAdapter, p0, view);
                        }
                        int i10 = ColorUtils + 25;
                        FlutterError = i10 % 128;
                        int i11 = i10 % 2;
                    }
                });
                somaCellItemView.setIconResource(p0.getIcon());
                somaCellItemView.setIconTint(ContextCompat.getColor(somaCellItemView.getContext(), R.color.ColorUtilsCompanion));
                somaCellItemView.setSingleText(p0.getTitle());
                if (getAdapterPosition() == transactionsAdapter.getItemCount() - 1) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.bottomMargin = somaCellItemView.getResources().getDimensionPixelOffset(R.dimen.IsEnabledMessageCompanion);
                    somaCellItemView.setLayoutParams(layoutParams);
                }
            }
        }

        private static /* synthetic */ void IsEnabledMessage(TransactionsAdapter transactionsAdapter, TransactionSectionMenuItem transactionSectionMenuItem, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 73;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                ColorUtils(transactionsAdapter, transactionSectionMenuItem);
                Callback.onClick_exit();
                int i4 = FlutterError + 9;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public static /* synthetic */ void IsEnabledMessageCompanion(TransactionsAdapter transactionsAdapter, TransactionSectionMenuItem transactionSectionMenuItem, View view) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 75;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessage(transactionsAdapter, transactionSectionMenuItem, view);
            int i4 = ColorUtilsCompanion + 107;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
