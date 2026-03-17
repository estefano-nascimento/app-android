package br.com.xpinc.stock.commonsui.booking.presentation.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commonsui.booking.R;
import br.com.xpinc.stock.commonsui.booking.databinding.StockBookingItemBinding;
import br.com.xpinc.stock.commonsui.booking.presentation.model.StockBookingUIModel;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\n\u001a\u00020\t2\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\n\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/commonsui/booking/presentation/view/adapter/StockBookingAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/commonsui/booking/presentation/view/adapter/StockBookingAdapter$StockBookingViewHolder;", "", "p0", "<init>", "(Z)V", "", "Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingUIModel;", "", "ColorUtilsCompanion", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "", "p1", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/commonsui/booking/presentation/view/adapter/StockBookingAdapter$StockBookingViewHolder;", "(Lbr/com/xpinc/stock/commonsui/booking/presentation/view/adapter/StockBookingAdapter$StockBookingViewHolder;I)V", "getItemCount", "()I", "Z", "", "IsEnabledMessage", "Ljava/util/List;", "StockBookingViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockBookingAdapter extends RecyclerView.Adapter<StockBookingViewHolder> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private List<StockBookingUIModel> ColorUtilsCompanion = new ArrayList();

    public static final /* synthetic */ boolean ColorUtilsCompanion(StockBookingAdapter stockBookingAdapter) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = stockBookingAdapter.IsEnabledMessageCompanion;
        if (i3 == 0) {
            int i4 = 68 / 0;
        }
        return z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 125;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((StockBookingViewHolder) viewHolder, i);
        int i5 = IsEnabledMessageCompanion + 29;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 97;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        StockBookingViewHolder stockBookingViewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup);
        int i5 = ColorUtils + 29;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 3 / 0;
        }
        return stockBookingViewHolderIsEnabledMessageCompanion;
    }

    public StockBookingAdapter(boolean z) {
        this.IsEnabledMessageCompanion = z;
    }

    public final void ColorUtilsCompanion(List<StockBookingUIModel> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!this.ColorUtilsCompanion.isEmpty()) {
            int i2 = ColorUtils + 89;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                this.ColorUtilsCompanion.clear();
                int i3 = 50 / 0;
            } else {
                this.ColorUtilsCompanion.clear();
            }
        }
        this.ColorUtilsCompanion.addAll(p0);
        notifyDataSetChanged();
        int i4 = ColorUtils + 67;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private StockBookingViewHolder IsEnabledMessageCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        StockBookingItemBinding stockBookingItemBindingFlutterError = StockBookingItemBinding.FlutterError(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(stockBookingItemBindingFlutterError, "");
        StockBookingViewHolder stockBookingViewHolder = new StockBookingViewHolder(this, stockBookingItemBindingFlutterError);
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockBookingViewHolder;
    }

    private void ColorUtilsCompanion(StockBookingViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.IsEnabledMessage(this.ColorUtilsCompanion.get(p1), p1);
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtils = i4 % 128;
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
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int size = this.ColorUtilsCompanion.size();
        int i4 = IsEnabledMessageCompanion + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return size;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/commonsui/booking/presentation/view/adapter/StockBookingAdapter$StockBookingViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/commonsui/booking/databinding/StockBookingItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/commonsui/booking/presentation/view/adapter/StockBookingAdapter;Lbr/com/xpinc/stock/commonsui/booking/databinding/StockBookingItemBinding;)V", "Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingUIModel;", "", "p1", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingUIModel;I)V", "ColorUtils", "Lbr/com/xpinc/stock/commonsui/booking/databinding/StockBookingItemBinding;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class StockBookingViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final StockBookingItemBinding FlutterError;
        final /* synthetic */ StockBookingAdapter IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StockBookingViewHolder(StockBookingAdapter stockBookingAdapter, StockBookingItemBinding stockBookingItemBinding) {
            super(stockBookingItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(stockBookingItemBinding, "");
            this.IsEnabledMessageCompanion = stockBookingAdapter;
            this.FlutterError = stockBookingItemBinding;
        }

        public final void IsEnabledMessage(StockBookingUIModel p0, int p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 107;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 % 2 == 0) {
                ConstraintLayout constraintLayout = this.FlutterError.IsEnabledMessageCompanion;
                Context context = this.FlutterError.IsEnabledMessageCompanion.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                constraintLayout.setBackgroundColor(ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.FlutterError));
            } else {
                ConstraintLayout constraintLayout2 = this.FlutterError.IsEnabledMessageCompanion;
                Context context2 = this.FlutterError.IsEnabledMessageCompanion.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                constraintLayout2.setBackgroundColor(ContextExtensionKt.IsEnabledMessageCompanion(context2, R.attr.ColorUtils));
            }
            if (StockBookingAdapter.ColorUtilsCompanion(this.IsEnabledMessageCompanion)) {
                int i4 = IsEnabledMessage + 37;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    this.FlutterError.ColorUtils.setBackground(ContextCompat.getDrawable(this.FlutterError.IsEnabledMessageCompanion.getContext(), R.drawable.FlutterError));
                    throw null;
                }
                this.FlutterError.ColorUtils.setBackground(ContextCompat.getDrawable(this.FlutterError.IsEnabledMessageCompanion.getContext(), R.drawable.FlutterError));
            }
            this.FlutterError.IsEnabledMessage.setText(p0.getPurchaseQuantity());
            this.FlutterError.ColorUtils.setText(p0.getPurchaseValue());
            this.FlutterError.ColorUtilsCompanion.setText(p0.getSellQuantity());
            this.FlutterError.FlutterError.setText(p0.getSellValue());
        }
    }
}
