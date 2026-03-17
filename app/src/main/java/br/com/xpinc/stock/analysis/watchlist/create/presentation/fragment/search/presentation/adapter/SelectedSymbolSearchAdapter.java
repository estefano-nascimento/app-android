package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.analysis.databinding.NewSymbolPickedItemBinding;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter.SelectedSymbolSearchAdapter;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import com.dynatrace.android.callback.Callback;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001bB?\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\"\u0010\u000b\u001a\u001e\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\b\u0012\t\u0012\u00070\t¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\n2\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R0\u0010\u0018\u001a\u001e\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\b\u0012\t\u0012\u00070\t¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/adapter/SelectedSymbolSearchAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/adapter/SelectedSymbolSearchAdapter$NewListSymbolPickedAdapterViewHolder;", "Lkotlin/Function0;", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "p0", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "", "", "p1", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "Landroid/view/ViewGroup;", "FlutterError", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/adapter/SelectedSymbolSearchAdapter$NewListSymbolPickedAdapterViewHolder;", "getItemCount", "()I", "", "getItemId", "(I)J", "ColorUtils", "(Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/adapter/SelectedSymbolSearchAdapter$NewListSymbolPickedAdapterViewHolder;I)V", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function2;", "NewListSymbolPickedAdapterViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectedSymbolSearchAdapter extends RecyclerView.Adapter<NewListSymbolPickedAdapterViewHolder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function2<QuoteSearchItem, Integer, Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function0<List<QuoteSearchItem>> FlutterError;

    public static final /* synthetic */ Function2 FlutterError(SelectedSymbolSearchAdapter selectedSymbolSearchAdapter) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Function2<QuoteSearchItem, Integer, Unit> function2 = selectedSymbolSearchAdapter.IsEnabledMessageCompanion;
        if (i3 != 0) {
            return function2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 121;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils((NewListSymbolPickedAdapterViewHolder) viewHolder, i);
        int i5 = FlutterError + 3;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 44 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 1;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        NewListSymbolPickedAdapterViewHolder newListSymbolPickedAdapterViewHolderFlutterError = FlutterError(viewGroup);
        int i5 = IsEnabledMessage + 113;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return newListSymbolPickedAdapterViewHolderFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SelectedSymbolSearchAdapter(Function0<? extends List<QuoteSearchItem>> function0, Function2<? super QuoteSearchItem, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(function2, "");
        this.FlutterError = function0;
        this.IsEnabledMessageCompanion = function2;
    }

    private NewListSymbolPickedAdapterViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        NewSymbolPickedItemBinding newSymbolPickedItemBindingIsEnabledMessage = NewSymbolPickedItemBinding.IsEnabledMessage(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(newSymbolPickedItemBindingIsEnabledMessage, "");
        NewListSymbolPickedAdapterViewHolder newListSymbolPickedAdapterViewHolder = new NewListSymbolPickedAdapterViewHolder(this, newSymbolPickedItemBindingIsEnabledMessage);
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 14 / 0;
        }
        return newListSymbolPickedAdapterViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int size = this.FlutterError.invoke().size();
        int i4 = FlutterError + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 71 / 0;
        }
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        long jHashCode = this.FlutterError.invoke().get(p0).hashCode();
        int i4 = FlutterError + 41;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return jHashCode;
    }

    private void ColorUtils(NewListSymbolPickedAdapterViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.ColorUtilsCompanion(this.FlutterError.invoke().get(p1), p0.getAdapterPosition());
        int i4 = FlutterError + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\n\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/adapter/SelectedSymbolSearchAdapter$NewListSymbolPickedAdapterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/analysis/databinding/NewSymbolPickedItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/adapter/SelectedSymbolSearchAdapter;Lbr/com/xpinc/stock/analysis/databinding/NewSymbolPickedItemBinding;)V", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "", "p1", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;I)V", "IsEnabledMessage", "Lbr/com/xpinc/stock/analysis/databinding/NewSymbolPickedItemBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class NewListSymbolPickedAdapterViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final NewSymbolPickedItemBinding ColorUtilsCompanion;
        final /* synthetic */ SelectedSymbolSearchAdapter IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewListSymbolPickedAdapterViewHolder(SelectedSymbolSearchAdapter selectedSymbolSearchAdapter, NewSymbolPickedItemBinding newSymbolPickedItemBinding) {
            super(newSymbolPickedItemBinding.IsEnabledMessageCompanion());
            Intrinsics.checkNotNullParameter(newSymbolPickedItemBinding, "");
            this.IsEnabledMessageCompanion = selectedSymbolSearchAdapter;
            this.ColorUtilsCompanion = newSymbolPickedItemBinding;
        }

        public final void ColorUtilsCompanion(final QuoteSearchItem p0, final int p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            NewSymbolPickedItemBinding newSymbolPickedItemBinding = this.ColorUtilsCompanion;
            final SelectedSymbolSearchAdapter selectedSymbolSearchAdapter = this.IsEnabledMessageCompanion;
            newSymbolPickedItemBinding.FlutterError.setText(p0.getName());
            newSymbolPickedItemBinding.IsEnabledMessageCompanion().setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter.SelectedSymbolSearchAdapter$NewListSymbolPickedAdapterViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 11;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    SelectedSymbolSearchAdapter.NewListSymbolPickedAdapterViewHolder.FlutterError(selectedSymbolSearchAdapter, p0, p1, view);
                    int i5 = ColorUtils + 73;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            int i2 = FlutterError + 53;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }

        private static final void FlutterError(SelectedSymbolSearchAdapter selectedSymbolSearchAdapter, QuoteSearchItem quoteSearchItem, int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 65;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                Intrinsics.checkNotNullParameter(selectedSymbolSearchAdapter, "");
                Intrinsics.checkNotNullParameter(quoteSearchItem, "");
                SelectedSymbolSearchAdapter.FlutterError(selectedSymbolSearchAdapter).invoke(quoteSearchItem, Integer.valueOf(i));
            } else {
                Intrinsics.checkNotNullParameter(selectedSymbolSearchAdapter, "");
                Intrinsics.checkNotNullParameter(quoteSearchItem, "");
                SelectedSymbolSearchAdapter.FlutterError(selectedSymbolSearchAdapter).invoke(quoteSearchItem, Integer.valueOf(i));
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        private static /* synthetic */ void ColorUtils(SelectedSymbolSearchAdapter selectedSymbolSearchAdapter, QuoteSearchItem quoteSearchItem, int i, View view) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 71;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            Callback.onClick_enter(view);
            try {
                FlutterError(selectedSymbolSearchAdapter, quoteSearchItem, i);
                Callback.onClick_exit();
                int i5 = ColorUtils + 37;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public static /* synthetic */ void FlutterError(SelectedSymbolSearchAdapter selectedSymbolSearchAdapter, QuoteSearchItem quoteSearchItem, int i, View view) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 81;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            ColorUtils(selectedSymbolSearchAdapter, quoteSearchItem, i, view);
            if (i4 == 0) {
                throw null;
            }
            int i5 = ColorUtils + 99;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
        }
    }
}
