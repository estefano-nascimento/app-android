package br.com.xpinc.stock.services.list.presentation.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.services.R;
import br.com.xpinc.stock.services.list.presentation.model.StockServicesItem;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.cells.SomaCellItemView;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0010\u0011J\u001f\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/adapter/StockServicesTabAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lbr/com/xpinc/stock/services/list/presentation/model/StockServicesItem;", "Lbr/com/xpinc/stock/services/list/presentation/adapter/StockServicesTabAdapter$StockServicesViewHolder;", "Landroid/view/ViewGroup;", "p0", "", "p1", "IsEnabledMessage", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/services/list/presentation/adapter/StockServicesTabAdapter$StockServicesViewHolder;", "", "ColorUtils", "(Lbr/com/xpinc/stock/services/list/presentation/adapter/StockServicesTabAdapter$StockServicesViewHolder;I)V", "Lbr/com/xpinc/stock/services/list/presentation/adapter/StockServicesAdapterListener;", "Lbr/com/xpinc/stock/services/list/presentation/adapter/StockServicesAdapterListener;", "IsEnabledMessageCompanion", "StockServicesViewHolder", "StockServicesDiffUtil"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockServicesTabAdapter extends ListAdapter<StockServicesItem, StockServicesViewHolder> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final StockServicesAdapterListener IsEnabledMessageCompanion;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils((StockServicesViewHolder) viewHolder, i);
        if (i4 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockServicesViewHolder stockServicesViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup);
        int i5 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockServicesViewHolderIsEnabledMessage;
    }

    private static StockServicesViewHolder IsEnabledMessage(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        StockServicesViewHolder stockServicesViewHolder = new StockServicesViewHolder(new SomaCellItemView(context, null, 0, 0, 0, 0, 62, null));
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockServicesViewHolder;
        }
        throw null;
    }

    private void ColorUtils(StockServicesViewHolder p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final StockServicesItem stockServicesItem = (StockServicesItem) this.ColorUtils.Messages_gKt.get(p1);
        SomaCellItemView somaCellItemViewIsEnabledMessage = p0.IsEnabledMessage();
        final String string = somaCellItemViewIsEnabledMessage.getContext().getString(stockServicesItem.getTitle());
        Intrinsics.checkNotNullExpressionValue(string, "");
        somaCellItemViewIsEnabledMessage.setEnabled(true);
        somaCellItemViewIsEnabledMessage.setTitle(string);
        somaCellItemViewIsEnabledMessage.setDescription(somaCellItemViewIsEnabledMessage.getContext().getString(stockServicesItem.getSubtitle()));
        somaCellItemViewIsEnabledMessage.setHasAction(true);
        somaCellItemViewIsEnabledMessage.setIconResource(stockServicesItem.getIcon());
        Context context = somaCellItemViewIsEnabledMessage.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        somaCellItemViewIsEnabledMessage.setIconTint(ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.IsEnabledMessageCompanion));
        somaCellItemViewIsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.list.presentation.adapter.StockServicesTabAdapter$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 31;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    StockServicesTabAdapter.IsEnabledMessage(this.IsEnabledMessageCompanion, stockServicesItem, string, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                StockServicesTabAdapter.IsEnabledMessage(this.IsEnabledMessageCompanion, stockServicesItem, string, view);
                int i4 = FlutterError + 111;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtilsCompanion(StockServicesTabAdapter stockServicesTabAdapter, StockServicesItem stockServicesItem, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockServicesTabAdapter, "");
        Intrinsics.checkNotNullParameter(str, "");
        StockServicesAdapterListener stockServicesAdapterListener = stockServicesTabAdapter.IsEnabledMessageCompanion;
        stockServicesItem.getActivityToOpen();
        stockServicesItem.getStatus();
        int i4 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\t\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/adapter/StockServicesTabAdapter$StockServicesViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/cells/SomaCellItemView;", "p0", "<init>", "(Lcom/xpinc/soma/cells/SomaCellItemView;)V", "IsEnabledMessage", "Lcom/xpinc/soma/cells/SomaCellItemView;", "()Lcom/xpinc/soma/cells/SomaCellItemView;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class StockServicesViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final SomaCellItemView ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StockServicesViewHolder(SomaCellItemView somaCellItemView) {
            super(somaCellItemView);
            Intrinsics.checkNotNullParameter(somaCellItemView, "");
            this.ColorUtilsCompanion = somaCellItemView;
        }

        public final SomaCellItemView IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 123;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            SomaCellItemView somaCellItemView = this.ColorUtilsCompanion;
            int i4 = i3 + 121;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 78 / 0;
            }
            return somaCellItemView;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/adapter/StockServicesTabAdapter$StockServicesDiffUtil;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/stock/services/list/presentation/model/StockServicesItem;", "<init>", "()V", "p0", "p1", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/services/list/presentation/model/StockServicesItem;Lbr/com/xpinc/stock/services/list/presentation/model/StockServicesItem;)Z", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class StockServicesDiffUtil extends DiffUtil.ItemCallback<StockServicesItem> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 1;
        public static final StockServicesDiffUtil INSTANCE = new StockServicesDiffUtil();
        private static int IsEnabledMessage;
        private static int IsEnabledMessageCompanion;

        private StockServicesDiffUtil() {
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areContentsTheSame(StockServicesItem stockServicesItem, StockServicesItem stockServicesItem2) {
            boolean zIsEnabledMessageCompanion;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 73;
            FlutterError = i2 % 128;
            StockServicesItem stockServicesItem3 = stockServicesItem;
            StockServicesItem stockServicesItem4 = stockServicesItem2;
            if (i2 % 2 == 0) {
                zIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockServicesItem3, stockServicesItem4);
                int i3 = 78 / 0;
            } else {
                zIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockServicesItem3, stockServicesItem4);
            }
            int i4 = FlutterError + 19;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return zIsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areItemsTheSame(StockServicesItem stockServicesItem, StockServicesItem stockServicesItem2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 75;
            FlutterError = i2 % 128;
            StockServicesItem stockServicesItem3 = stockServicesItem;
            StockServicesItem stockServicesItem4 = stockServicesItem2;
            if (i2 % 2 != 0) {
                return ColorUtilsCompanion(stockServicesItem3, stockServicesItem4);
            }
            boolean zColorUtilsCompanion = ColorUtilsCompanion(stockServicesItem3, stockServicesItem4);
            int i3 = 70 / 0;
            return zColorUtilsCompanion;
        }

        private static boolean ColorUtilsCompanion(StockServicesItem p0, StockServicesItem p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 105;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            if (p0.getTitle() != p1.getTitle()) {
                return false;
            }
            int i4 = FlutterError + 103;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }

        private static boolean IsEnabledMessageCompanion(StockServicesItem p0, StockServicesItem p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 7;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            boolean zAreEqual = Intrinsics.areEqual(p0, p1);
            int i4 = IsEnabledMessage + 61;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return zAreEqual;
        }

        static {
            int i = ColorUtilsCompanion + 39;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 34 / 0;
            }
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(StockServicesTabAdapter stockServicesTabAdapter, StockServicesItem stockServicesItem, String str, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(stockServicesTabAdapter, stockServicesItem, str);
                return;
            }
            ColorUtilsCompanion(stockServicesTabAdapter, stockServicesItem, str);
            Callback.onClick_exit();
            Object obj = null;
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void IsEnabledMessage(StockServicesTabAdapter stockServicesTabAdapter, StockServicesItem stockServicesItem, String str, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(stockServicesTabAdapter, stockServicesItem, str, view);
        if (i3 == 0) {
            int i4 = 23 / 0;
        }
    }
}
