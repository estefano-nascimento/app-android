package br.com.xpinc.finance.digitalaccount.base.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.digitalaccount.base.adapter.TransactionOptionAdapter;
import br.com.xpinc.finance.digitalaccount.home.domain.model.CellTransactionOptionItem;
import br.com.xpinc.mobile.soma.cell.SomaCellListWithIconTwoLineDefaultView;
import com.dynatrace.android.callback.Callback;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0019B\u001f\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0010\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00168\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/base/adapter/TransactionOptionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/finance/digitalaccount/base/adapter/TransactionOptionAdapter$ServicesOptionViewHolder;", "Lkotlin/Function1;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/CellTransactionOptionItem;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "p1", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/finance/digitalaccount/base/adapter/TransactionOptionAdapter$ServicesOptionViewHolder;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/digitalaccount/base/adapter/TransactionOptionAdapter$ServicesOptionViewHolder;I)V", "ColorUtils", "Lkotlin/jvm/functions/Function1;", "FlutterError", "()Lkotlin/jvm/functions/Function1;", "", "Ljava/util/List;", "ColorUtilsCompanion", "ServicesOptionViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransactionOptionAdapter extends RecyclerView.Adapter<ServicesOptionViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function1<CellTransactionOptionItem, Unit> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<CellTransactionOptionItem> ColorUtilsCompanion;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TransactionOptionAdapter(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 57;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 45;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            function1 = null;
        }
        this(function1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 37;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessage((ServicesOptionViewHolder) viewHolder, i);
        int i5 = ColorUtilsCompanion + 39;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ServicesOptionViewHolder servicesOptionViewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup);
        int i5 = ColorUtilsCompanion + 7;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return servicesOptionViewHolderIsEnabledMessageCompanion;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private TransactionOptionAdapter(Function1<? super CellTransactionOptionItem, Unit> function1) {
        this.FlutterError = function1;
        this.ColorUtilsCompanion = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion.size();
        }
        this.ColorUtilsCompanion.size();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ServicesOptionViewHolder IsEnabledMessageCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ServicesOptionViewHolder servicesOptionViewHolder = new ServicesOptionViewHolder(this, new SomaCellListWithIconTwoLineDefaultView(context, null, 0, 0, 14, null));
        int i2 = FlutterError + 67;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 15 / 0;
        }
        return servicesOptionViewHolder;
    }

    private void IsEnabledMessage(ServicesOptionViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.ColorUtils(this.ColorUtilsCompanion.get(p1));
        int i4 = FlutterError + 85;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/base/adapter/TransactionOptionAdapter$ServicesOptionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/mobile/soma/cell/SomaCellListWithIconTwoLineDefaultView;", "p0", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/base/adapter/TransactionOptionAdapter;Lbr/com/xpinc/mobile/soma/cell/SomaCellListWithIconTwoLineDefaultView;)V", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/CellTransactionOptionItem;", "", "ColorUtils", "(Lbr/com/xpinc/finance/digitalaccount/home/domain/model/CellTransactionOptionItem;)V", "FlutterError", "Lbr/com/xpinc/mobile/soma/cell/SomaCellListWithIconTwoLineDefaultView;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ServicesOptionViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        final /* synthetic */ TransactionOptionAdapter ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final SomaCellListWithIconTwoLineDefaultView IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ServicesOptionViewHolder(TransactionOptionAdapter transactionOptionAdapter, SomaCellListWithIconTwoLineDefaultView somaCellListWithIconTwoLineDefaultView) {
            super(somaCellListWithIconTwoLineDefaultView);
            Intrinsics.checkNotNullParameter(somaCellListWithIconTwoLineDefaultView, "");
            this.ColorUtils = transactionOptionAdapter;
            this.IsEnabledMessageCompanion = somaCellListWithIconTwoLineDefaultView;
        }

        private static final void IsEnabledMessageCompanion(TransactionOptionAdapter transactionOptionAdapter, CellTransactionOptionItem cellTransactionOptionItem) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 79;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(transactionOptionAdapter, "");
            Intrinsics.checkNotNullParameter(cellTransactionOptionItem, "");
            Function1<CellTransactionOptionItem, Unit> function1FlutterError = transactionOptionAdapter.FlutterError();
            if (function1FlutterError != null) {
                int i4 = ColorUtilsCompanion + 17;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                function1FlutterError.invoke(cellTransactionOptionItem);
            }
            int i6 = ColorUtilsCompanion + 87;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }

        public final void ColorUtils(final CellTransactionOptionItem p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            SomaCellListWithIconTwoLineDefaultView somaCellListWithIconTwoLineDefaultView = this.IsEnabledMessageCompanion;
            final TransactionOptionAdapter transactionOptionAdapter = this.ColorUtils;
            somaCellListWithIconTwoLineDefaultView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.digitalaccount.base.adapter.TransactionOptionAdapter$ServicesOptionViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 65;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    TransactionOptionAdapter transactionOptionAdapter2 = transactionOptionAdapter;
                    if (i4 == 0) {
                        TransactionOptionAdapter.ServicesOptionViewHolder.IsEnabledMessage(transactionOptionAdapter2, p0, view);
                    } else {
                        TransactionOptionAdapter.ServicesOptionViewHolder.IsEnabledMessage(transactionOptionAdapter2, p0, view);
                        int i5 = 14 / 0;
                    }
                }
            });
            this.IsEnabledMessageCompanion.setLabel(p0.getTitle());
            this.IsEnabledMessageCompanion.setValue(p0.getValue());
            SomaCellListWithIconTwoLineDefaultView somaCellListWithIconTwoLineDefaultView2 = this.IsEnabledMessageCompanion;
            somaCellListWithIconTwoLineDefaultView2.setIcon(ContextCompat.getDrawable(somaCellListWithIconTwoLineDefaultView2.getContext(), p0.getIcon()));
            this.IsEnabledMessageCompanion.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            int i2 = IsEnabledMessage + 15;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }

        private static /* synthetic */ void FlutterError(TransactionOptionAdapter transactionOptionAdapter, CellTransactionOptionItem cellTransactionOptionItem, View view) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 13;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                if (i3 == 0) {
                    IsEnabledMessageCompanion(transactionOptionAdapter, cellTransactionOptionItem);
                    Callback.onClick_exit();
                    int i4 = 72 / 0;
                } else {
                    IsEnabledMessageCompanion(transactionOptionAdapter, cellTransactionOptionItem);
                    Callback.onClick_exit();
                }
                int i5 = IsEnabledMessage + 35;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 28 / 0;
                }
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public static /* synthetic */ void IsEnabledMessage(TransactionOptionAdapter transactionOptionAdapter, CellTransactionOptionItem cellTransactionOptionItem, View view) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 103;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            FlutterError(transactionOptionAdapter, cellTransactionOptionItem, view);
            if (i3 == 0) {
                int i4 = 7 / 0;
            }
        }
    }

    public final Function1<CellTransactionOptionItem, Unit> FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public TransactionOptionAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
