package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutListAdapter;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutType;
import br.com.xpinc.financecomponenents.databinding.FinanceShortcutBinding;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.shortcuts.lg.SomaShortcutLG;
import com.xpinc.soma.shortcuts.lg.SomaShortcutLGVO;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001aB\u001f\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\n\u0010\u0011J#\u0010\u0012\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R%\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00188\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutListAdapter$ShortcutViewHolder;", "Lkotlin/Function1;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutItem;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "FlutterError", "(Ljava/util/List;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "p1", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutListAdapter$ShortcutViewHolder;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutListAdapter$ShortcutViewHolder;I)V", "IsEnabledMessage", "Lkotlin/jvm/functions/Function1;", "ColorUtils", "()Lkotlin/jvm/functions/Function1;", "", "Ljava/util/List;", "ShortcutViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShortcutListAdapter extends RecyclerView.Adapter<ShortcutViewHolder> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final List<ShortcutItem> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function1<ShortcutItem, Unit> ColorUtils;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ShortcutListAdapter(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 29;
            ColorUtils = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            function1 = null;
        }
        this(function1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((ShortcutViewHolder) viewHolder, i);
        int i5 = IsEnabledMessageCompanion + 109;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 43;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ShortcutViewHolder shortcutViewHolderFlutterError = FlutterError(viewGroup);
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = ColorUtils + 111;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return shortcutViewHolderFlutterError;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShortcutListAdapter(Function1<? super ShortcutItem, Unit> function1) {
        this.ColorUtils = function1;
        this.IsEnabledMessage = new ArrayList();
    }

    public final void FlutterError(List<ShortcutItem> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.clear();
        this.IsEnabledMessage.addAll(p0);
        notifyDataSetChanged();
        int i4 = ColorUtils + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 25 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int size = this.IsEnabledMessage.size();
        int i4 = IsEnabledMessageCompanion + 55;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    private ShortcutViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        FinanceShortcutBinding financeShortcutBindingIsEnabledMessage = FinanceShortcutBinding.IsEnabledMessage(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(financeShortcutBindingIsEnabledMessage, "");
        ShortcutViewHolder shortcutViewHolder = new ShortcutViewHolder(this, financeShortcutBindingIsEnabledMessage);
        int i2 = ColorUtils + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return shortcutViewHolder;
    }

    private void ColorUtilsCompanion(ShortcutViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.IsEnabledMessageCompanion(this.IsEnabledMessage.get(p1));
        int i4 = IsEnabledMessageCompanion + 5;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutListAdapter$ShortcutViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/financecomponenents/databinding/FinanceShortcutBinding;", "p0", "<init>", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutListAdapter;Lbr/com/xpinc/financecomponenents/databinding/FinanceShortcutBinding;)V", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutItem;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutItem;)V", "Lbr/com/xpinc/financecomponenents/databinding/FinanceShortcutBinding;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ShortcutViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 1;
        private static int FlutterError;
        final /* synthetic */ ShortcutListAdapter IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final FinanceShortcutBinding IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShortcutViewHolder(ShortcutListAdapter shortcutListAdapter, FinanceShortcutBinding financeShortcutBinding) {
            super(financeShortcutBinding.getRoot());
            Intrinsics.checkNotNullParameter(financeShortcutBinding, "");
            this.IsEnabledMessage = shortcutListAdapter;
            this.IsEnabledMessage = financeShortcutBinding;
        }

        private static final void FlutterError(ShortcutListAdapter shortcutListAdapter, ShortcutItem shortcutItem) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(shortcutListAdapter, "");
            Intrinsics.checkNotNullParameter(shortcutItem, "");
            Function1<ShortcutItem, Unit> function1ColorUtils = shortcutListAdapter.ColorUtils();
            if (function1ColorUtils != null) {
                int i2 = FlutterError + 25;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                function1ColorUtils.invoke(shortcutItem);
            }
            int i4 = FlutterError + 53;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }

        public final void IsEnabledMessageCompanion(final ShortcutItem p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.IsEnabledMessageCompanion.setChecked(Intrinsics.areEqual(p0.ColorUtilsCompanion(), ShortcutType.Activation.INSTANCE));
            SomaShortcutLG somaShortcutLG = this.IsEnabledMessage.IsEnabledMessageCompanion;
            final ShortcutListAdapter shortcutListAdapter = this.IsEnabledMessage;
            somaShortcutLG.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutListAdapter$ShortcutViewHolder$$ExternalSyntheticLambda0
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 99;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    ShortcutListAdapter.ShortcutViewHolder.IsEnabledMessage(shortcutListAdapter, p0, view);
                    int i5 = FlutterError + 55;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            this.IsEnabledMessage.IsEnabledMessageCompanion.setShortcutLGVO(new SomaShortcutLGVO(p0.IsEnabledMessageCompanion(), Integer.valueOf(p0.ColorUtils()), null, 4, null));
            int i2 = FlutterError + 41;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }

        /* JADX WARN: Finally extract failed */
        private static /* synthetic */ void IsEnabledMessageCompanion(ShortcutListAdapter shortcutListAdapter, ShortcutItem shortcutItem, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 7;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                if (i3 == 0) {
                    FlutterError(shortcutListAdapter, shortcutItem);
                    Callback.onClick_exit();
                    throw null;
                }
                FlutterError(shortcutListAdapter, shortcutItem);
                Callback.onClick_exit();
                int i4 = ColorUtils + 61;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public static /* synthetic */ void IsEnabledMessage(ShortcutListAdapter shortcutListAdapter, ShortcutItem shortcutItem, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 45;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessageCompanion(shortcutListAdapter, shortcutItem, view);
            int i4 = ColorUtils + 69;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final Function1<ShortcutItem, Unit> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Function1<ShortcutItem, Unit> function1 = this.ColorUtils;
        int i5 = i3 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    public ShortcutListAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
