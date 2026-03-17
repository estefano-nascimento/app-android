package br.com.xpinc.stock.commonsui.characteristic.presentation.view.adapter;

import android.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commons.extensions.ViewExtensionsKt;
import br.com.xpinc.stock.commonsui.characteristic.databinding.StockCharacteristicItemBinding;
import br.com.xpinc.stock.commonsui.characteristic.presentation.model.StockCharacteristicUIModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ#\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\t\u0010\u000eJ#\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\t\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/commonsui/characteristic/presentation/view/adapter/StockCharacteristicListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/commonsui/characteristic/presentation/view/adapter/StockCharacteristicListAdapter$StockBookingViewHolder;", "<init>", "()V", "", "Lbr/com/xpinc/stock/commonsui/characteristic/presentation/model/StockCharacteristicUIModel;", "p0", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "", "p1", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/commonsui/characteristic/presentation/view/adapter/StockCharacteristicListAdapter$StockBookingViewHolder;", "(Lbr/com/xpinc/stock/commonsui/characteristic/presentation/view/adapter/StockCharacteristicListAdapter$StockBookingViewHolder;I)V", "getItemCount", "()I", "", "FlutterError", "Ljava/util/List;", "ColorUtilsCompanion", "StockBookingViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockCharacteristicListAdapter extends RecyclerView.Adapter<StockBookingViewHolder> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private List<StockCharacteristicUIModel> ColorUtilsCompanion = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion((StockBookingViewHolder) viewHolder, i);
        if (i4 != 0) {
            int i5 = 70 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        StockBookingViewHolder stockBookingViewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup);
        int i5 = ColorUtils + 69;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return stockBookingViewHolderIsEnabledMessageCompanion;
        }
        throw null;
    }

    public final void IsEnabledMessageCompanion(List<StockCharacteristicUIModel> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!this.ColorUtilsCompanion.isEmpty()) {
            int i2 = ColorUtils + 109;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            this.ColorUtilsCompanion.clear();
            int i4 = ColorUtils + 105;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        this.ColorUtilsCompanion.addAll(p0);
        notifyDataSetChanged();
    }

    private StockBookingViewHolder IsEnabledMessageCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        StockCharacteristicItemBinding stockCharacteristicItemBindingIsEnabledMessageCompanion = StockCharacteristicItemBinding.IsEnabledMessageCompanion(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(stockCharacteristicItemBindingIsEnabledMessageCompanion, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        StockBookingViewHolder stockBookingViewHolder = new StockBookingViewHolder(this, stockCharacteristicItemBindingIsEnabledMessageCompanion, context);
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockBookingViewHolder;
    }

    private void IsEnabledMessageCompanion(StockBookingViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.FlutterError(this.ColorUtilsCompanion.get(p1));
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            size = this.ColorUtilsCompanion.size();
            int i3 = 39 / 0;
        } else {
            size = this.ColorUtilsCompanion.size();
        }
        int i4 = ColorUtils + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 48 / 0;
        }
        return size;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/commonsui/characteristic/presentation/view/adapter/StockCharacteristicListAdapter$StockBookingViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/commonsui/characteristic/databinding/StockCharacteristicItemBinding;", "p0", "Landroid/content/Context;", "p1", "<init>", "(Lbr/com/xpinc/stock/commonsui/characteristic/presentation/view/adapter/StockCharacteristicListAdapter;Lbr/com/xpinc/stock/commonsui/characteristic/databinding/StockCharacteristicItemBinding;Landroid/content/Context;)V", "Lbr/com/xpinc/stock/commonsui/characteristic/presentation/model/StockCharacteristicUIModel;", "", "FlutterError", "(Lbr/com/xpinc/stock/commonsui/characteristic/presentation/model/StockCharacteristicUIModel;)V", "ColorUtils", "Lbr/com/xpinc/stock/commonsui/characteristic/databinding/StockCharacteristicItemBinding;", "IsEnabledMessage", "IsEnabledMessageCompanion", "Landroid/content/Context;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class StockBookingViewHolder extends RecyclerView.ViewHolder {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final StockCharacteristicItemBinding IsEnabledMessage;
        final /* synthetic */ StockCharacteristicListAdapter ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Context ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StockBookingViewHolder(StockCharacteristicListAdapter stockCharacteristicListAdapter, StockCharacteristicItemBinding stockCharacteristicItemBinding, Context context) {
            super(stockCharacteristicItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(stockCharacteristicItemBinding, "");
            Intrinsics.checkNotNullParameter(context, "");
            this.ColorUtilsCompanion = stockCharacteristicListAdapter;
            this.IsEnabledMessage = stockCharacteristicItemBinding;
            this.ColorUtilsCompanion = context;
        }

        public final void FlutterError(StockCharacteristicUIModel p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 43;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.IsEnabledMessageCompanion.setText(p0.getTitle());
            this.IsEnabledMessage.IsEnabledMessage.setText(p0.getInfo());
            Integer color = p0.getColor();
            if (color == null) {
                this.IsEnabledMessage.IsEnabledMessage.setTextColor(ViewExtensionsKt.FlutterError(this.ColorUtilsCompanion, R.attr.textColorPrimary));
                return;
            }
            int i4 = IsEnabledMessage + 9;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                this.IsEnabledMessage.IsEnabledMessage.setTextColor(ContextCompat.getColor(this.ColorUtilsCompanion, color.intValue()));
            } else {
                this.IsEnabledMessage.IsEnabledMessage.setTextColor(ContextCompat.getColor(this.ColorUtilsCompanion, color.intValue()));
                throw null;
            }
        }
    }
}
