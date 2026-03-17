package br.com.xpinc.stock.trading.custody.presentation.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.trading.custody.databinding.StockTradingCustodyItemBinding;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\t\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/trading/custody/presentation/view/adapter/StockCustodyAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/trading/custody/presentation/view/adapter/StockCustodyAdapter$StockCustodyViewHolder;", "<init>", "()V", "", "", "p0", "", "ColorUtils", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "", "p1", "FlutterError", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/trading/custody/presentation/view/adapter/StockCustodyAdapter$StockCustodyViewHolder;", "(Lbr/com/xpinc/stock/trading/custody/presentation/view/adapter/StockCustodyAdapter$StockCustodyViewHolder;I)V", "getItemCount", "()I", "Ljava/util/List;", "StockCustodyViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockCustodyAdapter extends RecyclerView.Adapter<StockCustodyViewHolder> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private List<? extends List<String>> FlutterError = CollectionsKt.emptyList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils((StockCustodyViewHolder) viewHolder, i);
        if (i4 != 0) {
            throw null;
        }
        int i5 = ColorUtils + 27;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 111;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockCustodyViewHolder stockCustodyViewHolderFlutterError = FlutterError(viewGroup);
        int i5 = ColorUtils + 111;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return stockCustodyViewHolderFlutterError;
        }
        throw null;
    }

    public final void ColorUtils(List<? extends List<String>> p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!this.FlutterError.isEmpty()) {
            int i4 = IsEnabledMessageCompanion + 29;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                this.FlutterError = CollectionsKt.emptyList();
                int i5 = 12 / 0;
            } else {
                this.FlutterError = CollectionsKt.emptyList();
            }
        }
        this.FlutterError = p0;
        notifyDataSetChanged();
    }

    private StockCustodyViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        StockTradingCustodyItemBinding stockTradingCustodyItemBindingFlutterError = StockTradingCustodyItemBinding.FlutterError(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(stockTradingCustodyItemBindingFlutterError, "");
        StockCustodyViewHolder stockCustodyViewHolder = new StockCustodyViewHolder(this, stockTradingCustodyItemBindingFlutterError);
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockCustodyViewHolder;
    }

    private void ColorUtils(StockCustodyViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.IsEnabledMessageCompanion(this.FlutterError.get(p1), p1);
        int i4 = IsEnabledMessageCompanion + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int size = this.FlutterError.size();
        int i4 = ColorUtils + 113;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/trading/custody/presentation/view/adapter/StockCustodyAdapter$StockCustodyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/trading/custody/databinding/StockTradingCustodyItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/trading/custody/presentation/view/adapter/StockCustodyAdapter;Lbr/com/xpinc/stock/trading/custody/databinding/StockTradingCustodyItemBinding;)V", "", "", "", "p1", "", "IsEnabledMessageCompanion", "(Ljava/util/List;I)V", "FlutterError", "Lbr/com/xpinc/stock/trading/custody/databinding/StockTradingCustodyItemBinding;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class StockCustodyViewHolder extends RecyclerView.ViewHolder {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        final /* synthetic */ StockCustodyAdapter ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final StockTradingCustodyItemBinding IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StockCustodyViewHolder(StockCustodyAdapter stockCustodyAdapter, StockTradingCustodyItemBinding stockTradingCustodyItemBinding) {
            super(stockTradingCustodyItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(stockTradingCustodyItemBinding, "");
            this.ColorUtilsCompanion = stockCustodyAdapter;
            this.IsEnabledMessage = stockTradingCustodyItemBinding;
        }

        public final void IsEnabledMessageCompanion(List<String> p0, int p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 19;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.FlutterError.setText(p0.get(0));
            this.IsEnabledMessage.ColorUtilsCompanion.setText(p0.get(1));
            if (p1 != this.ColorUtilsCompanion.getItemCount() - 1) {
                View view = this.IsEnabledMessage.IsEnabledMessageCompanion;
                Intrinsics.checkNotNullExpressionValue(view, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{view}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                return;
            }
            int i4 = IsEnabledMessageCompanion + 65;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                View view2 = this.IsEnabledMessage.IsEnabledMessageCompanion;
                Intrinsics.checkNotNullExpressionValue(view2, "");
                ExtentionsKt.FlutterError(view2);
            } else {
                View view3 = this.IsEnabledMessage.IsEnabledMessageCompanion;
                Intrinsics.checkNotNullExpressionValue(view3, "");
                ExtentionsKt.FlutterError(view3);
                throw null;
            }
        }
    }
}
