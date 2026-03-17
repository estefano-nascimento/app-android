package br.com.xpinc.stock.searchasset.presentation.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.searchasset.R;
import br.com.xpinc.stock.searchasset.databinding.ItemAssetBinding;
import br.com.xpinc.stock.searchasset.presentation.adapter.SearchAssetAdapter;
import br.com.xpinc.stock.searchasset.presentation.model.AssetUIModel;
import com.dynatrace.android.callback.Callback;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0019B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/searchasset/presentation/adapter/SearchAssetAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/searchasset/presentation/adapter/SearchAssetAdapter$SearchAssetViewHolder;", "Lkotlin/Function1;", "Lbr/com/xpinc/stock/searchasset/presentation/model/AssetUIModel;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "", "p1", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/searchasset/presentation/adapter/SearchAssetAdapter$SearchAssetViewHolder;", "FlutterError", "(Lbr/com/xpinc/stock/searchasset/presentation/adapter/SearchAssetAdapter$SearchAssetViewHolder;I)V", "getItemCount", "()I", "", "IsEnabledMessage", "(Ljava/util/List;)V", "Lkotlin/jvm/functions/Function1;", "", "Ljava/util/List;", "ColorUtils", "SearchAssetViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SearchAssetAdapter extends RecyclerView.Adapter<SearchAssetViewHolder> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private List<AssetUIModel> ColorUtils;
    private final Function1<AssetUIModel, Unit> IsEnabledMessage;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 57;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        FlutterError((SearchAssetViewHolder) viewHolder, i);
        int i5 = ColorUtils + 63;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 11 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        SearchAssetViewHolder searchAssetViewHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
        int i5 = IsEnabledMessageCompanion + 107;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return searchAssetViewHolderColorUtilsCompanion;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchAssetAdapter(Function1<? super AssetUIModel, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessage = function1;
        this.ColorUtils = new ArrayList();
    }

    private SearchAssetViewHolder ColorUtilsCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        ItemAssetBinding itemAssetBindingIsEnabledMessage = ItemAssetBinding.IsEnabledMessage(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(itemAssetBindingIsEnabledMessage, "");
        SearchAssetViewHolder searchAssetViewHolder = new SearchAssetViewHolder(this, itemAssetBindingIsEnabledMessage);
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return searchAssetViewHolder;
    }

    private void FlutterError(SearchAssetViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.ColorUtils(this.ColorUtils.get(p1), this.IsEnabledMessage);
        int i4 = ColorUtils + 101;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int size = this.ColorUtils.size();
        int i4 = IsEnabledMessageCompanion + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    public final void IsEnabledMessage(List<AssetUIModel> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!this.ColorUtils.isEmpty()) {
            int i2 = IsEnabledMessageCompanion + 75;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            this.ColorUtils.clear();
            int i4 = ColorUtils + 71;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        this.ColorUtils.addAll(p0);
        notifyDataSetChanged();
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/searchasset/presentation/adapter/SearchAssetAdapter$SearchAssetViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/searchasset/databinding/ItemAssetBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/searchasset/presentation/adapter/SearchAssetAdapter;Lbr/com/xpinc/stock/searchasset/databinding/ItemAssetBinding;)V", "Lbr/com/xpinc/stock/searchasset/presentation/model/AssetUIModel;", "Lkotlin/Function1;", "", "p1", "ColorUtils", "(Lbr/com/xpinc/stock/searchasset/presentation/model/AssetUIModel;Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessage", "Lbr/com/xpinc/stock/searchasset/databinding/ItemAssetBinding;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class SearchAssetViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;
        final /* synthetic */ SearchAssetAdapter ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final ItemAssetBinding FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SearchAssetViewHolder(SearchAssetAdapter searchAssetAdapter, ItemAssetBinding itemAssetBinding) {
            super(itemAssetBinding.IsEnabledMessageCompanion());
            Intrinsics.checkNotNullParameter(itemAssetBinding, "");
            this.ColorUtils = searchAssetAdapter;
            this.FlutterError = itemAssetBinding;
        }

        private static final void IsEnabledMessageCompanion(Function1 function1, AssetUIModel assetUIModel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 57;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(function1, "");
                Intrinsics.checkNotNullParameter(assetUIModel, "");
                function1.invoke(assetUIModel);
                int i3 = 53 / 0;
            } else {
                Intrinsics.checkNotNullParameter(function1, "");
                Intrinsics.checkNotNullParameter(assetUIModel, "");
                function1.invoke(assetUIModel);
            }
            int i4 = ColorUtilsCompanion + 33;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        public final void ColorUtils(final AssetUIModel p0, final Function1<? super AssetUIModel, Unit> p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            this.FlutterError.IsEnabledMessageCompanion.setText(p0.getSymbol());
            this.FlutterError.ColorUtilsCompanion.setText(p0.getDescription());
            this.FlutterError.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.searchasset.presentation.adapter.SearchAssetAdapter$SearchAssetViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 15;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Function1 function1 = p1;
                    if (i4 != 0) {
                        SearchAssetAdapter.SearchAssetViewHolder.IsEnabledMessageCompanion(function1, p0, view);
                    } else {
                        SearchAssetAdapter.SearchAssetViewHolder.IsEnabledMessageCompanion(function1, p0, view);
                        int i5 = 22 / 0;
                    }
                }
            });
            Picasso.IsEnabledMessage().ColorUtils(p0.getTicker()).ColorUtils(R.drawable.ColorUtils).IsEnabledMessage(R.drawable.ColorUtils).IsEnabledMessage(this.FlutterError.IsEnabledMessage, null);
            int i2 = IsEnabledMessageCompanion + 3;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }

        /* JADX WARN: Finally extract failed */
        private static /* synthetic */ void IsEnabledMessage(Function1 function1, AssetUIModel assetUIModel, View view) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 65;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                if (i3 != 0) {
                    IsEnabledMessageCompanion(function1, assetUIModel);
                    Callback.onClick_exit();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                IsEnabledMessageCompanion(function1, assetUIModel);
                Callback.onClick_exit();
                int i4 = ColorUtilsCompanion + 81;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, AssetUIModel assetUIModel, View view) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 9;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessage(function1, assetUIModel, view);
            if (i3 == 0) {
                int i4 = 82 / 0;
            }
        }
    }
}
